import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
import { WorldAPI } from '../../../../api/scene/WorldAPI';
import { StoryboardObjectGenerator as StoryboardObjectGeneratorBase } from '../storyboard/StoryboardObjectGenerator';
import type { ActiveItemResult } from '../../../../models/api/timeline/ActiveItemResult';
import type { BakeOptions } from '../../../../models/scene/BakeOptions';
import type { LodSampleResult } from '../../../../models/api/media/LodSampleResult';
import type { Scene } from '../../../../models/scene/Scene';
import type { SceneCameraValue } from '../../../../models/scene/SceneCameraValue';
import type { Storyboard } from '../../../../models/storyboard/Storyboard';
import type { TimeRangeResult } from '../../../../models/api/timeline/TimeRangeResult';
import type { TimelineContext } from '../../../../models/timeline/TimelineContext';
import type { World as WorldModel } from '../../../../models/scene/World';
import type { WorldDofResult } from '../../../../models/api/scene/WorldDofResult';
import type { WorldSpaceResult } from '../../../../models/api/scene/WorldSpaceResult';
import { ActiveItemResultFromJSON } from '../../../../models/api/timeline/ActiveItemResult';
import { LodSampleResultFromJSON } from '../../../../models/api/media/LodSampleResult';
import { StoryboardFromJSON } from '../../../../models/storyboard/Storyboard';
import { TimeRangeResultFromJSON } from '../../../../models/api/timeline/TimeRangeResult';
import { WorldFromJSON } from '../../../../models/scene/World';
import { WorldAddCameraRequestToJSON } from '../../../../models/api/scene/WorldAddCameraRequest';
import { WorldAddSceneRequestToJSON } from '../../../../models/api/scene/WorldAddSceneRequest';
import { WorldAddTimelineRequestToJSON } from '../../../../models/api/scene/WorldAddTimelineRequest';
import { WorldDistanceRequestToJSON } from '../../../../models/api/scene/WorldDistanceRequest';
import { WorldDofResultFromJSON } from '../../../../models/api/scene/WorldDofResult';
import { WorldGenerateRequestToJSON } from '../../../../models/api/scene/WorldGenerateRequest';
import { WorldRequestToJSON } from '../../../../models/api/scene/WorldRequest';
import { WorldSpaceResultFromJSON } from '../../../../models/api/scene/WorldSpaceResult';
import { WorldTimeRequestToJSON } from '../../../../models/api/scene/WorldTimeRequest';
import type { World as WorldRuntime } from '../../../runtime/scene/World';
import type { WorldAddCameraOptions, WorldAddSceneOptions, WorldAddTimelineOptions, WorldDistanceOptions, WorldGenerateOptions, WorldTimeOptions } from '../../../options';
import { isWorldAddCameraOptions, isWorldAddSceneOptions, isWorldAddTimelineOptions, isWorldDistanceOptions, isWorldGenerateOptions, isWorldTimeOptions } from '../../../options';

/**
 * The abstract osbClient `World` base client.
 */
export abstract class World extends StoryboardObjectGeneratorBase implements Disposable {
    /** Creates a new `World` base client. */
    constructor(
        configuration: Configuration,
        value: WorldModel
    ) {
        super(configuration, value as never);
    }

