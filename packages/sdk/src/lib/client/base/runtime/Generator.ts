import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { GeneratorAPI } from '../../../api/GeneratorAPI';
import type { ActiveItemResult } from '../../../models/ActiveItemResult';
import type { Beatmap } from '../../../models/Beatmap';
import type { BeatmapsResult } from '../../../models/BeatmapsResult';
import type { BitmapInfo } from '../../../models/BitmapInfo';
import type { Camera3dKind } from '../../../models/Camera3dKind';
import type { ControlPoint } from '../../../models/ControlPoint';
import type { ControlPointsResult } from '../../../models/ControlPointsResult';
import type { Easing } from '../../../models/Easing';
import type { FftResult } from '../../../models/FftResult';
import type { GeneratorContextInfo } from '../../../models/GeneratorContextInfo';
import type { HitObjectsResult } from '../../../models/HitObjectsResult';
import type { IntResult } from '../../../models/IntResult';
import type { LayerHandle } from '../../../models/LayerHandle';
import type { LoadBeatmapResult } from '../../../models/LoadBeatmapResult';
import type { Mapset } from '../../../models/Mapset';
import type { Node3d } from '../../../models/Node3d';
import type { OptionalWorldResult } from '../../../models/OptionalWorldResult';
import type { OsbLayer } from '../../../models/OsbLayer';
import type { OsbOrigin } from '../../../models/OsbOrigin';
import type { Scene } from '../../../models/Scene';
import type { SceneCameraValue } from '../../../models/SceneCameraValue';
import type { SceneKind } from '../../../models/SceneKind';
import type { SceneListResult } from '../../../models/SceneListResult';
import type { SceneNodeValue } from '../../../models/SceneNodeValue';
import type { SeedResult } from '../../../models/SeedResult';
import type { Storyboard } from '../../../models/Storyboard';
import type { TimelineContext } from '../../../models/TimelineContext';
import type { TimelineContextInfo } from '../../../models/TimelineContextInfo';
import type { TimingPointsResult } from '../../../models/TimingPointsResult';
import type { TimingTicksResult } from '../../../models/TimingTicksResult';
import type { World } from '../../../models/World';
import type { WorldSpace } from '../../../models/WorldSpace';
import type { Audio } from '../../runtime/Audio';
import type { Group } from '../../runtime/Group';
import type { Layer } from '../../runtime/Layer';
import type { Sprite } from '../../runtime/Sprite';
import type { BeatmapNameOptions, FftFrequencyOptions, GeneratorAssignDifficultyOptions, GeneratorAssignMapsetOptions, GeneratorCameraCreateOptions, GeneratorContextOptions, GeneratorGroupOptions, GeneratorNodeCreateOptions, GeneratorSelectDifficultyOptions, GeneratorSelectMapsetOptions, GeneratorSpriteCreateOptions, GeneratorTimelineCreateOptions, GeneratorTimelineInfoOptions, GeneratorTimelineSelectOptions, GetFftOptions, LayerHandleOptions, Line3dCreateOptions, Mesh3dCreateOptions, PathOptions, RandomIntOptions, RandomOptions, RandomSeedOptions, SceneCreateOptions, SceneGenerateOptions, TextRequestOptions, TimeOptions, TimingTickSpanOptions, Triangle3dCreateOptions, WorldCreateOptions } from '../../options';
import type { IOContext } from '@tochii/osb-toolkit-native/types';
import { isBeatmapNameOptions, isFftFrequencyOptions, isGeneratorAssignDifficultyOptions, isGeneratorAssignMapsetOptions, isGeneratorCameraCreateOptions, isGeneratorContextOptions, isGeneratorGroupOptions, isGeneratorNodeCreateOptions, isGeneratorSelectDifficultyOptions, isGeneratorSelectMapsetOptions, isGeneratorSpriteCreateOptions, isGeneratorTimelineCreateOptions, isGeneratorTimelineInfoOptions, isGeneratorTimelineSelectOptions, isGetFftOptions, isLine3dCreateOptions, isMesh3dCreateOptions, isPathOptions, isRandomIntOptions, isRandomOptions, isRandomSeedOptions, isSceneCreateOptions, isSceneGenerateOptions, isTextRequestOptions, isTimeOptions, isTimingTickSpanOptions, isTriangle3dCreateOptions, isWorldCreateOptions } from '../../options';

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
    async assignDifficulty(beatmap: Beatmap): Promise<TimelineContextInfo>;
    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * @param beatmap The `.osu` beatmap difficulty to assign.
     * @param mapset The target mapset name (defaults to the active mapset).
     *
     * @returns The updated timeline context information
     */
    async assignDifficulty(beatmap: Beatmap, mapset: string | null): Promise<TimelineContextInfo>;
    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * @param beatmap The `.osu` beatmap difficulty to assign.
     * @param mapset The target mapset name (defaults to the active mapset).
     * @param select Whether to activate the difficulty (default `true`).
     *
     * @returns The updated timeline context information
     */
    async assignDifficulty(beatmap: Beatmap, mapset: string | null, select: boolean | null): Promise<TimelineContextInfo>;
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
    async assignDifficulty(beatmap: Beatmap, mapset: string | null, select: boolean | null, timeline: number | null): Promise<TimelineContextInfo>;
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
    async assignDifficulty(optionsOrBeatmap?: GeneratorAssignDifficultyOptions | Beatmap, mapset?: string | null, select?: boolean | null, timeline?: number | null): Promise<TimelineContextInfo> {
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
    async beatmap(): Promise<Beatmap> {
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
    async configureContext(baseName: string | null, filesystem: IOContext | 'native' | 'memory' | null): Promise<GeneratorContextInfo>;
    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param filesystem The filesystem context (`native` or `memory`; default `native`).
     * @param height The storyboard height in pixels (default `480`).
     *
     * @returns The updated generator context metadata
     */
    async configureContext(baseName: string | null, filesystem: IOContext | 'native' | 'memory' | null, height: number | null): Promise<GeneratorContextInfo>;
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
    async configureContext(baseName: string | null, filesystem: IOContext | 'native' | 'memory' | null, height: number | null, mapsetPath: string | null): Promise<GeneratorContextInfo>;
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
    async configureContext(baseName: string | null, filesystem: IOContext | 'native' | 'memory' | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null): Promise<GeneratorContextInfo>;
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
    async configureContext(baseName: string | null, filesystem: IOContext | 'native' | 'memory' | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null): Promise<GeneratorContextInfo>;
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
    async configureContext(baseName: string | null, filesystem: IOContext | 'native' | 'memory' | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null): Promise<GeneratorContextInfo>;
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
    async configureContext(baseName: string | null, filesystem: IOContext | 'native' | 'memory' | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null, randomSeed: number | null): Promise<GeneratorContextInfo>;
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
    async configureContext(baseName: string | null, filesystem: IOContext | 'native' | 'memory' | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null, randomSeed: number | null, storyboardFolder: string | null): Promise<GeneratorContextInfo>;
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
    async configureContext(baseName: string | null, filesystem: IOContext | 'native' | 'memory' | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null, randomSeed: number | null, storyboardFolder: string | null, width: number | null): Promise<GeneratorContextInfo>;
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
    async configureContext(optionsOrBaseName?: GeneratorContextOptions | string | null, filesystem?: IOContext | 'native' | 'memory' | null, height?: number | null, mapsetPath?: string | null, multithreaded?: boolean | null, name?: string | null, projectPath?: string | null, randomSeed?: number | null, storyboardFolder?: string | null, width?: number | null): Promise<GeneratorContextInfo> {
        const options: GeneratorContextOptions = isGeneratorContextOptions(optionsOrBaseName)
            ? optionsOrBaseName
            : ({ baseName: optionsOrBaseName, filesystem: filesystem, height: height, mapsetPath: mapsetPath, multithreaded: multithreaded, name: name, projectPath: projectPath, randomSeed: randomSeed, storyboardFolder: storyboardFolder, width: width } as GeneratorContextOptions);
        return this.api.configureContext(options);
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
    async controlPointAt(time: number): Promise<ControlPoint>;
    /**
     * Return the control point active in the loaded beatmap at a time.
     *
     * @param options A time query.
     *
     * @returns The active control point, or null
     */
    async controlPointAt(options: TimeOptions): Promise<ControlPoint>;
    /**
     * Return the control point active in the loaded beatmap at a time.
     *
     * @param options A time query.
     *
     * @returns The active control point, or null
     */
    async controlPointAt(optionsOrTime?: TimeOptions | number): Promise<ControlPoint> {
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
     * Create an audio client bound to this generator's runtime.
     *
     * @returns The audio client is ready
     */
    async createAudio(): Promise<Audio> {
        await this.api.createAudio();
        return this.createAudioClient();
    }

    /**
     * Create a 2D or 3D camera reference value for use in a scene.
     *
     * @param dimension The scene dimension.
     *
     * @returns A new 2D or 3D camera value
     */
    async createCamera(dimension: SceneKind): Promise<SceneCameraValue>;
    /**
     * Create a 2D or 3D camera reference value for use in a scene.
     *
     * @param dimension The scene dimension.
     * @param index An optional camera selection index.
     *
     * @returns A new 2D or 3D camera value
     */
    async createCamera(dimension: SceneKind, index: number | null): Promise<SceneCameraValue>;
    /**
     * Create a 2D or 3D camera reference value for use in a scene.
     *
     * @param dimension The scene dimension.
     * @param index An optional camera selection index.
     * @param kind The 3D projection kind (ignored for 2D cameras).
     *
     * @returns A new 2D or 3D camera value
     */
    async createCamera(dimension: SceneKind, index: number | null, kind: Camera3dKind | null): Promise<SceneCameraValue>;
    /**
     * Create a 2D or 3D camera reference value for use in a scene.
     *
     * @param dimension The scene dimension.
     * @param index An optional camera selection index.
     * @param kind The 3D projection kind (ignored for 2D cameras).
     * @param name An optional camera name for generator lookups.
     *
     * @returns A new 2D or 3D camera value
     */
    async createCamera(dimension: SceneKind, index: number | null, kind: Camera3dKind | null, name: string | null): Promise<SceneCameraValue>;
    /**
     * Create a 2D or 3D camera reference value for use in a scene.
     *
     * @param options Create a 2D or 3D camera reference value for use in a scene.
     *
     * @returns A new 2D or 3D camera value
     */
    async createCamera(options: GeneratorCameraCreateOptions): Promise<SceneCameraValue>;
    /**
     * Create a 2D or 3D camera reference value for use in a scene.
     *
     * @param options Create a 2D or 3D camera reference value for use in a scene.
     *
     * @returns A new 2D or 3D camera value
     */
    async createCamera(optionsOrDimension?: GeneratorCameraCreateOptions | SceneKind, index?: number | null, kind?: Camera3dKind | null, name?: string | null): Promise<SceneCameraValue> {
        const options: GeneratorCameraCreateOptions = isGeneratorCameraCreateOptions(optionsOrDimension)
            ? optionsOrDimension
            : ({ dimension: optionsOrDimension, index: index, kind: kind, name: name } as GeneratorCameraCreateOptions);
        return this.api.createCamera(options);
    }

    /**
     * Create an anonymous nested child group beneath the specified parent layer or group.
     *
     * @param parent The parent layer or group handle.
     *
     * @returns The created group handle
     */
    async createGroup(parent: LayerHandle): Promise<Group>;
    /**
     * Create an anonymous nested child group beneath the specified parent layer or group.
     *
     * @param options Create an anonymous nested child group beneath the specified parent layer or group.
     *
     * @returns The created group handle
     */
    async createGroup(options: GeneratorGroupOptions): Promise<Group>;
    /**
     * Create an anonymous nested child group beneath the specified parent layer or group.
     *
     * @param options Create an anonymous nested child group beneath the specified parent layer or group.
     *
     * @returns The created group handle
     */
    async createGroup(optionsOrParent?: GeneratorGroupOptions | LayerHandle): Promise<Group> {
        const options: GeneratorGroupOptions = isGeneratorGroupOptions(optionsOrParent)
            ? optionsOrParent
            : ({ parent: optionsOrParent } as GeneratorGroupOptions);
        const handle = await this.api.createGroup(options);
        return this.createGroupClient(handle.layer ?? 0);
    }

    /**
     * Create a 3D line node referencing a line texture and optional thickness metadata.
     *
     * @param texturePath The line texture path.
     *
     * @returns A new 3D line node
     */
    async createLine(texturePath: string): Promise<Node3d>;
    /**
     * Create a 3D line node referencing a line texture and optional thickness metadata.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 3D line node
     */
    async createLine(texturePath: string, bitmapSize: number[] | null): Promise<Node3d>;
    /**
     * Create a 3D line node referencing a line texture and optional thickness metadata.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional line node name for generator lookups.
     *
     * @returns A new 3D line node
     */
    async createLine(texturePath: string, bitmapSize: number[] | null, name: string | null): Promise<Node3d>;
    /**
     * Create a 3D line node referencing a line texture and optional thickness metadata.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional line node name for generator lookups.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @returns A new 3D line node
     */
    async createLine(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Promise<Node3d>;
    /**
     * Create a 3D line node referencing a line texture and optional thickness metadata.
     *
     * @param options Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns A new 3D line node
     */
    async createLine(options: Line3dCreateOptions): Promise<Node3d>;
    /**
     * Create a 3D line node referencing a line texture and optional thickness metadata.
     *
     * @param options Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns A new 3D line node
     */
    async createLine(optionsOrTexturePath?: Line3dCreateOptions | string, bitmapSize?: number[] | null, name?: string | null, origin?: number | null): Promise<Node3d> {
        const options: Line3dCreateOptions = isLine3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, name: name, origin: origin } as Line3dCreateOptions);
        return this.api.createLine(options);
    }

    /**
     * Create a 3D mesh node referencing a mesh texture and optional bitmap size.
     *
     * @returns A new 3D mesh node
     */
    async createMesh(): Promise<Node3d>;
    /**
     * Create a 3D mesh node referencing a mesh texture and optional bitmap size.
     *
     * @param name A label for debugging.
     *
     * @returns A new 3D mesh node
     */
    async createMesh(name: string | null): Promise<Node3d>;
    /**
     * Create a 3D mesh node referencing a mesh texture and optional bitmap size.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @returns A new 3D mesh node
     */
    async createMesh(options: Mesh3dCreateOptions): Promise<Node3d>;
    /**
     * Create a 3D mesh node referencing a mesh texture and optional bitmap size.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @returns A new 3D mesh node
     */
    async createMesh(optionsOrName?: Mesh3dCreateOptions | string | null): Promise<Node3d> {
        const options: Mesh3dCreateOptions = isMesh3dCreateOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as Mesh3dCreateOptions);
        return this.api.createMesh(options);
    }

    /**
     * Create a 2D or 3D scene node value of the requested dimension.
     *
     * @param dimension The scene dimension.
     *
     * @returns A new 2D or 3D node value
     */
    async createNode(dimension: SceneKind): Promise<SceneNodeValue>;
    /**
     * Create a 2D or 3D scene node value of the requested dimension.
     *
     * @param dimension The scene dimension.
     * @param layer The osu! layer.
     *
     * @returns A new 2D or 3D node value
     */
    async createNode(dimension: SceneKind, layer: OsbLayer | null): Promise<SceneNodeValue>;
    /**
     * Create a 2D or 3D scene node value of the requested dimension.
     *
     * @param dimension The scene dimension.
     * @param layer The osu! layer.
     * @param name A label for debugging.
     *
     * @returns A new 2D or 3D node value
     */
    async createNode(dimension: SceneKind, layer: OsbLayer | null, name: string | null): Promise<SceneNodeValue>;
    /**
     * Create a 2D or 3D scene node value of the requested dimension.
     *
     * @param options Create a 2D or 3D scene node value of the requested dimension.
     *
     * @returns A new 2D or 3D node value
     */
    async createNode(options: GeneratorNodeCreateOptions): Promise<SceneNodeValue>;
    /**
     * Create a 2D or 3D scene node value of the requested dimension.
     *
     * @param options Create a 2D or 3D scene node value of the requested dimension.
     *
     * @returns A new 2D or 3D node value
     */
    async createNode(optionsOrDimension?: GeneratorNodeCreateOptions | SceneKind, layer?: OsbLayer | null, name?: string | null): Promise<SceneNodeValue> {
        const options: GeneratorNodeCreateOptions = isGeneratorNodeCreateOptions(optionsOrDimension)
            ? optionsOrDimension
            : ({ dimension: optionsOrDimension, layer: layer, name: name } as GeneratorNodeCreateOptions);
        return this.api.createNode(options);
    }

    /**
     * Create an empty 2D or 3D scene value for building a baked storyboard.
     *
     * @param kind The dimension of the empty scene.
     *
     * @returns An empty scene value
     */
    async createScene(kind: SceneKind): Promise<Scene>;
    /**
     * Create an empty 2D or 3D scene value for building a baked storyboard.
     *
     * @param kind The dimension of the empty scene.
     * @param index An optional scene selection index.
     *
     * @returns An empty scene value
     */
    async createScene(kind: SceneKind, index: number | null): Promise<Scene>;
    /**
     * Create an empty 2D or 3D scene value for building a baked storyboard.
     *
     * @param kind The dimension of the empty scene.
     * @param index An optional scene selection index.
     * @param name An optional scene name for generator lookups.
     *
     * @returns An empty scene value
     */
    async createScene(kind: SceneKind, index: number | null, name: string | null): Promise<Scene>;
    /**
     * Create an empty 2D or 3D scene value for building a baked storyboard.
     *
     * @param options A `Generator.createScene` request: the scene dimension and optional metadata.
     *
     * @returns An empty scene value
     */
    async createScene(options: SceneCreateOptions): Promise<Scene>;
    /**
     * Create an empty 2D or 3D scene value for building a baked storyboard.
     *
     * @param options A `Generator.createScene` request: the scene dimension and optional metadata.
     *
     * @returns An empty scene value
     */
    async createScene(optionsOrKind?: SceneCreateOptions | SceneKind, index?: number | null, name?: string | null): Promise<Scene> {
        const options: SceneCreateOptions = isSceneCreateOptions(optionsOrKind)
            ? optionsOrKind
            : ({ kind: optionsOrKind, index: index, name: name } as SceneCreateOptions);
        return this.api.createScene(options);
    }

    /**
     * Create a 2D or 3D sprite node value of the requested dimension.
     *
     * @param dimension The scene dimension.
     * @param texturePath The sprite texture path.
     *
     * @returns A new 2D or 3D sprite node value
     */
    async createSprite(dimension: SceneKind, texturePath: string): Promise<SceneNodeValue>;
    /**
     * Create a 2D or 3D sprite node value of the requested dimension.
     *
     * @param dimension The scene dimension.
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @returns A new 2D or 3D sprite node value
     */
    async createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null): Promise<SceneNodeValue>;
    /**
     * Create a 2D or 3D sprite node value of the requested dimension.
     *
     * @param dimension The scene dimension.
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param name An optional sprite node name for generator lookups.
     *
     * @returns A new 2D or 3D sprite node value
     */
    async createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null, name: string | null): Promise<SceneNodeValue>;
    /**
     * Create a 2D or 3D sprite node value of the requested dimension.
     *
     * @param dimension The scene dimension.
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 2D anchor origin (used for `scene2d`).
     *
     * @returns A new 2D or 3D sprite node value
     */
    async createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null, name: string | null, origin: OsbOrigin | null): Promise<SceneNodeValue>;
    /**
     * Create a 2D or 3D sprite node value of the requested dimension.
     *
     * @param dimension The scene dimension.
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 2D anchor origin (used for `scene2d`).
     * @param origin3d The 3D anchor origin id (used for `scene3d`).
     *
     * @returns A new 2D or 3D sprite node value
     */
    async createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null, name: string | null, origin: OsbOrigin | null, origin3d: number | null): Promise<SceneNodeValue>;
    /**
     * Create a 2D or 3D sprite node value of the requested dimension.
     *
     * @param options Create a 2D or 3D sprite node value of the requested dimension.
     *
     * @returns A new 2D or 3D sprite node value
     */
    async createSprite(options: GeneratorSpriteCreateOptions): Promise<SceneNodeValue>;
    /**
     * Create a 2D or 3D sprite node value of the requested dimension.
     *
     * @param options Create a 2D or 3D sprite node value of the requested dimension.
     *
     * @returns A new 2D or 3D sprite node value
     */
    async createSprite(optionsOrDimension?: GeneratorSpriteCreateOptions | SceneKind, texturePath?: string, additive?: boolean | null, name?: string | null, origin?: OsbOrigin | null, origin3d?: number | null): Promise<SceneNodeValue> {
        const options: GeneratorSpriteCreateOptions = isGeneratorSpriteCreateOptions(optionsOrDimension)
            ? optionsOrDimension
            : ({ dimension: optionsOrDimension, texturePath: texturePath, additive: additive, name: name, origin: origin, origin3d: origin3d } as GeneratorSpriteCreateOptions);
        return this.api.createSprite(options);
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
     * Create a 3D triangle node referencing a triangle texture.
     *
     * @param texturePath The triangle texture path.
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(texturePath: string): Promise<Node3d>;
    /**
     * Create a 3D triangle node referencing a triangle texture.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(texturePath: string, bitmapSize: number[] | null): Promise<Node3d>;
    /**
     * Create a 3D triangle node referencing a triangle texture.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional triangle node name for generator lookups.
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(texturePath: string, bitmapSize: number[] | null, name: string | null): Promise<Node3d>;
    /**
     * Create a 3D triangle node referencing a triangle texture.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional triangle node name for generator lookups.
     * @param origin The triangle anchor origin id (`0..8`).
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Promise<Node3d>;
    /**
     * Create a 3D triangle node referencing a triangle texture.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(options: Triangle3dCreateOptions): Promise<Node3d>;
    /**
     * Create a 3D triangle node referencing a triangle texture.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(optionsOrTexturePath?: Triangle3dCreateOptions | string, bitmapSize?: number[] | null, name?: string | null, origin?: number | null): Promise<Node3d> {
        const options: Triangle3dCreateOptions = isTriangle3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, name: name, origin: origin } as Triangle3dCreateOptions);
        return this.api.createTriangle(options);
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
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     *
     * @returns The created world value
     */
    async createWorld(kind: SceneKind | null): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     *
     * @returns The created world value
     */
    async createWorld(kind: SceneKind | null, name: string | null): Promise<World>;
    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param space The world space configuration.
     *
     * @returns The created world value
     */
    async createWorld(kind: SceneKind | null, name: string | null, space: WorldSpace | null): Promise<World>;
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
    async createWorld(optionsOrKind?: WorldCreateOptions | SceneKind | null, name?: string | null, space?: WorldSpace | null): Promise<World> {
        const options: WorldCreateOptions = isWorldCreateOptions(optionsOrKind)
            ? optionsOrKind
            : ({ kind: optionsOrKind, name: name, space: space } as WorldCreateOptions);
        return this.api.createWorld(options);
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
        return this.api.getBeatmap(options);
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
     * Find a generator or scene camera by index or name.
     *
     * @param index The object index to look up.
     *
     * @returns The matching camera value
     */
    async getCamera(index: number): Promise<SceneCameraValue>;
    /**
     * Find a generator or scene camera by index or name.
     *
     * @param name The object name to look up.
     *
     * @returns The matching camera value
     */
    async getCamera(name: string): Promise<SceneCameraValue>;
    /**
     * Find a generator or scene camera by index or name.
     *
     * @param indexOrName The object index or name to look up.
     *
     * @returns The matching camera value
     */
    async getCamera(indexOrName: number | string): Promise<SceneCameraValue> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        return this.api.getCamera(request);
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
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null): Promise<FftResult>;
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
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null): Promise<FftResult>;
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
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null): Promise<FftResult>;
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
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null): Promise<FftResult>;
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
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null): Promise<FftResult>;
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
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null, splitChannels: boolean | null): Promise<FftResult>;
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
    async getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null, splitChannels: boolean | null, stretch: number | null): Promise<FftResult>;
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
    async getFft(optionsOrTime?: GetFftOptions | number, magnitudes?: number, cutoff?: number | null, easing?: Easing | null, floatingPointValues?: number | null, frequencyCutoff?: number | null, lengthMultiplier?: number | null, path?: string | null, splitChannels?: boolean | null, stretch?: number | null): Promise<FftResult> {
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
    async getLayer(optionsOrName?: LayerHandleOptions | string | number, osbLayer?: OsbLayer | null): Promise<Layer> {
        const options: LayerHandleOptions =
            typeof optionsOrName === 'string'
                ? { name: optionsOrName, ...(osbLayer != null ? { osbLayer } : {}) }
                : typeof optionsOrName === 'number'
                  ? { index: optionsOrName, ...(osbLayer != null ? { osbLayer } : {}) }
                  : (optionsOrName ?? {});
        const handle = await this.api.getLayer(options);
        return this.createLayerClient(handle.layer);
    }

    /**
     * Find a created or scene-contained line node by index or name.
     *
     * @param index The object index to look up.
     *
     * @returns The matching line node
     */
    async getLine(index: number): Promise<Node3d>;
    /**
     * Find a created or scene-contained line node by index or name.
     *
     * @param name The object name to look up.
     *
     * @returns The matching line node
     */
    async getLine(name: string): Promise<Node3d>;
    /**
     * Find a created or scene-contained line node by index or name.
     *
     * @param indexOrName The object index or name to look up.
     *
     * @returns The matching line node
     */
    async getLine(indexOrName: number | string): Promise<Node3d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        return this.api.getLine(request);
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
     * Find a created or scene-contained mesh node by index or name.
     *
     * @param index The object index to look up.
     *
     * @returns The matching mesh node
     */
    async getMesh(index: number): Promise<Node3d>;
    /**
     * Find a created or scene-contained mesh node by index or name.
     *
     * @param name The object name to look up.
     *
     * @returns The matching mesh node
     */
    async getMesh(name: string): Promise<Node3d>;
    /**
     * Find a created or scene-contained mesh node by index or name.
     *
     * @param indexOrName The object index or name to look up.
     *
     * @returns The matching mesh node
     */
    async getMesh(indexOrName: number | string): Promise<Node3d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        return this.api.getMesh(request);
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
     * @param index The object index to look up.
     *
     * @returns The matching scene value
     */
    async getScene(index: number): Promise<Scene>;
    /**
     * Find a generator scene by index or name.
     *
     * @param name The object name to look up.
     *
     * @returns The matching scene value
     */
    async getScene(name: string): Promise<Scene>;
    /**
     * Find a generator scene by index or name.
     *
     * @param indexOrName The object index or name to look up.
     *
     * @returns The matching scene value
     */
    async getScene(indexOrName: number | string): Promise<Scene> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        return this.api.getScene(request);
    }

    /**
     * Find a storyboard sprite by global index or name across all layers.
     *
     * @param index The object index to look up.
     *
     * @returns The matching sprite handle
     */
    async getSprite(index: number): Promise<Sprite>;
    /**
     * Find a storyboard sprite by global index or name across all layers.
     *
     * @param name The object name to look up.
     *
     * @returns The matching sprite handle
     */
    async getSprite(name: string): Promise<Sprite>;
    /**
     * Find a storyboard sprite by global index or name across all layers.
     *
     * @param indexOrName The object index or name to look up.
     *
     * @returns The matching sprite handle
     */
    async getSprite(indexOrName: number | string): Promise<Sprite> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        const handle = await this.api.getSprite(request);
        return this.createSpriteClient(handle.layer, handle.sprite);
    }

    /**
     * Find a created or scene-contained triangle node by index or name.
     *
     * @param index The object index to look up.
     *
     * @returns The matching triangle node
     */
    async getTriangle(index: number): Promise<Node3d>;
    /**
     * Find a created or scene-contained triangle node by index or name.
     *
     * @param name The object name to look up.
     *
     * @returns The matching triangle node
     */
    async getTriangle(name: string): Promise<Node3d>;
    /**
     * Find a created or scene-contained triangle node by index or name.
     *
     * @param indexOrName The object index or name to look up.
     *
     * @returns The matching triangle node
     */
    async getTriangle(indexOrName: number | string): Promise<Node3d> {
        const request = typeof indexOrName === 'number' ? { index: indexOrName } : { name: indexOrName };
        return this.api.getTriangle(request);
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
    async timingPointAt(time: number): Promise<ControlPoint>;
    /**
     * Return the red timing point active in the loaded beatmap at a time.
     *
     * @param options A time query.
     *
     * @returns The active red timing point
     */
    async timingPointAt(options: TimeOptions): Promise<ControlPoint>;
    /**
     * Return the red timing point active in the loaded beatmap at a time.
     *
     * @param options A time query.
     *
     * @returns The active red timing point
     */
    async timingPointAt(optionsOrTime?: TimeOptions | number): Promise<ControlPoint> {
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
