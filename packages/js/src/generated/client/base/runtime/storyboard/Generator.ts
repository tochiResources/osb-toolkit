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
import type { DimensionKind } from '../../../../models/scene/DimensionKind';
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
import type { OsbLoopType } from '../../../../models/core/OsbLoopType';
import type { OsbOrigin } from '../../../../models/core/OsbOrigin';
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
import type { Audio } from '../../../runtime/audio/Audio';
import type { Beatmap } from '../../../runtime/beatmap/Beatmap';
import type { Camera2d } from '../../../runtime/scene/Camera2d';
import type { Camera3d } from '../../../runtime/scene/Camera3d';
import type { ControlPoint } from '../../../runtime/beatmap/ControlPoint';
import type { Group } from '../../../runtime/storyboard/Group';
import type { Layer } from '../../../runtime/storyboard/Layer';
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
import type { Triangle2d } from '../../../runtime/storyboard/Triangle2d';
import type { Triangle3d } from '../../../runtime/storyboard/Triangle3d';
import type { World } from '../../../runtime/scene/World';
import type { BeatmapCreateOptions, BeatmapNameOptions, ControlPointCreateOptions, FftFrequencyOptions, GeneratorAssignDifficultyOptions, GeneratorAssignMapsetOptions, GeneratorCamera2dCreateOptions, GeneratorCamera3dCreateOptions, GeneratorContextOptions, GeneratorSelectDifficultyOptions, GeneratorSelectMapsetOptions, GeneratorTimelineCreateOptions, GeneratorTimelineInfoOptions, GeneratorTimelineSelectOptions, GetFftOptions, LayerHandleOptions, Line2dCreateOptions, Line3dCreateOptions, Line3dExCreateOptions, Mesh2dCreateOptions, Mesh3dCreateOptions, Node2dCreateOptions, Node3dCreateOptions, PathOptions, RandomIntOptions, RandomOptions, RandomSeedOptions, SceneCreateOptions, SceneGenerateOptions, Sprite2dCreateOptions, Sprite3dCreateOptions, TextRequestOptions, TimeOptions, TimingTickSpanOptions, Triangle2dCreateOptions, Triangle3dCreateOptions, WorldCreateOptions } from '../../../options';
import type { IOContext } from '@tochii/osb-sdk-wasm/types';
import { isBeatmapCreateOptions, isBeatmapNameOptions, isControlPointCreateOptions, isFftFrequencyOptions, isGeneratorAssignDifficultyOptions, isGeneratorAssignMapsetOptions, isGeneratorCamera2dCreateOptions, isGeneratorCamera3dCreateOptions, isGeneratorContextOptions, isGeneratorSelectDifficultyOptions, isGeneratorSelectMapsetOptions, isGeneratorTimelineCreateOptions, isGeneratorTimelineInfoOptions, isGeneratorTimelineSelectOptions, isGetFftOptions, isLine2dCreateOptions, isLine3dCreateOptions, isLine3dExCreateOptions, isMesh2dCreateOptions, isMesh3dCreateOptions, isNode2dCreateOptions, isNode3dCreateOptions, isPathOptions, isRandomIntOptions, isRandomOptions, isRandomSeedOptions, isSceneCreateOptions, isSceneGenerateOptions, isSprite2dCreateOptions, isSprite3dCreateOptions, isTextRequestOptions, isTimeOptions, isTimingTickSpanOptions, isTriangle2dCreateOptions, isTriangle3dCreateOptions, isWorldCreateOptions } from '../../../options';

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
     * @param timeline The target timeline index (defaults to the active timeline).
     *
     * @returns The active timeline context information
     */
    async activeContext(time: number | null, timeline: number | null): Promise<TimelineContextInfo>;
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
    async activeContext(optionsOrTime?: GeneratorTimelineInfoOptions | number | null, timeline?: number | null): Promise<TimelineContextInfo> {
        const options: GeneratorTimelineInfoOptions = isGeneratorTimelineInfoOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime, timeline: timeline } as GeneratorTimelineInfoOptions);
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
     * @param timeline The target timeline index (defaults to the active timeline).
     *
     * @returns The active timeline selection
     */
    async activeTimeline(time: number | null, timeline: number | null): Promise<ActiveItemResult>;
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
    async activeTimeline(optionsOrTime?: GeneratorTimelineInfoOptions | number | null, timeline?: number | null): Promise<ActiveItemResult> {
        const options: GeneratorTimelineInfoOptions = isGeneratorTimelineInfoOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime, timeline: timeline } as GeneratorTimelineInfoOptions);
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
    async addDependency(optionsOrPath?: PathOptions | string): Promise<void> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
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
     * @param mapset The target mapset name (defaults to the active mapset).
     *
     * @returns The updated timeline context information
     */
    async assignDifficulty(beatmap: BeatmapModel, mapset: string | null): Promise<TimelineContextInfo>;
    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * @param beatmap The `.osu` beatmap difficulty to assign.
     * @param mapset The target mapset name (defaults to the active mapset).
     * @param select Whether to activate the difficulty (default `true`).
     *
     * @returns The updated timeline context information
     */
    async assignDifficulty(beatmap: BeatmapModel, mapset: string | null, select: boolean | null): Promise<TimelineContextInfo>;
    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * @param beatmap The `.osu` beatmap difficulty to assign.
     * @param mapset The target mapset name (defaults to the active mapset).
     * @param select Whether to activate the difficulty (default `true`).
     * @param timeline The target timeline index (defaults to the active timeline).
     *
     * @returns The updated timeline context information
     */
    async assignDifficulty(beatmap: BeatmapModel, mapset: string | null, select: boolean | null, timeline: number | null): Promise<TimelineContextInfo>;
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
    async assignDifficulty(optionsOrBeatmap?: GeneratorAssignDifficultyOptions | BeatmapModel, mapset?: string | null, select?: boolean | null, timeline?: number | null): Promise<TimelineContextInfo> {
        const options: GeneratorAssignDifficultyOptions = isGeneratorAssignDifficultyOptions(optionsOrBeatmap)
            ? optionsOrBeatmap
            : ({ beatmap: optionsOrBeatmap, mapset: mapset, select: select, timeline: timeline } as GeneratorAssignDifficultyOptions);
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
     * @param select Whether to activate the mapset (default `true`).
     *
     * @returns The updated timeline context information
     */
    async assignMapset(mapset: Mapset, select: boolean | null): Promise<TimelineContextInfo>;
    /**
     * Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
     *
     * @param mapset The mapset to assign.
     * @param select Whether to activate the mapset (default `true`).
     * @param timeline The target timeline index (defaults to the active timeline).
     *
     * @returns The updated timeline context information
     */
    async assignMapset(mapset: Mapset, select: boolean | null, timeline: number | null): Promise<TimelineContextInfo>;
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
    async assignMapset(optionsOrMapset?: GeneratorAssignMapsetOptions | Mapset, select?: boolean | null, timeline?: number | null): Promise<TimelineContextInfo> {
        const options: GeneratorAssignMapsetOptions = isGeneratorAssignMapsetOptions(optionsOrMapset)
            ? optionsOrMapset
            : ({ mapset: optionsOrMapset, select: select, timeline: timeline } as GeneratorAssignMapsetOptions);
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
    async beatDurationAt(optionsOrTime?: TimeOptions | number): Promise<number> {
        const options: TimeOptions = isTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as TimeOptions);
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
    async bpmAt(optionsOrTime?: TimeOptions | number): Promise<number> {
        const options: TimeOptions = isTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as TimeOptions);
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
     * @param filesystem The filesystem context (`native` or `memory`; default `native`).
     *
     * @returns The updated generator context metadata
     */
    async configureContext(baseName: string | null, filesystem: FilesystemContext | IOContext | null): Promise<GeneratorContextInfo>;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param filesystem The filesystem context (`native` or `memory`; default `native`).
     * @param height The storyboard height in pixels (default `480`).
     *
     * @returns The updated generator context metadata
     */
    async configureContext(baseName: string | null, filesystem: FilesystemContext | IOContext | null, height: number | null): Promise<GeneratorContextInfo>;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param filesystem The filesystem context (`native` or `memory`; default `native`).
     * @param height The storyboard height in pixels (default `480`).
     * @param mapsetPath The mapset root directory.
     *
     * @returns The updated generator context metadata
     */
    async configureContext(baseName: string | null, filesystem: FilesystemContext | IOContext | null, height: number | null, mapsetPath: string | null): Promise<GeneratorContextInfo>;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param filesystem The filesystem context (`native` or `memory`; default `native`).
     * @param height The storyboard height in pixels (default `480`).
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     *
     * @returns The updated generator context metadata
     */
    async configureContext(baseName: string | null, filesystem: FilesystemContext | IOContext | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null): Promise<GeneratorContextInfo>;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param filesystem The filesystem context (`native` or `memory`; default `native`).
     * @param height The storyboard height in pixels (default `480`).
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     * @param name The script name.
     *
     * @returns The updated generator context metadata
     */
    async configureContext(baseName: string | null, filesystem: FilesystemContext | IOContext | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null): Promise<GeneratorContextInfo>;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param filesystem The filesystem context (`native` or `memory`; default `native`).
     * @param height The storyboard height in pixels (default `480`).
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     * @param name The script name.
     * @param projectPath The project root directory.
     *
     * @returns The updated generator context metadata
     */
    async configureContext(baseName: string | null, filesystem: FilesystemContext | IOContext | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null): Promise<GeneratorContextInfo>;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param filesystem The filesystem context (`native` or `memory`; default `native`).
     * @param height The storyboard height in pixels (default `480`).
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     * @param name The script name.
     * @param projectPath The project root directory.
     * @param randomSeed Optionally reseed the deterministic RNG.
     *
     * @returns The updated generator context metadata
     */
    async configureContext(baseName: string | null, filesystem: FilesystemContext | IOContext | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null, randomSeed: number | null): Promise<GeneratorContextInfo>;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param filesystem The filesystem context (`native` or `memory`; default `native`).
     * @param height The storyboard height in pixels (default `480`).
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     * @param name The script name.
     * @param projectPath The project root directory.
     * @param randomSeed Optionally reseed the deterministic RNG.
     * @param storyboardFolder The storyboard folder name.
     *
     * @returns The updated generator context metadata
     */
    async configureContext(baseName: string | null, filesystem: FilesystemContext | IOContext | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null, randomSeed: number | null, storyboardFolder: string | null): Promise<GeneratorContextInfo>;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param filesystem The filesystem context (`native` or `memory`; default `native`).
     * @param height The storyboard height in pixels (default `480`).
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     * @param name The script name.
     * @param projectPath The project root directory.
     * @param randomSeed Optionally reseed the deterministic RNG.
     * @param storyboardFolder The storyboard folder name.
     * @param width The storyboard width in pixels (default `640`).
     *
     * @returns The updated generator context metadata
     */
    async configureContext(baseName: string | null, filesystem: FilesystemContext | IOContext | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null, randomSeed: number | null, storyboardFolder: string | null, width: number | null): Promise<GeneratorContextInfo>;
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
    async configureContext(optionsOrBaseName?: GeneratorContextOptions | string | null, filesystem?: FilesystemContext | IOContext | null, height?: number | null, mapsetPath?: string | null, multithreaded?: boolean | null, name?: string | null, projectPath?: string | null, randomSeed?: number | null, storyboardFolder?: string | null, width?: number | null): Promise<GeneratorContextInfo> {
        const options: GeneratorContextOptions = isGeneratorContextOptions(optionsOrBaseName)
            ? optionsOrBaseName
            : ({ baseName: optionsOrBaseName, filesystem: filesystem, height: height, mapsetPath: mapsetPath, multithreaded: multithreaded, name: name, projectPath: projectPath, randomSeed: randomSeed, storyboardFolder: storyboardFolder, width: width } as GeneratorContextOptions);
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
    async controlPointAt(optionsOrTime?: TimeOptions | number): Promise<ControlPointModel> {
        const options: TimeOptions = isTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as TimeOptions);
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
     * Create a 2D animation object value.
     *
     * @param texturePath The sprite texture path.
     *
     * @returns Create a 2D animation object value.
     */
    async createAnimation2d(texturePath: string): Promise<Animation2d>;
    /**
     * Create a 2D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @returns Create a 2D animation object value.
     */
    async createAnimation2d(texturePath: string, additive: boolean | null): Promise<Animation2d>;
    /**
     * Create a 2D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     *
     * @returns Create a 2D animation object value.
     */
    async createAnimation2d(texturePath: string, additive: boolean | null, frameDelay: number | null): Promise<Animation2d>;
    /**
     * Create a 2D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     *
     * @returns Create a 2D animation object value.
     */
    async createAnimation2d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null): Promise<Animation2d>;
    /**
     * Create a 2D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     *
     * @returns Create a 2D animation object value.
     */
    async createAnimation2d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null): Promise<Animation2d>;
    /**
     * Create a 2D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     *
     * @returns Create a 2D animation object value.
     */
    async createAnimation2d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null): Promise<Animation2d>;
    /**
     * Create a 2D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 2D anchor origin.
     *
     * @returns Create a 2D animation object value.
     */
    async createAnimation2d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null, origin: OsbOrigin | null): Promise<Animation2d>;
    /**
     * Create a 2D animation object value.
     *
     * @param options Create a 2D sprite node value.
     *
     * @returns Create a 2D animation object value.
     */
    async createAnimation2d(options: Sprite2dCreateOptions): Promise<Animation2d>;
    /**
     * Create a 2D animation object value.
     *
     * @param options Create a 2D sprite node value.
     *
     * @returns Create a 2D animation object value.
     */
    async createAnimation2d(optionsOrTexturePath?: Sprite2dCreateOptions | string, additive?: boolean | null, frameDelay?: number | null, frames?: number | null, loopType?: OsbLoopType | null, name?: string | null, origin?: OsbOrigin | null): Promise<Animation2d> {
        const options: Sprite2dCreateOptions = isSprite2dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, additive: additive, frameDelay: frameDelay, frames: frames, loopType: loopType, name: name, origin: origin } as Sprite2dCreateOptions);
        const value = await this.api.createAnimation2d(options);
        return this.createValueClient('Animation2d', value) as Animation2d;
    }

    /**
     * Create a 3D animation object value.
     *
     * @param texturePath The sprite texture path.
     *
     * @returns Create a 3D animation object value.
     */
    async createAnimation3d(texturePath: string): Promise<Animation3d>;
    /**
     * Create a 3D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @returns Create a 3D animation object value.
     */
    async createAnimation3d(texturePath: string, additive: boolean | null): Promise<Animation3d>;
    /**
     * Create a 3D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     *
     * @returns Create a 3D animation object value.
     */
    async createAnimation3d(texturePath: string, additive: boolean | null, frameDelay: number | null): Promise<Animation3d>;
    /**
     * Create a 3D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     *
     * @returns Create a 3D animation object value.
     */
    async createAnimation3d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null): Promise<Animation3d>;
    /**
     * Create a 3D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     *
     * @returns Create a 3D animation object value.
     */
    async createAnimation3d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null): Promise<Animation3d>;
    /**
     * Create a 3D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     *
     * @returns Create a 3D animation object value.
     */
    async createAnimation3d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null): Promise<Animation3d>;
    /**
     * Create a 3D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 3D anchor origin id (`0..8`).
     *
     * @returns Create a 3D animation object value.
     */
    async createAnimation3d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null, origin: number | null): Promise<Animation3d>;
    /**
     * Create a 3D animation object value.
     *
     * @param options Create a 3D sprite node value.
     *
     * @returns Create a 3D animation object value.
     */
    async createAnimation3d(options: Sprite3dCreateOptions): Promise<Animation3d>;
    /**
     * Create a 3D animation object value.
     *
     * @param options Create a 3D sprite node value.
     *
     * @returns Create a 3D animation object value.
     */
    async createAnimation3d(optionsOrTexturePath?: Sprite3dCreateOptions | string, additive?: boolean | null, frameDelay?: number | null, frames?: number | null, loopType?: OsbLoopType | null, name?: string | null, origin?: number | null): Promise<Animation3d> {
        const options: Sprite3dCreateOptions = isSprite3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, additive: additive, frameDelay: frameDelay, frames: frames, loopType: loopType, name: name, origin: origin } as Sprite3dCreateOptions);
        const value = await this.api.createAnimation3d(options);
        return this.createValueClient('Animation3d', value) as Animation3d;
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
     * @param artist The map artist.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string, audioFilename: string): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[]): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[]): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[]): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[]): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     * @param id The beatmap id.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number, id: number): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     * @param id The beatmap id.
     * @param mode The ruleset mode.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number, id: number, mode: number): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     * @param id The beatmap id.
     * @param mode The ruleset mode.
     * @param overallDifficulty Overall difficulty.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number, id: number, mode: number, overallDifficulty: number): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     * @param id The beatmap id.
     * @param mode The ruleset mode.
     * @param overallDifficulty Overall difficulty.
     * @param sliderMultiplier Slider velocity multiplier.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number, id: number, mode: number, overallDifficulty: number, sliderMultiplier: number): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     * @param id The beatmap id.
     * @param mode The ruleset mode.
     * @param overallDifficulty Overall difficulty.
     * @param sliderMultiplier Slider velocity multiplier.
     * @param sliderTickRate Slider tick rate.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number, id: number, mode: number, overallDifficulty: number, sliderMultiplier: number, sliderTickRate: number): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     * @param id The beatmap id.
     * @param mode The ruleset mode.
     * @param overallDifficulty Overall difficulty.
     * @param sliderMultiplier Slider velocity multiplier.
     * @param sliderTickRate Slider tick rate.
     * @param stackLeniency Stack leniency.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number, id: number, mode: number, overallDifficulty: number, sliderMultiplier: number, sliderTickRate: number, stackLeniency: number): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     * @param id The beatmap id.
     * @param mode The ruleset mode.
     * @param overallDifficulty Overall difficulty.
     * @param sliderMultiplier Slider velocity multiplier.
     * @param sliderTickRate Slider tick rate.
     * @param stackLeniency Stack leniency.
     * @param timingPoints Timing points.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number, id: number, mode: number, overallDifficulty: number, sliderMultiplier: number, sliderTickRate: number, stackLeniency: number, timingPoints: ControlPointModel[]): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     * @param id The beatmap id.
     * @param mode The ruleset mode.
     * @param overallDifficulty Overall difficulty.
     * @param sliderMultiplier Slider velocity multiplier.
     * @param sliderTickRate Slider tick rate.
     * @param stackLeniency Stack leniency.
     * @param timingPoints Timing points.
     * @param title The map title.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number, id: number, mode: number, overallDifficulty: number, sliderMultiplier: number, sliderTickRate: number, stackLeniency: number, timingPoints: ControlPointModel[], title: string): Promise<Beatmap>;
    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     * @param id The beatmap id.
     * @param mode The ruleset mode.
     * @param overallDifficulty Overall difficulty.
     * @param sliderMultiplier Slider velocity multiplier.
     * @param sliderTickRate Slider tick rate.
     * @param stackLeniency Stack leniency.
     * @param timingPoints Timing points.
     * @param title The map title.
     * @param version The difficulty name.
     *
     * @returns Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    async createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number, id: number, mode: number, overallDifficulty: number, sliderMultiplier: number, sliderTickRate: number, stackLeniency: number, timingPoints: ControlPointModel[], title: string, version: string): Promise<Beatmap>;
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
    async createBeatmap(optionsOrApproachRate?: BeatmapCreateOptions | number, artist?: string, audioFilename?: string, backgroundPath?: string | null, bookmarks?: number[], breaks?: BeatmapBreak[], circleSize?: number, comboColors?: Color4[], creator?: string, formatVersion?: number, hitObjects?: HitObject[], hpDrainRate?: number, id?: number, mode?: number, overallDifficulty?: number, sliderMultiplier?: number, sliderTickRate?: number, stackLeniency?: number, timingPoints?: ControlPointModel[], title?: string, version?: string): Promise<Beatmap> {
        const options: BeatmapCreateOptions = isBeatmapCreateOptions(optionsOrApproachRate)
            ? optionsOrApproachRate
            : ({ approachRate: optionsOrApproachRate, artist: artist, audioFilename: audioFilename, backgroundPath: backgroundPath, bookmarks: bookmarks, breaks: breaks, circleSize: circleSize, comboColors: comboColors, creator: creator, formatVersion: formatVersion, hitObjects: hitObjects, hpDrainRate: hpDrainRate, id: id, mode: mode, overallDifficulty: overallDifficulty, sliderMultiplier: sliderMultiplier, sliderTickRate: sliderTickRate, stackLeniency: stackLeniency, timingPoints: timingPoints, title: title, version: version } as BeatmapCreateOptions);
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
     * @param name An optional camera name for generator lookups.
     *
     * @returns A new 2D camera value
     */
    async createCamera2d(index: number | null, name: string | null): Promise<Camera2d>;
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
    async createCamera2d(optionsOrIndex?: GeneratorCamera2dCreateOptions | number | null, name?: string | null): Promise<Camera2d> {
        const options: GeneratorCamera2dCreateOptions = isGeneratorCamera2dCreateOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as GeneratorCamera2dCreateOptions);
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
     * @param kind The 3D projection kind (default perspective).
     *
     * @returns A new 3D camera value
     */
    async createCamera3d(index: number | null, kind: Camera3dKind | null): Promise<Camera3d>;
    /**
     * Create an empty 3D camera value for use in a world.
     *
     * @param index An optional camera selection index.
     * @param kind The 3D projection kind (default perspective).
     * @param name An optional camera name for generator lookups.
     *
     * @returns A new 3D camera value
     */
    async createCamera3d(index: number | null, kind: Camera3dKind | null, name: string | null): Promise<Camera3d>;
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
    async createCamera3d(optionsOrIndex?: GeneratorCamera3dCreateOptions | number | null, kind?: Camera3dKind | null, name?: string | null): Promise<Camera3d> {
        const options: GeneratorCamera3dCreateOptions = isGeneratorCamera3dCreateOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, kind: kind, name: name } as GeneratorCamera3dCreateOptions);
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
     * @param beatPerMeasure Beats per measure.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    async createControlPoint(beatDuration: number, beatPerMeasure: number): Promise<ControlPoint>;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param beatPerMeasure Beats per measure.
     * @param customSampleSet The custom sample-set index.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    async createControlPoint(beatDuration: number, beatPerMeasure: number, customSampleSet: number): Promise<ControlPoint>;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param beatPerMeasure Beats per measure.
     * @param customSampleSet The custom sample-set index.
     * @param effectFlags The osu! effect flags bitfield.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    async createControlPoint(beatDuration: number, beatPerMeasure: number, customSampleSet: number, effectFlags: number): Promise<ControlPoint>;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param beatPerMeasure Beats per measure.
     * @param customSampleSet The custom sample-set index.
     * @param effectFlags The osu! effect flags bitfield.
     * @param isKiai Whether kiai time is active.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    async createControlPoint(beatDuration: number, beatPerMeasure: number, customSampleSet: number, effectFlags: number, isKiai: boolean): Promise<ControlPoint>;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param beatPerMeasure Beats per measure.
     * @param customSampleSet The custom sample-set index.
     * @param effectFlags The osu! effect flags bitfield.
     * @param isKiai Whether kiai time is active.
     * @param omitFirstBarLine Whether the first bar line is omitted.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    async createControlPoint(beatDuration: number, beatPerMeasure: number, customSampleSet: number, effectFlags: number, isKiai: boolean, omitFirstBarLine: boolean): Promise<ControlPoint>;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param beatPerMeasure Beats per measure.
     * @param customSampleSet The custom sample-set index.
     * @param effectFlags The osu! effect flags bitfield.
     * @param isKiai Whether kiai time is active.
     * @param omitFirstBarLine Whether the first bar line is omitted.
     * @param sampleSet The sample set.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    async createControlPoint(beatDuration: number, beatPerMeasure: number, customSampleSet: number, effectFlags: number, isKiai: boolean, omitFirstBarLine: boolean, sampleSet: SampleSet): Promise<ControlPoint>;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param beatPerMeasure Beats per measure.
     * @param customSampleSet The custom sample-set index.
     * @param effectFlags The osu! effect flags bitfield.
     * @param isKiai Whether kiai time is active.
     * @param omitFirstBarLine Whether the first bar line is omitted.
     * @param sampleSet The sample set.
     * @param speedMultiplier Slider velocity multiplier.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    async createControlPoint(beatDuration: number, beatPerMeasure: number, customSampleSet: number, effectFlags: number, isKiai: boolean, omitFirstBarLine: boolean, sampleSet: SampleSet, speedMultiplier: number): Promise<ControlPoint>;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param beatPerMeasure Beats per measure.
     * @param customSampleSet The custom sample-set index.
     * @param effectFlags The osu! effect flags bitfield.
     * @param isKiai Whether kiai time is active.
     * @param omitFirstBarLine Whether the first bar line is omitted.
     * @param sampleSet The sample set.
     * @param speedMultiplier Slider velocity multiplier.
     * @param time The point's start time in milliseconds.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    async createControlPoint(beatDuration: number, beatPerMeasure: number, customSampleSet: number, effectFlags: number, isKiai: boolean, omitFirstBarLine: boolean, sampleSet: SampleSet, speedMultiplier: number, time: number): Promise<ControlPoint>;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param beatPerMeasure Beats per measure.
     * @param customSampleSet The custom sample-set index.
     * @param effectFlags The osu! effect flags bitfield.
     * @param isKiai Whether kiai time is active.
     * @param omitFirstBarLine Whether the first bar line is omitted.
     * @param sampleSet The sample set.
     * @param speedMultiplier Slider velocity multiplier.
     * @param time The point's start time in milliseconds.
     * @param timingChange Whether this is a red line.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    async createControlPoint(beatDuration: number, beatPerMeasure: number, customSampleSet: number, effectFlags: number, isKiai: boolean, omitFirstBarLine: boolean, sampleSet: SampleSet, speedMultiplier: number, time: number, timingChange: boolean): Promise<ControlPoint>;
    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param beatPerMeasure Beats per measure.
     * @param customSampleSet The custom sample-set index.
     * @param effectFlags The osu! effect flags bitfield.
     * @param isKiai Whether kiai time is active.
     * @param omitFirstBarLine Whether the first bar line is omitted.
     * @param sampleSet The sample set.
     * @param speedMultiplier Slider velocity multiplier.
     * @param time The point's start time in milliseconds.
     * @param timingChange Whether this is a red line.
     * @param volume The default sample volume.
     *
     * @returns Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    async createControlPoint(beatDuration: number, beatPerMeasure: number, customSampleSet: number, effectFlags: number, isKiai: boolean, omitFirstBarLine: boolean, sampleSet: SampleSet, speedMultiplier: number, time: number, timingChange: boolean, volume: number): Promise<ControlPoint>;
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
    async createControlPoint(optionsOrBeatDuration?: ControlPointCreateOptions | number, beatPerMeasure?: number, customSampleSet?: number, effectFlags?: number, isKiai?: boolean, omitFirstBarLine?: boolean, sampleSet?: SampleSet, speedMultiplier?: number, time?: number, timingChange?: boolean, volume?: number): Promise<ControlPoint> {
        const options: ControlPointCreateOptions = isControlPointCreateOptions(optionsOrBeatDuration)
            ? optionsOrBeatDuration
            : ({ beatDuration: optionsOrBeatDuration, beatPerMeasure: beatPerMeasure, customSampleSet: customSampleSet, effectFlags: effectFlags, isKiai: isKiai, omitFirstBarLine: omitFirstBarLine, sampleSet: sampleSet, speedMultiplier: speedMultiplier, time: time, timingChange: timingChange, volume: volume } as ControlPointCreateOptions);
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
     * Create a 2D line object value.
     *
     * @param texturePath The line texture path.
     *
     * @returns Create a 2D line object value.
     */
    async createLine2d(texturePath: string): Promise<Line2d>;
    /**
     * Create a 2D line object value.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Create a 2D line object value.
     */
    async createLine2d(texturePath: string, bitmapSize: number[] | null): Promise<Line2d>;
    /**
     * Create a 2D line object value.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     *
     * @returns Create a 2D line object value.
     */
    async createLine2d(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Promise<Line2d>;
    /**
     * Create a 2D line object value.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     * @param name An optional line node name for generator lookups.
     *
     * @returns Create a 2D line object value.
     */
    async createLine2d(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null, name: string | null): Promise<Line2d>;
    /**
     * Create a 2D line object value.
     *
     * @param options Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns Create a 2D line object value.
     */
    async createLine2d(options: Line2dCreateOptions): Promise<Line2d>;
    /**
     * Create a 2D line object value.
     *
     * @param options Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns Create a 2D line object value.
     */
    async createLine2d(optionsOrTexturePath?: Line2dCreateOptions | string, bitmapSize?: number[] | null, origin?: OsbOrigin | null, name?: string | null): Promise<Line2d> {
        const options: Line2dCreateOptions = isLine2dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, origin: origin, name: name } as Line2dCreateOptions);
        const value = await this.api.createLine2d(options);
        return this.createValueClient('Line2d', value) as Line2d;
    }

    /**
     * Create a 3D line object value.
     *
     * @param texturePath The line texture path.
     *
     * @returns Create a 3D line object value.
     */
    async createLine3d(texturePath: string): Promise<Line3d>;
    /**
     * Create a 3D line object value.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Create a 3D line object value.
     */
    async createLine3d(texturePath: string, bitmapSize: number[] | null): Promise<Line3d>;
    /**
     * Create a 3D line object value.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional line node name for generator lookups.
     *
     * @returns Create a 3D line object value.
     */
    async createLine3d(texturePath: string, bitmapSize: number[] | null, name: string | null): Promise<Line3d>;
    /**
     * Create a 3D line object value.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional line node name for generator lookups.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @returns Create a 3D line object value.
     */
    async createLine3d(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Promise<Line3d>;
    /**
     * Create a 3D line object value.
     *
     * @param options Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns Create a 3D line object value.
     */
    async createLine3d(options: Line3dCreateOptions): Promise<Line3d>;
    /**
     * Create a 3D line object value.
     *
     * @param options Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns Create a 3D line object value.
     */
    async createLine3d(optionsOrTexturePath?: Line3dCreateOptions | string, bitmapSize?: number[] | null, name?: string | null, origin?: number | null): Promise<Line3d> {
        const options: Line3dCreateOptions = isLine3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, name: name, origin: origin } as Line3dCreateOptions);
        const value = await this.api.createLine3d(options);
        return this.createValueClient('Line3d', value) as Line3d;
    }

    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     *
     * @returns Create an extended 3D line object value.
     */
    async createLine3dEx(texturePath: string): Promise<Line3d>;
    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Create an extended 3D line object value.
     */
    async createLine3dEx(texturePath: string, bitmapSize: number[] | null): Promise<Line3d>;
    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     *
     * @returns Create an extended 3D line object value.
     */
    async createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null): Promise<Line3d>;
    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     *
     * @returns Create an extended 3D line object value.
     */
    async createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null): Promise<Line3d>;
    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     *
     * @returns Create an extended 3D line object value.
     */
    async createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null): Promise<Line3d>;
    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     *
     * @returns Create an extended 3D line object value.
     */
    async createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null): Promise<Line3d>;
    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     *
     * @returns Create an extended 3D line object value.
     */
    async createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null): Promise<Line3d>;
    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     *
     * @returns Create an extended 3D line object value.
     */
    async createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null): Promise<Line3d>;
    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     * @param endThickness Initial end thickness multiplier.
     *
     * @returns Create an extended 3D line object value.
     */
    async createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null): Promise<Line3d>;
    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     * @param endThickness Initial end thickness multiplier.
     * @param orientedCaps Whether caps rotate with the line direction.
     *
     * @returns Create an extended 3D line object value.
     */
    async createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null, orientedCaps: boolean | null): Promise<Line3d>;
    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     * @param endThickness Initial end thickness multiplier.
     * @param orientedCaps Whether caps rotate with the line direction.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @returns Create an extended 3D line object value.
     */
    async createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null, orientedCaps: boolean | null, origin: number | null): Promise<Line3d>;
    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     * @param endThickness Initial end thickness multiplier.
     * @param orientedCaps Whether caps rotate with the line direction.
     * @param origin The line anchor origin id (`0..8`).
     * @param startThickness Initial start thickness multiplier.
     *
     * @returns Create an extended 3D line object value.
     */
    async createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null, orientedCaps: boolean | null, origin: number | null, startThickness: number | null): Promise<Line3d>;
    /**
     * Create an extended 3D line object value.
     *
     * @param options A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @returns Create an extended 3D line object value.
     */
    async createLine3dEx(options: Line3dExCreateOptions): Promise<Line3d>;
    /**
     * Create an extended 3D line object value.
     *
     * @param options A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @returns Create an extended 3D line object value.
     */
    async createLine3dEx(optionsOrTexturePath?: Line3dExCreateOptions | string, bitmapSize?: number[] | null, capOverlap?: number | null, capSprite?: string | null, edgeOverlap?: number | null, edgeSprite?: string | null, enableEndCap?: boolean | null, enableStartCap?: boolean | null, endThickness?: number | null, orientedCaps?: boolean | null, origin?: number | null, startThickness?: number | null): Promise<Line3d> {
        const options: Line3dExCreateOptions = isLine3dExCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, capOverlap: capOverlap, capSprite: capSprite, edgeOverlap: edgeOverlap, edgeSprite: edgeSprite, enableEndCap: enableEndCap, enableStartCap: enableStartCap, endThickness: endThickness, orientedCaps: orientedCaps, origin: origin, startThickness: startThickness } as Line3dExCreateOptions);
        const value = await this.api.createLine3dEx(options);
        return this.createValueClient('Line3d', value) as Line3d;
    }

    /**
     * Create a 2D mesh object value.
     *
     * @returns Create a 2D mesh object value.
     */
    async createMesh2d(): Promise<Mesh2d>;
    /**
     * Create a 2D mesh object value.
     *
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Create a 2D mesh object value.
     */
    async createMesh2d(bitmapSize: number[] | null): Promise<Mesh2d>;
    /**
     * Create a 2D mesh object value.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     *
     * @returns Create a 2D mesh object value.
     */
    async createMesh2d(bitmapSize: number[] | null, name: string | null): Promise<Mesh2d>;
    /**
     * Create a 2D mesh object value.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     * @param origin The texture anchor origin.
     *
     * @returns Create a 2D mesh object value.
     */
    async createMesh2d(bitmapSize: number[] | null, name: string | null, origin: OsbOrigin | null): Promise<Mesh2d>;
    /**
     * Create a 2D mesh object value.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     * @param origin The texture anchor origin.
     * @param texturePath The default texture path.
     *
     * @returns Create a 2D mesh object value.
     */
    async createMesh2d(bitmapSize: number[] | null, name: string | null, origin: OsbOrigin | null, texturePath: string | null): Promise<Mesh2d>;
    /**
     * Create a 2D mesh object value.
     *
     * @param options Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @returns Create a 2D mesh object value.
     */
    async createMesh2d(options: Mesh2dCreateOptions): Promise<Mesh2d>;
    /**
     * Create a 2D mesh object value.
     *
     * @param options Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @returns Create a 2D mesh object value.
     */
    async createMesh2d(optionsOrBitmapSize?: Mesh2dCreateOptions | number[] | null, name?: string | null, origin?: OsbOrigin | null, texturePath?: string | null): Promise<Mesh2d> {
        const options: Mesh2dCreateOptions = isMesh2dCreateOptions(optionsOrBitmapSize)
            ? optionsOrBitmapSize
            : ({ bitmapSize: optionsOrBitmapSize, name: name, origin: origin, texturePath: texturePath } as Mesh2dCreateOptions);
        const value = await this.api.createMesh2d(options);
        return this.createValueClient('Mesh2d', value) as Mesh2d;
    }

    /**
     * Create a 3D mesh object value.
     *
     * @returns Create a 3D mesh object value.
     */
    async createMesh3d(): Promise<Mesh3d>;
    /**
     * Create a 3D mesh object value.
     *
     * @param name A label for debugging.
     *
     * @returns Create a 3D mesh object value.
     */
    async createMesh3d(name: string | null): Promise<Mesh3d>;
    /**
     * Create a 3D mesh object value.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @returns Create a 3D mesh object value.
     */
    async createMesh3d(options: Mesh3dCreateOptions): Promise<Mesh3d>;
    /**
     * Create a 3D mesh object value.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @returns Create a 3D mesh object value.
     */
    async createMesh3d(optionsOrName?: Mesh3dCreateOptions | string | null): Promise<Mesh3d> {
        const options: Mesh3dCreateOptions = isMesh3dCreateOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as Mesh3dCreateOptions);
        const value = await this.api.createMesh3d(options);
        return this.createValueClient('Mesh3d', value) as Mesh3d;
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
    async createNode2d(optionsOrLayer?: Node2dCreateOptions | Layer | OsbLayer | string | null, name?: string | null): Promise<Node2d> {
        const options: Node2dCreateOptions = isNode2dCreateOptions(optionsOrLayer)
            ? optionsOrLayer
            : ({ layer: optionsOrLayer, name: name } as Node2dCreateOptions);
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
    async createNode3d(optionsOrLayer?: Node3dCreateOptions | Layer | OsbLayer | string | null, name?: string | null): Promise<Node3d> {
        const options: Node3dCreateOptions = isNode3dCreateOptions(optionsOrLayer)
            ? optionsOrLayer
            : ({ layer: optionsOrLayer, name: name } as Node3dCreateOptions);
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
    async createObject2d(optionsOrLayer?: Node2dCreateOptions | Layer | OsbLayer | string | null, name?: string | null): Promise<Object2d> {
        const options: Node2dCreateOptions = isNode2dCreateOptions(optionsOrLayer)
            ? optionsOrLayer
            : ({ layer: optionsOrLayer, name: name } as Node2dCreateOptions);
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
    async createObject3d(optionsOrLayer?: Node3dCreateOptions | Layer | OsbLayer | string | null, name?: string | null): Promise<Object3d> {
        const options: Node3dCreateOptions = isNode3dCreateOptions(optionsOrLayer)
            ? optionsOrLayer
            : ({ layer: optionsOrLayer, name: name } as Node3dCreateOptions);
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
     * @param name An optional scene name for generator lookups.
     *
     * @returns A new empty 2D scene value
     */
    async createScene2d(index: number | null, name: string | null): Promise<Scene2d>;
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
    async createScene2d(optionsOrIndex?: SceneCreateOptions | number | null, name?: string | null): Promise<Scene2d> {
        const options: SceneCreateOptions = isSceneCreateOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as SceneCreateOptions);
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
     * @param name An optional scene name for generator lookups.
     *
     * @returns A new empty 3D scene value
     */
    async createScene3d(index: number | null, name: string | null): Promise<Scene3d>;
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
    async createScene3d(optionsOrIndex?: SceneCreateOptions | number | null, name?: string | null): Promise<Scene3d> {
        const options: SceneCreateOptions = isSceneCreateOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as SceneCreateOptions);
        const value = await this.api.createScene3d(options);
        return this.createValueClient('Scene3d', value) as Scene3d;
    }

    /**
     * Create a 2D sprite object value.
     *
     * @param texturePath The sprite texture path.
     *
     * @returns Create a 2D sprite object value.
     */
    async createSprite2d(texturePath: string): Promise<Sprite2d>;
    /**
     * Create a 2D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @returns Create a 2D sprite object value.
     */
    async createSprite2d(texturePath: string, additive: boolean | null): Promise<Sprite2d>;
    /**
     * Create a 2D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     *
     * @returns Create a 2D sprite object value.
     */
    async createSprite2d(texturePath: string, additive: boolean | null, frameDelay: number | null): Promise<Sprite2d>;
    /**
     * Create a 2D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     *
     * @returns Create a 2D sprite object value.
     */
    async createSprite2d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null): Promise<Sprite2d>;
    /**
     * Create a 2D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     *
     * @returns Create a 2D sprite object value.
     */
    async createSprite2d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null): Promise<Sprite2d>;
    /**
     * Create a 2D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     *
     * @returns Create a 2D sprite object value.
     */
    async createSprite2d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null): Promise<Sprite2d>;
    /**
     * Create a 2D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 2D anchor origin.
     *
     * @returns Create a 2D sprite object value.
     */
    async createSprite2d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null, origin: OsbOrigin | null): Promise<Sprite2d>;
    /**
     * Create a 2D sprite object value.
     *
     * @param options Create a 2D sprite node value.
     *
     * @returns Create a 2D sprite object value.
     */
    async createSprite2d(options: Sprite2dCreateOptions): Promise<Sprite2d>;
    /**
     * Create a 2D sprite object value.
     *
     * @param options Create a 2D sprite node value.
     *
     * @returns Create a 2D sprite object value.
     */
    async createSprite2d(optionsOrTexturePath?: Sprite2dCreateOptions | string, additive?: boolean | null, frameDelay?: number | null, frames?: number | null, loopType?: OsbLoopType | null, name?: string | null, origin?: OsbOrigin | null): Promise<Sprite2d> {
        const options: Sprite2dCreateOptions = isSprite2dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, additive: additive, frameDelay: frameDelay, frames: frames, loopType: loopType, name: name, origin: origin } as Sprite2dCreateOptions);
        const value = await this.api.createSprite2d(options);
        return this.createValueClient('Sprite2d', value) as Sprite2d;
    }

    /**
     * Create a 3D sprite object value.
     *
     * @param texturePath The sprite texture path.
     *
     * @returns Create a 3D sprite object value.
     */
    async createSprite3d(texturePath: string): Promise<Sprite3d>;
    /**
     * Create a 3D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @returns Create a 3D sprite object value.
     */
    async createSprite3d(texturePath: string, additive: boolean | null): Promise<Sprite3d>;
    /**
     * Create a 3D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     *
     * @returns Create a 3D sprite object value.
     */
    async createSprite3d(texturePath: string, additive: boolean | null, frameDelay: number | null): Promise<Sprite3d>;
    /**
     * Create a 3D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     *
     * @returns Create a 3D sprite object value.
     */
    async createSprite3d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null): Promise<Sprite3d>;
    /**
     * Create a 3D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     *
     * @returns Create a 3D sprite object value.
     */
    async createSprite3d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null): Promise<Sprite3d>;
    /**
     * Create a 3D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     *
     * @returns Create a 3D sprite object value.
     */
    async createSprite3d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null): Promise<Sprite3d>;
    /**
     * Create a 3D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 3D anchor origin id (`0..8`).
     *
     * @returns Create a 3D sprite object value.
     */
    async createSprite3d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null, origin: number | null): Promise<Sprite3d>;
    /**
     * Create a 3D sprite object value.
     *
     * @param options Create a 3D sprite node value.
     *
     * @returns Create a 3D sprite object value.
     */
    async createSprite3d(options: Sprite3dCreateOptions): Promise<Sprite3d>;
    /**
     * Create a 3D sprite object value.
     *
     * @param options Create a 3D sprite node value.
     *
     * @returns Create a 3D sprite object value.
     */
    async createSprite3d(optionsOrTexturePath?: Sprite3dCreateOptions | string, additive?: boolean | null, frameDelay?: number | null, frames?: number | null, loopType?: OsbLoopType | null, name?: string | null, origin?: number | null): Promise<Sprite3d> {
        const options: Sprite3dCreateOptions = isSprite3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, additive: additive, frameDelay: frameDelay, frames: frames, loopType: loopType, name: name, origin: origin } as Sprite3dCreateOptions);
        const value = await this.api.createSprite3d(options);
        return this.createValueClient('Sprite3d', value) as Sprite3d;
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
     * @param name An optional label for the timeline.
     *
     * @returns The new timeline context
     */
    async createTimeline(index: number | null, name: string | null): Promise<TimelineContext>;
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
    async createTimeline(optionsOrIndex?: GeneratorTimelineCreateOptions | number | null, name?: string | null): Promise<TimelineContext> {
        const options: GeneratorTimelineCreateOptions = isGeneratorTimelineCreateOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as GeneratorTimelineCreateOptions);
        return this.api.createTimeline(options);
    }

    /**
     * Create a 2D triangle object value.
     *
     * @param texturePath The triangle texture path.
     *
     * @returns Create a 2D triangle object value.
     */
    async createTriangle2d(texturePath: string): Promise<Triangle2d>;
    /**
     * Create a 2D triangle object value.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Create a 2D triangle object value.
     */
    async createTriangle2d(texturePath: string, bitmapSize: number[] | null): Promise<Triangle2d>;
    /**
     * Create a 2D triangle object value.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     *
     * @returns Create a 2D triangle object value.
     */
    async createTriangle2d(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Promise<Triangle2d>;
    /**
     * Create a 2D triangle object value.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     * @param name An optional triangle node name for generator lookups.
     *
     * @returns Create a 2D triangle object value.
     */
    async createTriangle2d(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null, name: string | null): Promise<Triangle2d>;
    /**
     * Create a 2D triangle object value.
     *
     * @param options Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @returns Create a 2D triangle object value.
     */
    async createTriangle2d(options: Triangle2dCreateOptions): Promise<Triangle2d>;
    /**
     * Create a 2D triangle object value.
     *
     * @param options Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @returns Create a 2D triangle object value.
     */
    async createTriangle2d(optionsOrTexturePath?: Triangle2dCreateOptions | string, bitmapSize?: number[] | null, origin?: OsbOrigin | null, name?: string | null): Promise<Triangle2d> {
        const options: Triangle2dCreateOptions = isTriangle2dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, origin: origin, name: name } as Triangle2dCreateOptions);
        const value = await this.api.createTriangle2d(options);
        return this.createValueClient('Triangle2d', value) as Triangle2d;
    }

    /**
     * Create a 3D triangle object value.
     *
     * @param texturePath The triangle texture path.
     *
     * @returns Create a 3D triangle object value.
     */
    async createTriangle3d(texturePath: string): Promise<Triangle3d>;
    /**
     * Create a 3D triangle object value.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Create a 3D triangle object value.
     */
    async createTriangle3d(texturePath: string, bitmapSize: number[] | null): Promise<Triangle3d>;
    /**
     * Create a 3D triangle object value.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional triangle node name for generator lookups.
     *
     * @returns Create a 3D triangle object value.
     */
    async createTriangle3d(texturePath: string, bitmapSize: number[] | null, name: string | null): Promise<Triangle3d>;
    /**
     * Create a 3D triangle object value.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional triangle node name for generator lookups.
     * @param origin The triangle anchor origin id (`0..8`).
     *
     * @returns Create a 3D triangle object value.
     */
    async createTriangle3d(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Promise<Triangle3d>;
    /**
     * Create a 3D triangle object value.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @returns Create a 3D triangle object value.
     */
    async createTriangle3d(options: Triangle3dCreateOptions): Promise<Triangle3d>;
    /**
     * Create a 3D triangle object value.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @returns Create a 3D triangle object value.
     */
    async createTriangle3d(optionsOrTexturePath?: Triangle3dCreateOptions | string, bitmapSize?: number[] | null, name?: string | null, origin?: number | null): Promise<Triangle3d> {
        const options: Triangle3dCreateOptions = isTriangle3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, name: name, origin: origin } as Triangle3dCreateOptions);
        const value = await this.api.createTriangle3d(options);
        return this.createValueClient('Triangle3d', value) as Triangle3d;
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @returns The created world value
     */
    async createWorld(): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @returns The created world value
     */
    async createWorld(children: Node3dModel[]): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     *
     * @returns The created world value
     */
    async createWorld(children: Node3dModel[], color: Keyframe4[]): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     *
     * @returns The created world value
     */
    async createWorld(children: Node3dModel[], color: Keyframe4[], kind: DimensionKind | null): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     *
     * @returns The created world value
     */
    async createWorld(children: Node3dModel[], color: Keyframe4[], kind: DimensionKind | null, name: string | null): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     *
     * @returns The created world value
     */
    async createWorld(children: Node3dModel[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[]): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     *
     * @returns The created world value
     */
    async createWorld(children: Node3dModel[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[]): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     *
     * @returns The created world value
     */
    async createWorld(children: Node3dModel[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[]): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     *
     * @returns The created world value
     */
    async createWorld(children: Node3dModel[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[]): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     *
     * @returns The created world value
     */
    async createWorld(children: Node3dModel[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[]): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     *
     * @returns The created world value
     */
    async createWorld(children: Node3dModel[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[]): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     * @param rotationY World-root Y-axis rotation keyframes applied to elements in the world.
     *
     * @returns The created world value
     */
    async createWorld(children: Node3dModel[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[], rotationY: Keyframe1[]): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     * @param rotationY World-root Y-axis rotation keyframes applied to elements in the world.
     * @param rotationZ World-root Z-axis rotation keyframes applied to elements in the world.
     *
     * @returns The created world value
     */
    async createWorld(children: Node3dModel[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[]): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     * @param rotationY World-root Y-axis rotation keyframes applied to elements in the world.
     * @param rotationZ World-root Z-axis rotation keyframes applied to elements in the world.
     * @param scale World-root scale keyframes applied to elements in the world.
     *
     * @returns The created world value
     */
    async createWorld(children: Node3dModel[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[], scale: Keyframe3[]): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     * @param rotationY World-root Y-axis rotation keyframes applied to elements in the world.
     * @param rotationZ World-root Z-axis rotation keyframes applied to elements in the world.
     * @param scale World-root scale keyframes applied to elements in the world.
     * @param space The world space configuration.
     *
     * @returns The created world value
     */
    async createWorld(children: Node3dModel[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[], scale: Keyframe3[], space: WorldSpace | null): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     * @param rotationY World-root Y-axis rotation keyframes applied to elements in the world.
     * @param rotationZ World-root Z-axis rotation keyframes applied to elements in the world.
     * @param scale World-root scale keyframes applied to elements in the world.
     * @param space The world space configuration.
     * @param timeline The world node's per-field transform timeline applied to elements in the world.
     *
     * @returns The created world value
     */
    async createWorld(children: Node3dModel[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[], scale: Keyframe3[], space: WorldSpace | null, timeline: TransformTimeline3d | null): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     * @param rotationY World-root Y-axis rotation keyframes applied to elements in the world.
     * @param rotationZ World-root Z-axis rotation keyframes applied to elements in the world.
     * @param scale World-root scale keyframes applied to elements in the world.
     * @param space The world space configuration.
     * @param timeline The world node's per-field transform timeline applied to elements in the world.
     * @param zDepth World-root depth-offset keyframes applied to elements in the world.
     *
     * @returns The created world value
     */
    async createWorld(children: Node3dModel[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[], scale: Keyframe3[], space: WorldSpace | null, timeline: TransformTimeline3d | null, zDepth: Keyframe1[]): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns The created world value
     */
    async createWorld(options: WorldCreateOptions): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns The created world value
     */
    async createWorld(optionsOrChildren?: WorldCreateOptions | Node3dModel[], color?: Keyframe4[], kind?: DimensionKind | null, name?: string | null, opacity?: Keyframe1[], orientation?: Keyframe4[], pivot?: Keyframe3[], position?: Keyframe3[], rotation?: Keyframe3[], rotationX?: Keyframe1[], rotationY?: Keyframe1[], rotationZ?: Keyframe1[], scale?: Keyframe3[], space?: WorldSpace | null, timeline?: TransformTimeline3d | null, zDepth?: Keyframe1[]): Promise<World> {
        const options: WorldCreateOptions = isWorldCreateOptions(optionsOrChildren)
            ? optionsOrChildren
            : ({ children: optionsOrChildren, color: color, kind: kind, name: name, opacity: opacity, orientation: orientation, pivot: pivot, position: position, rotation: rotation, rotationX: rotationX, rotationY: rotationY, rotationZ: rotationZ, scale: scale, space: space, timeline: timeline, zDepth: zDepth } as WorldCreateOptions);
        const value = await this.api.createWorld(options);
        return this.createValueClient('World', value) as World;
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
    async generateScene(optionsOrScene?: SceneGenerateOptions | Scene): Promise<Storyboard> {
        const options: SceneGenerateOptions = isSceneGenerateOptions(optionsOrScene)
            ? optionsOrScene
            : ({ scene: optionsOrScene } as SceneGenerateOptions);
        return this.api.generateScene(options);
    }

    /**
     * Find an animation object in the generator's 2d scene by index or name.
     *
     * @param index The Animation2d index to look up.
     *
     * @returns Find an animation object in the generator's 2d scene by index or name.
     */
    async getAnimation2d(index: number): Promise<Animation2d>;
    /**
     * Find an animation object in the generator's 2d scene by index or name.
     *
     * @param name The Animation2d name to look up.
     *
     * @returns Find an animation object in the generator's 2d scene by index or name.
     */
    async getAnimation2d(name: string): Promise<Animation2d>;
    /**
     * Find an animation object in the generator's 2d scene by index or name.
     *
     * @param indexOrName The Animation2d index or name to look up.
     *
     * @returns Find an animation object in the generator's 2d scene by index or name.
     */
    async getAnimation2d(indexOrName: number | string): Promise<Animation2d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getAnimation2d(request);
        return this.createValueClient('Animation2d', value) as Animation2d;
    }

    /**
     * Find an animation object in the generator's 3d scene by index or name.
     *
     * @param index The Animation3d index to look up.
     *
     * @returns Find an animation object in the generator's 3d scene by index or name.
     */
    async getAnimation3d(index: number): Promise<Animation3d>;
    /**
     * Find an animation object in the generator's 3d scene by index or name.
     *
     * @param name The Animation3d name to look up.
     *
     * @returns Find an animation object in the generator's 3d scene by index or name.
     */
    async getAnimation3d(name: string): Promise<Animation3d>;
    /**
     * Find an animation object in the generator's 3d scene by index or name.
     *
     * @param indexOrName The Animation3d index or name to look up.
     *
     * @returns Find an animation object in the generator's 3d scene by index or name.
     */
    async getAnimation3d(indexOrName: number | string): Promise<Animation3d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getAnimation3d(request);
        return this.createValueClient('Animation3d', value) as Animation3d;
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
    async getBeatmap(optionsOrName?: BeatmapNameOptions | string): Promise<Beatmap> {
        const options: BeatmapNameOptions = isBeatmapNameOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as BeatmapNameOptions);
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
    async getBitmap(optionsOrPath?: PathOptions | string): Promise<BitmapInfo> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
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
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     * @param path Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     * @param path Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
     * @param splitChannels Whether to duplicate each bin into separate channel values.
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null, splitChannels: boolean | null): Promise<FftResult>;
    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     * @param path Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
     * @param splitChannels Whether to duplicate each bin into separate channel values.
     * @param stretch Spectrum stretch factor (1.0 by default).
     *
     * @returns The FFT magnitudes
     */
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null, splitChannels: boolean | null, stretch: number | null): Promise<FftResult>;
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
    async getFft(optionsOrTime?: GetFftOptions | number, magnitudes?: number, cutoff?: number | null, easing?: OsbEasing | null, floatingPointValues?: number | null, frequencyCutoff?: number | null, lengthMultiplier?: number | null, path?: string | null, splitChannels?: boolean | null, stretch?: number | null): Promise<FftResult> {
        const options: GetFftOptions = isGetFftOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime, magnitudes: magnitudes, cutoff: cutoff, easing: easing, floatingPointValues: floatingPointValues, frequencyCutoff: frequencyCutoff, lengthMultiplier: lengthMultiplier, path: path, splitChannels: splitChannels, stretch: stretch } as GetFftOptions);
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
     * @param path Optional audio path (relative to the mapset root) to inspect.
     *
     * @returns The FFT frequency in hertz
     */
    async getFftFrequency(customFrequency: number | null, path: string | null): Promise<number>;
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
    async getFftFrequency(optionsOrCustomFrequency?: FftFrequencyOptions | number | null, path?: string | null): Promise<number> {
        const options: FftFrequencyOptions = isFftFrequencyOptions(optionsOrCustomFrequency)
            ? optionsOrCustomFrequency
            : ({ customFrequency: optionsOrCustomFrequency, path: path } as FftFrequencyOptions);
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
     * Find a line object in the generator's 2d scene by index or name.
     *
     * @param index The Line2d index to look up.
     *
     * @returns Find a line object in the generator's 2d scene by index or name.
     */
    async getLine2d(index: number): Promise<Line2d>;
    /**
     * Find a line object in the generator's 2d scene by index or name.
     *
     * @param name The Line2d name to look up.
     *
     * @returns Find a line object in the generator's 2d scene by index or name.
     */
    async getLine2d(name: string): Promise<Line2d>;
    /**
     * Find a line object in the generator's 2d scene by index or name.
     *
     * @param indexOrName The Line2d index or name to look up.
     *
     * @returns Find a line object in the generator's 2d scene by index or name.
     */
    async getLine2d(indexOrName: number | string): Promise<Line2d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getLine2d(request);
        return this.createValueClient('Line2d', value) as Line2d;
    }

    /**
     * Find a line object in the generator's 3d scene by index or name.
     *
     * @param index The Line3d index to look up.
     *
     * @returns Find a line object in the generator's 3d scene by index or name.
     */
    async getLine3d(index: number): Promise<Line3d>;
    /**
     * Find a line object in the generator's 3d scene by index or name.
     *
     * @param name The Line3d name to look up.
     *
     * @returns Find a line object in the generator's 3d scene by index or name.
     */
    async getLine3d(name: string): Promise<Line3d>;
    /**
     * Find a line object in the generator's 3d scene by index or name.
     *
     * @param indexOrName The Line3d index or name to look up.
     *
     * @returns Find a line object in the generator's 3d scene by index or name.
     */
    async getLine3d(indexOrName: number | string): Promise<Line3d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getLine3d(request);
        return this.createValueClient('Line3d', value) as Line3d;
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
    async getMapsetBitmap(optionsOrPath?: PathOptions | string): Promise<BitmapInfo> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return this.api.getMapsetBitmap(options);
    }

    /**
     * Find a mesh object in the generator's 2d scene by index or name.
     *
     * @param index The Mesh2d index to look up.
     *
     * @returns Find a mesh object in the generator's 2d scene by index or name.
     */
    async getMesh2d(index: number): Promise<Mesh2d>;
    /**
     * Find a mesh object in the generator's 2d scene by index or name.
     *
     * @param name The Mesh2d name to look up.
     *
     * @returns Find a mesh object in the generator's 2d scene by index or name.
     */
    async getMesh2d(name: string): Promise<Mesh2d>;
    /**
     * Find a mesh object in the generator's 2d scene by index or name.
     *
     * @param indexOrName The Mesh2d index or name to look up.
     *
     * @returns Find a mesh object in the generator's 2d scene by index or name.
     */
    async getMesh2d(indexOrName: number | string): Promise<Mesh2d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getMesh2d(request);
        return this.createValueClient('Mesh2d', value) as Mesh2d;
    }

    /**
     * Find a mesh object in the generator's 3d scene by index or name.
     *
     * @param index The Mesh3d index to look up.
     *
     * @returns Find a mesh object in the generator's 3d scene by index or name.
     */
    async getMesh3d(index: number): Promise<Mesh3d>;
    /**
     * Find a mesh object in the generator's 3d scene by index or name.
     *
     * @param name The Mesh3d name to look up.
     *
     * @returns Find a mesh object in the generator's 3d scene by index or name.
     */
    async getMesh3d(name: string): Promise<Mesh3d>;
    /**
     * Find a mesh object in the generator's 3d scene by index or name.
     *
     * @param indexOrName The Mesh3d index or name to look up.
     *
     * @returns Find a mesh object in the generator's 3d scene by index or name.
     */
    async getMesh3d(indexOrName: number | string): Promise<Mesh3d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getMesh3d(request);
        return this.createValueClient('Mesh3d', value) as Mesh3d;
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
    async getProjectBitmap(optionsOrPath?: PathOptions | string): Promise<BitmapInfo> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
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
     * Find a sprite object in the generator's 2d scene by index or name.
     *
     * @param index The Sprite2d index to look up.
     *
     * @returns Find a sprite object in the generator's 2d scene by index or name.
     */
    async getSprite2d(index: number): Promise<Sprite2d>;
    /**
     * Find a sprite object in the generator's 2d scene by index or name.
     *
     * @param name The Sprite2d name to look up.
     *
     * @returns Find a sprite object in the generator's 2d scene by index or name.
     */
    async getSprite2d(name: string): Promise<Sprite2d>;
    /**
     * Find a sprite object in the generator's 2d scene by index or name.
     *
     * @param indexOrName The Sprite2d index or name to look up.
     *
     * @returns Find a sprite object in the generator's 2d scene by index or name.
     */
    async getSprite2d(indexOrName: number | string): Promise<Sprite2d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getSprite2d(request);
        return this.createValueClient('Sprite2d', value) as Sprite2d;
    }

    /**
     * Find a sprite object in the generator's 3d scene by index or name.
     *
     * @param index The Sprite3d index to look up.
     *
     * @returns Find a sprite object in the generator's 3d scene by index or name.
     */
    async getSprite3d(index: number): Promise<Sprite3d>;
    /**
     * Find a sprite object in the generator's 3d scene by index or name.
     *
     * @param name The Sprite3d name to look up.
     *
     * @returns Find a sprite object in the generator's 3d scene by index or name.
     */
    async getSprite3d(name: string): Promise<Sprite3d>;
    /**
     * Find a sprite object in the generator's 3d scene by index or name.
     *
     * @param indexOrName The Sprite3d index or name to look up.
     *
     * @returns Find a sprite object in the generator's 3d scene by index or name.
     */
    async getSprite3d(indexOrName: number | string): Promise<Sprite3d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getSprite3d(request);
        return this.createValueClient('Sprite3d', value) as Sprite3d;
    }

    /**
     * Find a triangle object in the generator's 2d scene by index or name.
     *
     * @param index The Triangle2d index to look up.
     *
     * @returns Find a triangle object in the generator's 2d scene by index or name.
     */
    async getTriangle2d(index: number): Promise<Triangle2d>;
    /**
     * Find a triangle object in the generator's 2d scene by index or name.
     *
     * @param name The Triangle2d name to look up.
     *
     * @returns Find a triangle object in the generator's 2d scene by index or name.
     */
    async getTriangle2d(name: string): Promise<Triangle2d>;
    /**
     * Find a triangle object in the generator's 2d scene by index or name.
     *
     * @param indexOrName The Triangle2d index or name to look up.
     *
     * @returns Find a triangle object in the generator's 2d scene by index or name.
     */
    async getTriangle2d(indexOrName: number | string): Promise<Triangle2d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getTriangle2d(request);
        return this.createValueClient('Triangle2d', value) as Triangle2d;
    }

    /**
     * Find a triangle object in the generator's 3d scene by index or name.
     *
     * @param index The Triangle3d index to look up.
     *
     * @returns Find a triangle object in the generator's 3d scene by index or name.
     */
    async getTriangle3d(index: number): Promise<Triangle3d>;
    /**
     * Find a triangle object in the generator's 3d scene by index or name.
     *
     * @param name The Triangle3d name to look up.
     *
     * @returns Find a triangle object in the generator's 3d scene by index or name.
     */
    async getTriangle3d(name: string): Promise<Triangle3d>;
    /**
     * Find a triangle object in the generator's 3d scene by index or name.
     *
     * @param indexOrName The Triangle3d index or name to look up.
     *
     * @returns Find a triangle object in the generator's 3d scene by index or name.
     */
    async getTriangle3d(indexOrName: number | string): Promise<Triangle3d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const value = await this.api.getTriangle3d(request);
        return this.createValueClient('Triangle3d', value) as Triangle3d;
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
     * Import .osb storyboard text into the active storyboard and return its sprite count.
     *
     * @param text The text payload.
     *
     * @returns The sprite count after import
     */
    async importOsb(text: string): Promise<number>;
    /**
     * Import .osb storyboard text into the active storyboard and return its sprite count.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The sprite count after import
     */
    async importOsb(options: TextRequestOptions): Promise<number>;
    /**
     * Import .osb storyboard text into the active storyboard and return its sprite count.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The sprite count after import
     */
    async importOsb(optionsOrText?: TextRequestOptions | string): Promise<number> {
        const options: TextRequestOptions = isTextRequestOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextRequestOptions);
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
    async isWatched(optionsOrPath?: PathOptions | string): Promise<boolean> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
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
    async loadAudio(optionsOrPath?: PathOptions | string): Promise<number> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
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
    async loadBeatmap(optionsOrText?: TextRequestOptions | string): Promise<LoadBeatmapResult> {
        const options: TextRequestOptions = isTextRequestOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextRequestOptions);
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
    async loadBeatmapFile(optionsOrPath?: PathOptions | string): Promise<LoadBeatmapResult> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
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
    async loadMapset(optionsOrPath?: PathOptions | string): Promise<BeatmapsResult> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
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
    async log(optionsOrText?: TextRequestOptions | string): Promise<void> {
        const options: TextRequestOptions = isTextRequestOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextRequestOptions);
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
     * @param max The exclusive upper bound.
     * @param min The inclusive lower bound.
     *
     * @returns A deterministic random value
     */
    async random(max: number, min: number): Promise<number>;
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
    async random(optionsOrMax?: RandomOptions | number, min?: number): Promise<number> {
        const options: RandomOptions = isRandomOptions(optionsOrMax)
            ? optionsOrMax
            : ({ max: optionsOrMax, min: min } as RandomOptions);
        return (await this.api.random(options)).value;
    }

    /**
     * Return a deterministic random 64-bit integer in the requested range.
     *
     * @param max The exclusive upper bound.
     * @param min The inclusive lower bound.
     *
     * @returns A deterministic random integer in min..max
     */
    async randomInt(max: number, min: number): Promise<IntResult>;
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
    async randomInt(optionsOrMax?: RandomIntOptions | number, min?: number): Promise<IntResult> {
        const options: RandomIntOptions = isRandomIntOptions(optionsOrMax)
            ? optionsOrMax
            : ({ max: optionsOrMax, min: min } as RandomIntOptions);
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
    async readMapsetFile(optionsOrPath?: PathOptions | string): Promise<string> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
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
    async readProjectFile(optionsOrPath?: PathOptions | string): Promise<string> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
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
    async seed(optionsOrSeed?: RandomSeedOptions | number): Promise<SeedResult> {
        const options: RandomSeedOptions = isRandomSeedOptions(optionsOrSeed)
            ? optionsOrSeed
            : ({ seed: optionsOrSeed } as RandomSeedOptions);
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
    async selectBeatmap(optionsOrName?: BeatmapNameOptions | string): Promise<boolean> {
        const options: BeatmapNameOptions = isBeatmapNameOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as BeatmapNameOptions);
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
     * @param mapset The mapset name (defaults to the active mapset).
     *
     * @returns Whether the difficulty was selected
     */
    async selectDifficulty(difficulty: string, mapset: string | null): Promise<boolean>;
    /**
     * Switch the active .osu difficulty of a runtime timeline context by name.
     *
     * @param difficulty The difficulty name (`.osu` `version`) to activate.
     * @param mapset The mapset name (defaults to the active mapset).
     * @param timeline The target timeline index (defaults to the active timeline).
     *
     * @returns Whether the difficulty was selected
     */
    async selectDifficulty(difficulty: string, mapset: string | null, timeline: number | null): Promise<boolean>;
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
    async selectDifficulty(optionsOrDifficulty?: GeneratorSelectDifficultyOptions | string, mapset?: string | null, timeline?: number | null): Promise<boolean> {
        const options: GeneratorSelectDifficultyOptions = isGeneratorSelectDifficultyOptions(optionsOrDifficulty)
            ? optionsOrDifficulty
            : ({ difficulty: optionsOrDifficulty, mapset: mapset, timeline: timeline } as GeneratorSelectDifficultyOptions);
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
     * @param timeline The target timeline index (defaults to the active timeline).
     *
     * @returns Whether the mapset was selected
     */
    async selectMapset(name: string, timeline: number | null): Promise<boolean>;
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
    async selectMapset(optionsOrName?: GeneratorSelectMapsetOptions | string, timeline?: number | null): Promise<boolean> {
        const options: GeneratorSelectMapsetOptions = isGeneratorSelectMapsetOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, timeline: timeline } as GeneratorSelectMapsetOptions);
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
     * @param name The timeline name to select.
     *
     * @returns Whether a matching timeline was selected
     */
    async selectTimeline(index: number | null, name: string | null): Promise<boolean>;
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
    async selectTimeline(optionsOrIndex?: GeneratorTimelineSelectOptions | number | null, name?: string | null): Promise<boolean> {
        const options: GeneratorTimelineSelectOptions = isGeneratorTimelineSelectOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, name: name } as GeneratorTimelineSelectOptions);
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
    async setLog(optionsOrText?: TextRequestOptions | string): Promise<void> {
        const options: TextRequestOptions = isTextRequestOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextRequestOptions);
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
    async timingPointAt(optionsOrTime?: TimeOptions | number): Promise<ControlPointModel> {
        const options: TimeOptions = isTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as TimeOptions);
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
     * @param endTime The range end time in milliseconds.
     * @param snapDivisor The subdivision count per beat (for example `4` for quarter beats).
     * @param startTime The range start time in milliseconds.
     *
     * @returns The timing ticks in the requested range
     */
    async timingTicks(endTime: number, snapDivisor: number, startTime: number): Promise<TimingTicksResult>;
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
    async timingTicks(optionsOrEndTime?: TimingTickSpanOptions | number, snapDivisor?: number, startTime?: number): Promise<TimingTicksResult> {
        const options: TimingTickSpanOptions = isTimingTickSpanOptions(optionsOrEndTime)
            ? optionsOrEndTime
            : ({ endTime: optionsOrEndTime, snapDivisor: snapDivisor, startTime: startTime } as TimingTickSpanOptions);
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