    declare readonly value: WorldModel;

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /** Creates a public runtime value client from an operation result. */
    protected createValueClient(tag: string, _value: unknown): unknown {
        throw new Error(`Unsupported runtime value client: ${tag}`);
    }

    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @returns The active world camera selection
     */
    async activeCamera(): Promise<ActiveItemResult>;
    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @returns The active world camera selection
     */
    async activeCamera(time: number | null): Promise<ActiveItemResult>;
    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world camera selection
     */
    async activeCamera(options: WorldTimeOptions): Promise<ActiveItemResult>;
    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world camera selection
     */
    async activeCamera(...args: unknown[]): Promise<ActiveItemResult> {
        const options: WorldTimeOptions =
            args.length === 1 && isWorldTimeOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as WorldTimeOptions)
            : args.length === 1
            ? ({ time: args[0] } as WorldTimeOptions)
            : (() => {
                  throw new TypeError(`activeCamera: unsupported arguments`);
              })();
        return new WorldAPI(this.configuration).activeCamera({ ...options, world: this.value } as Parameters<WorldAPI['activeCamera']>[0]);
    }

    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * Synchronous variant of `activeCamera`.
     *
     * @returns The active world camera selection
     */
    activeCameraSync(): ActiveItemResult;
    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * Synchronous variant of `activeCamera`.
     *
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @returns The active world camera selection
     */
    activeCameraSync(time: number | null): ActiveItemResult;
    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * Synchronous variant of `activeCamera`.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world camera selection
     */
    activeCameraSync(options: WorldTimeOptions): ActiveItemResult;
    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * Synchronous variant of `activeCamera`.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world camera selection
     */
    activeCameraSync(...args: unknown[]): ActiveItemResult {
        const options: WorldTimeOptions =
            args.length === 1 && isWorldTimeOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as WorldTimeOptions)
            : args.length === 1
            ? ({ time: args[0] } as WorldTimeOptions)
            : (() => {
                  throw new TypeError(`activeCamera: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'World.activeCamera', WorldTimeRequestToJSON({ ...options, world: this.value } as Parameters<WorldAPI['activeCamera']>[0]), ActiveItemResultFromJSON);
    }

    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @returns The active world scene selection
     */
    async activeScene(): Promise<ActiveItemResult>;
    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @returns The active world scene selection
     */
    async activeScene(time: number | null): Promise<ActiveItemResult>;
    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world scene selection
     */
    async activeScene(options: WorldTimeOptions): Promise<ActiveItemResult>;
    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world scene selection
     */
    async activeScene(...args: unknown[]): Promise<ActiveItemResult> {
        const options: WorldTimeOptions =
            args.length === 1 && isWorldTimeOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as WorldTimeOptions)
            : args.length === 1
            ? ({ time: args[0] } as WorldTimeOptions)
            : (() => {
                  throw new TypeError(`activeScene: unsupported arguments`);
              })();
        return new WorldAPI(this.configuration).activeScene({ ...options, world: this.value } as Parameters<WorldAPI['activeScene']>[0]);
    }

    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * Synchronous variant of `activeScene`.
     *
     * @returns The active world scene selection
     */
    activeSceneSync(): ActiveItemResult;
    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * Synchronous variant of `activeScene`.
     *
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @returns The active world scene selection
     */
    activeSceneSync(time: number | null): ActiveItemResult;
    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * Synchronous variant of `activeScene`.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world scene selection
     */
    activeSceneSync(options: WorldTimeOptions): ActiveItemResult;
    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * Synchronous variant of `activeScene`.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world scene selection
     */
    activeSceneSync(...args: unknown[]): ActiveItemResult {
        const options: WorldTimeOptions =
            args.length === 1 && isWorldTimeOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as WorldTimeOptions)
            : args.length === 1
            ? ({ time: args[0] } as WorldTimeOptions)
            : (() => {
                  throw new TypeError(`activeScene: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'World.activeScene', WorldTimeRequestToJSON({ ...options, world: this.value } as Parameters<WorldAPI['activeScene']>[0]), ActiveItemResultFromJSON);
    }

    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @returns The active world timeline selection
     */
    async activeTimeline(): Promise<ActiveItemResult>;
    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @returns The active world timeline selection
     */
    async activeTimeline(time: number | null): Promise<ActiveItemResult>;
    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world timeline selection
     */
    async activeTimeline(options: WorldTimeOptions): Promise<ActiveItemResult>;
    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world timeline selection
     */
    async activeTimeline(...args: unknown[]): Promise<ActiveItemResult> {
        const options: WorldTimeOptions =
            args.length === 1 && isWorldTimeOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as WorldTimeOptions)
            : args.length === 1
            ? ({ time: args[0] } as WorldTimeOptions)
            : (() => {
                  throw new TypeError(`activeTimeline: unsupported arguments`);
              })();
        return new WorldAPI(this.configuration).activeTimeline({ ...options, world: this.value } as Parameters<WorldAPI['activeTimeline']>[0]);
    }

    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * Synchronous variant of `activeTimeline`.
     *
     * @returns The active world timeline selection
     */
    activeTimelineSync(): ActiveItemResult;
    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * Synchronous variant of `activeTimeline`.
     *
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @returns The active world timeline selection
     */
    activeTimelineSync(time: number | null): ActiveItemResult;
    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * Synchronous variant of `activeTimeline`.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world timeline selection
     */
    activeTimelineSync(options: WorldTimeOptions): ActiveItemResult;
    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * Synchronous variant of `activeTimeline`.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world timeline selection
     */
    activeTimelineSync(...args: unknown[]): ActiveItemResult {
        const options: WorldTimeOptions =
            args.length === 1 && isWorldTimeOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as WorldTimeOptions)
            : args.length === 1
            ? ({ time: args[0] } as WorldTimeOptions)
            : (() => {
                  throw new TypeError(`activeTimeline: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'World.activeTimeline', WorldTimeRequestToJSON({ ...options, world: this.value } as Parameters<WorldAPI['activeTimeline']>[0]), ActiveItemResultFromJSON);
    }

    /**
     * Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
     *
     * @param camera The camera to add.
     *
     * @returns The world with the camera added
     */
    async addCamera(camera: SceneCameraValue): Promise<WorldRuntime>;
    /**
     * Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
     *
     * @param options Wire request for `World.addCamera` with its payload fields.
     *
     * @returns The world with the camera added
     */
    async addCamera(options: WorldAddCameraOptions): Promise<WorldRuntime>;
    /**
     * Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
     *
     * @param options Wire request for `World.addCamera` with its payload fields.
     *
     * @returns The world with the camera added
     */
    async addCamera(...args: unknown[]): Promise<WorldRuntime> {
        const options: WorldAddCameraOptions =
            args.length === 1 && isWorldAddCameraOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ camera: args[0] } as WorldAddCameraOptions)
            : (() => {
                  throw new TypeError(`addCamera: unsupported arguments`);
              })();
        const value = await new WorldAPI(this.configuration).addCamera({ ...options, world: this.value } as Parameters<WorldAPI['addCamera']>[0]);
        return this.createValueClient('World', value) as WorldRuntime;
    }

    /**
     * Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
     *
     * Synchronous variant of `addCamera`.
     *
     * @param camera The camera to add.
     *
     * @returns The world with the camera added
     */
    addCameraSync(camera: SceneCameraValue): WorldRuntime;
    /**
     * Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
     *
     * Synchronous variant of `addCamera`.
     *
     * @param options Wire request for `World.addCamera` with its payload fields.
     *
     * @returns The world with the camera added
     */
    addCameraSync(options: WorldAddCameraOptions): WorldRuntime;
    /**
     * Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
     *
     * Synchronous variant of `addCamera`.
     *
     * @param options Wire request for `World.addCamera` with its payload fields.
     *
     * @returns The world with the camera added
     */
    addCameraSync(...args: unknown[]): WorldRuntime {
        const options: WorldAddCameraOptions =
            args.length === 1 && isWorldAddCameraOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ camera: args[0] } as WorldAddCameraOptions)
            : (() => {
                  throw new TypeError(`addCamera: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'World.addCamera', WorldAddCameraRequestToJSON({ ...options, world: this.value } as Parameters<WorldAPI['addCamera']>[0]), WorldFromJSON);
        return this.createValueClient('World', value) as WorldRuntime;
    }

    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * @param scene The scene to add.
     *
     * @returns The world with the scene added
     */
    async addScene(scene: Scene): Promise<WorldRuntime>;
    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * @param options Wire request for `World.addScene` with its payload fields.
     *
     * @returns The world with the scene added
     */
    async addScene(options: WorldAddSceneOptions): Promise<WorldRuntime>;
    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * @param options Wire request for `World.addScene` with its payload fields.
     *
     * @returns The world with the scene added
     */
    async addScene(...args: unknown[]): Promise<WorldRuntime> {
        const options: WorldAddSceneOptions =
            args.length === 1 && isWorldAddSceneOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ scene: args[0] } as WorldAddSceneOptions)
            : (() => {
                  throw new TypeError(`addScene: unsupported arguments`);
              })();
        const value = await new WorldAPI(this.configuration).addScene({ ...options, world: this.value } as Parameters<WorldAPI['addScene']>[0]);
        return this.createValueClient('World', value) as WorldRuntime;
    }

    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * Synchronous variant of `addScene`.
     *
     * @param scene The scene to add.
     *
     * @returns The world with the scene added
     */
    addSceneSync(scene: Scene): WorldRuntime;
    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * Synchronous variant of `addScene`.
     *
     * @param options Wire request for `World.addScene` with its payload fields.
     *
     * @returns The world with the scene added
     */
    addSceneSync(options: WorldAddSceneOptions): WorldRuntime;
    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * Synchronous variant of `addScene`.
     *
     * @param options Wire request for `World.addScene` with its payload fields.
     *
     * @returns The world with the scene added
     */
    addSceneSync(...args: unknown[]): WorldRuntime {
        const options: WorldAddSceneOptions =
            args.length === 1 && isWorldAddSceneOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ scene: args[0] } as WorldAddSceneOptions)
            : (() => {
                  throw new TypeError(`addScene: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'World.addScene', WorldAddSceneRequestToJSON({ ...options, world: this.value } as Parameters<WorldAPI['addScene']>[0]), WorldFromJSON);
        return this.createValueClient('World', value) as WorldRuntime;
    }

    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * @param timeline The timeline to add.
     *
     * @returns The world with the timeline added
     */
    async addTimeline(timeline: TimelineContext): Promise<WorldRuntime>;
    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * @param options Wire request for `World.addTimeline` with its payload fields.
     *
     * @returns The world with the timeline added
     */
    async addTimeline(options: WorldAddTimelineOptions): Promise<WorldRuntime>;
    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * @param options Wire request for `World.addTimeline` with its payload fields.
     *
     * @returns The world with the timeline added
     */
    async addTimeline(...args: unknown[]): Promise<WorldRuntime> {
        const options: WorldAddTimelineOptions =
            args.length === 1 && isWorldAddTimelineOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as WorldAddTimelineOptions)
            : (() => {
                  throw new TypeError(`addTimeline: unsupported arguments`);
              })();
        const value = await new WorldAPI(this.configuration).addTimeline({ ...options, world: this.value } as Parameters<WorldAPI['addTimeline']>[0]);
        return this.createValueClient('World', value) as WorldRuntime;
    }

    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * Synchronous variant of `addTimeline`.
     *
     * @param timeline The timeline to add.
     *
     * @returns The world with the timeline added
     */
    addTimelineSync(timeline: TimelineContext): WorldRuntime;
    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * Synchronous variant of `addTimeline`.
     *
     * @param options Wire request for `World.addTimeline` with its payload fields.
     *
     * @returns The world with the timeline added
     */
    addTimelineSync(options: WorldAddTimelineOptions): WorldRuntime;
    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * Synchronous variant of `addTimeline`.
     *
     * @param options Wire request for `World.addTimeline` with its payload fields.
     *
     * @returns The world with the timeline added
     */
    addTimelineSync(...args: unknown[]): WorldRuntime {
        const options: WorldAddTimelineOptions =
            args.length === 1 && isWorldAddTimelineOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as WorldAddTimelineOptions)
            : (() => {
                  throw new TypeError(`addTimeline: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'World.addTimeline', WorldAddTimelineRequestToJSON({ ...options, world: this.value } as Parameters<WorldAPI['addTimeline']>[0]), WorldFromJSON);
        return this.createValueClient('World', value) as WorldRuntime;
    }

    /**
     * Sample world-space depth-of-field opacity and blur for a camera distance.
     *
     * @param distance The distance in world units.
     *
     * @returns The world-space DOF sample
     */
    async dofAt(distance: number): Promise<WorldDofResult>;
    /**
     * Sample world-space depth-of-field opacity and blur for a camera distance.
     *
     * @param options A world distance query (LOD/DOF).
     *
     * @returns The world-space DOF sample
     */
    async dofAt(options: WorldDistanceOptions): Promise<WorldDofResult>;
    /**
     * Sample world-space depth-of-field opacity and blur for a camera distance.
     *
     * @param options A world distance query (LOD/DOF).
     *
     * @returns The world-space DOF sample
     */
    async dofAt(...args: unknown[]): Promise<WorldDofResult> {
        const options: WorldDistanceOptions =
            args.length === 1 && isWorldDistanceOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ distance: args[0] } as WorldDistanceOptions)
            : (() => {
                  throw new TypeError(`dofAt: unsupported arguments`);
              })();
        return new WorldAPI(this.configuration).dofAt({ ...options, world: this.value } as Parameters<WorldAPI['dofAt']>[0]);
    }

    /**
     * Sample world-space depth-of-field opacity and blur for a camera distance.
     *
     * Synchronous variant of `dofAt`.
     *
     * @param distance The distance in world units.
     *
     * @returns The world-space DOF sample
     */
    dofAtSync(distance: number): WorldDofResult;
    /**
     * Sample world-space depth-of-field opacity and blur for a camera distance.
     *
     * Synchronous variant of `dofAt`.
     *
     * @param options A world distance query (LOD/DOF).
     *
     * @returns The world-space DOF sample
     */
    dofAtSync(options: WorldDistanceOptions): WorldDofResult;
    /**
     * Sample world-space depth-of-field opacity and blur for a camera distance.
     *
     * Synchronous variant of `dofAt`.
     *
     * @param options A world distance query (LOD/DOF).
     *
     * @returns The world-space DOF sample
     */
    dofAtSync(...args: unknown[]): WorldDofResult {
        const options: WorldDistanceOptions =
            args.length === 1 && isWorldDistanceOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ distance: args[0] } as WorldDistanceOptions)
            : (() => {
                  throw new TypeError(`dofAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'World.dofAt', WorldDistanceRequestToJSON({ ...options, world: this.value } as Parameters<WorldAPI['dofAt']>[0]), WorldDofResultFromJSON);
    }

    /**
     * Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
     *
     * @returns The baked storyboard model
     */
    async generate(): Promise<Storyboard>;
    /**
     * Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
     *
     * @param options The bake options.
     *
     * @returns The baked storyboard model
     */
    async generate(options: BakeOptions): Promise<Storyboard>;
    /**
     * Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
     *
     * @param options Wire request for `World.generate` with its payload fields.
     *
     * @returns The baked storyboard model
     */
    async generate(options: WorldGenerateOptions): Promise<Storyboard>;
    /**
     * Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
     *
     * @param options Wire request for `World.generate` with its payload fields.
     *
     * @returns The baked storyboard model
     */
    async generate(...args: unknown[]): Promise<Storyboard> {
        const options: WorldGenerateOptions =
            args.length === 1 && isWorldGenerateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as WorldGenerateOptions)
            : args.length === 1
            ? ({ options: args[0] } as WorldGenerateOptions)
            : (() => {
                  throw new TypeError(`generate: unsupported arguments`);
              })();
        return new WorldAPI(this.configuration).generate({ ...options, world: this.value } as Parameters<WorldAPI['generate']>[0]);
    }

    /**
     * Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
     *
     * Synchronous variant of `generate`.
     *
     * @returns The baked storyboard model
     */
    generateSync(): Storyboard;
    /**
     * Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
     *
     * Synchronous variant of `generate`.
     *
     * @param options The bake options.
     *
     * @returns The baked storyboard model
     */
    generateSync(options: BakeOptions): Storyboard;
    /**
     * Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
     *
     * Synchronous variant of `generate`.
     *
     * @param options Wire request for `World.generate` with its payload fields.
     *
     * @returns The baked storyboard model
     */
    generateSync(options: WorldGenerateOptions): Storyboard;
    /**
     * Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
     *
     * Synchronous variant of `generate`.
     *
     * @param options Wire request for `World.generate` with its payload fields.
     *
     * @returns The baked storyboard model
     */
    generateSync(...args: unknown[]): Storyboard {
        const options: WorldGenerateOptions =
            args.length === 1 && isWorldGenerateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as WorldGenerateOptions)
            : args.length === 1
            ? ({ options: args[0] } as WorldGenerateOptions)
            : (() => {
                  throw new TypeError(`generate: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'World.generate', WorldGenerateRequestToJSON({ ...options, world: this.value } as Parameters<WorldAPI['generate']>[0]), StoryboardFromJSON);
    }

    /**
     * Select the world-space LOD level for a distance in world units.
     *
     * @param distance The distance in world units.
     *
     * @returns The selected LOD level and detail scale
     */
    async lodAt(distance: number): Promise<LodSampleResult>;
    /**
     * Select the world-space LOD level for a distance in world units.
     *
     * @param options A world distance query (LOD/DOF).
     *
     * @returns The selected LOD level and detail scale
     */
    async lodAt(options: WorldDistanceOptions): Promise<LodSampleResult>;
    /**
     * Select the world-space LOD level for a distance in world units.
     *
     * @param options A world distance query (LOD/DOF).
     *
     * @returns The selected LOD level and detail scale
     */
    async lodAt(...args: unknown[]): Promise<LodSampleResult> {
        const options: WorldDistanceOptions =
            args.length === 1 && isWorldDistanceOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ distance: args[0] } as WorldDistanceOptions)
            : (() => {
                  throw new TypeError(`lodAt: unsupported arguments`);
              })();
        return new WorldAPI(this.configuration).lodAt({ ...options, world: this.value } as Parameters<WorldAPI['lodAt']>[0]);
    }

    /**
     * Select the world-space LOD level for a distance in world units.
     *
     * Synchronous variant of `lodAt`.
     *
     * @param distance The distance in world units.
     *
     * @returns The selected LOD level and detail scale
     */
    lodAtSync(distance: number): LodSampleResult;
    /**
     * Select the world-space LOD level for a distance in world units.
     *
     * Synchronous variant of `lodAt`.
     *
     * @param options A world distance query (LOD/DOF).
     *
     * @returns The selected LOD level and detail scale
     */
    lodAtSync(options: WorldDistanceOptions): LodSampleResult;
    /**
     * Select the world-space LOD level for a distance in world units.
     *
     * Synchronous variant of `lodAt`.
     *
     * @param options A world distance query (LOD/DOF).
     *
     * @returns The selected LOD level and detail scale
     */
    lodAtSync(...args: unknown[]): LodSampleResult {
        const options: WorldDistanceOptions =
            args.length === 1 && isWorldDistanceOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ distance: args[0] } as WorldDistanceOptions)
            : (() => {
                  throw new TypeError(`lodAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'World.lodAt', WorldDistanceRequestToJSON({ ...options, world: this.value } as Parameters<WorldAPI['lodAt']>[0]), LodSampleResultFromJSON);
    }

    /**
     * Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips.
     *
     * @returns The resolved world space
     */
    async space(): Promise<WorldSpaceResult> {
        return new WorldAPI(this.configuration).space({ world: this.value } as Parameters<WorldAPI['space']>[0]);
    }

    /**
     * Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips.
     *
     * Synchronous variant of `space`.
     *
     * @returns The resolved world space
     */
    spaceSync(): WorldSpaceResult {
        return syncBridgeCall(this.configuration, 'World.space', WorldRequestToJSON({ world: this.value } as Parameters<WorldAPI['space']>[0]), WorldSpaceResultFromJSON);
    }

    /**
     * Return the keyframed time span across a world's scenes, cameras, timelines and world elements.
     *
     * @returns The world's keyframed span
     */
    async timeRange(): Promise<TimeRangeResult> {
        return new WorldAPI(this.configuration).timeRange({ world: this.value } as Parameters<WorldAPI['timeRange']>[0]);
    }

    /**
     * Return the keyframed time span across a world's scenes, cameras, timelines and world elements.
     *
     * Synchronous variant of `timeRange`.
     *
     * @returns The world's keyframed span
     */
    timeRangeSync(): TimeRangeResult {
        return syncBridgeCall(this.configuration, 'World.timeRange', WorldRequestToJSON({ world: this.value } as Parameters<WorldAPI['timeRange']>[0]), TimeRangeResultFromJSON);
    }
}
