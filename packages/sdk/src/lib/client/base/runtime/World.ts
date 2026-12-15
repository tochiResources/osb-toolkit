import type { Configuration } from '../../../runtime';
import type { WorldAPI } from '../../../api/WorldAPI';
import type { ActiveItemResult } from '../../../models/ActiveItemResult';
import type { BakeOptionsInput } from '../../../models/BakeOptionsInput';
import type { LodSampleResult } from '../../../models/LodSampleResult';
import type { SceneCameraValue } from '../../../models/SceneCameraValue';
import type { SceneInput } from '../../../models/SceneInput';
import type { SceneKind } from '../../../models/SceneKind';
import type { Storyboard } from '../../../models/Storyboard';
import type { TimeRangeResult } from '../../../models/TimeRangeResult';
import type { TimelineContextInput } from '../../../models/TimelineContextInput';
import type { WorldDofResult } from '../../../models/WorldDofResult';
import type { WorldInput } from '../../../models/WorldInput';
import type { WorldSpaceInput } from '../../../models/WorldSpaceInput';
import type { WorldSpaceResult } from '../../../models/WorldSpaceResult';
import type { WorldAddCameraOptions, WorldAddSceneOptions, WorldAddTimelineOptions, WorldCreateOptions, WorldDistanceOptions, WorldGenerateOptions, WorldOptions, WorldTimeOptions } from '../../options';
import { isWorldAddCameraOptions, isWorldAddSceneOptions, isWorldAddTimelineOptions, isWorldCreateOptions, isWorldDistanceOptions, isWorldGenerateOptions, isWorldOptions, isWorldTimeOptions } from '../../options';

/**
 * The stateless osbClient `World` base client.
 */
export class World {
    /** The stateless native bridge configuration resolved by the `World` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `World` must be bound to a stateless native bridge.');
    }

    /** The generated `World` API client bound to the stateless native bridge. */
    protected static get api(): WorldAPI {
        throw new Error('osbClient `World` must be bound to a stateless native bridge.');
    }

    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @param world The world to inspect.
     *
     * @returns The active world camera selection
     */
    static async activeCamera(world: WorldInput): Promise<ActiveItemResult>;
    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @param world The world to inspect.
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @returns The active world camera selection
     */
    static async activeCamera(world: WorldInput, time: number | null): Promise<ActiveItemResult>;
    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world camera selection
     */
    static async activeCamera(options: WorldTimeOptions): Promise<ActiveItemResult>;
    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world camera selection
     */
    static async activeCamera(optionsOrWorld?: WorldTimeOptions | WorldInput, time?: number | null): Promise<ActiveItemResult> {
        const options: WorldTimeOptions = isWorldTimeOptions(optionsOrWorld)
            ? optionsOrWorld
            : ({ world: optionsOrWorld, time: time } as WorldTimeOptions);
        return this.api.activeCamera(options);
    }

    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @param world The world to inspect.
     *
     * @returns The active world scene selection
     */
    static async activeScene(world: WorldInput): Promise<ActiveItemResult>;
    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @param world The world to inspect.
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @returns The active world scene selection
     */
    static async activeScene(world: WorldInput, time: number | null): Promise<ActiveItemResult>;
    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world scene selection
     */
    static async activeScene(options: WorldTimeOptions): Promise<ActiveItemResult>;
    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world scene selection
     */
    static async activeScene(optionsOrWorld?: WorldTimeOptions | WorldInput, time?: number | null): Promise<ActiveItemResult> {
        const options: WorldTimeOptions = isWorldTimeOptions(optionsOrWorld)
            ? optionsOrWorld
            : ({ world: optionsOrWorld, time: time } as WorldTimeOptions);
        return this.api.activeScene(options);
    }

    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @param world The world to inspect.
     *
     * @returns The active world timeline selection
     */
    static async activeTimeline(world: WorldInput): Promise<ActiveItemResult>;
    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @param world The world to inspect.
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @returns The active world timeline selection
     */
    static async activeTimeline(world: WorldInput, time: number | null): Promise<ActiveItemResult>;
    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world timeline selection
     */
    static async activeTimeline(options: WorldTimeOptions): Promise<ActiveItemResult>;
    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @returns The active world timeline selection
     */
    static async activeTimeline(optionsOrWorld?: WorldTimeOptions | WorldInput, time?: number | null): Promise<ActiveItemResult> {
        const options: WorldTimeOptions = isWorldTimeOptions(optionsOrWorld)
            ? optionsOrWorld
            : ({ world: optionsOrWorld, time: time } as WorldTimeOptions);
        return this.api.activeTimeline(options);
    }

    /**
     * Add a 2D or 3D camera node to a world; cameras may only belong to worlds, scenes and timelines.
     *
     * @param camera The camera to add.
     * @param world The world to update.
     *
     * @returns The world with the camera added
     */
    static async addCamera(camera: SceneCameraValue, world: WorldInput): Promise<WorldInput>;
    /**
     * Add a 2D or 3D camera node to a world; cameras may only belong to worlds, scenes and timelines.
     *
     * @param options Wire request for `World.addCamera` with its payload fields.
     *
     * @returns The world with the camera added
     */
    static async addCamera(options: WorldAddCameraOptions): Promise<WorldInput>;
    /**
     * Add a 2D or 3D camera node to a world; cameras may only belong to worlds, scenes and timelines.
     *
     * @param options Wire request for `World.addCamera` with its payload fields.
     *
     * @returns The world with the camera added
     */
    static async addCamera(optionsOrCamera?: WorldAddCameraOptions | SceneCameraValue, world?: WorldInput): Promise<WorldInput> {
        const options: WorldAddCameraOptions = isWorldAddCameraOptions(optionsOrCamera)
            ? optionsOrCamera
            : ({ camera: optionsOrCamera, world: world } as WorldAddCameraOptions);
        return this.api.addCamera(options);
    }

    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * @param scene The scene to add.
     * @param world The world to update.
     *
     * @returns The world with the scene added
     */
    static async addScene(scene: SceneInput, world: WorldInput): Promise<WorldInput>;
    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * @param options Wire request for `World.addScene` with its payload fields.
     *
     * @returns The world with the scene added
     */
    static async addScene(options: WorldAddSceneOptions): Promise<WorldInput>;
    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * @param options Wire request for `World.addScene` with its payload fields.
     *
     * @returns The world with the scene added
     */
    static async addScene(optionsOrScene?: WorldAddSceneOptions | SceneInput, world?: WorldInput): Promise<WorldInput> {
        const options: WorldAddSceneOptions = isWorldAddSceneOptions(optionsOrScene)
            ? optionsOrScene
            : ({ scene: optionsOrScene, world: world } as WorldAddSceneOptions);
        return this.api.addScene(options);
    }

    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * @param timeline The timeline to add.
     * @param world The world to update.
     *
     * @returns The world with the timeline added
     */
    static async addTimeline(timeline: TimelineContextInput, world: WorldInput): Promise<WorldInput>;
    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * @param options Wire request for `World.addTimeline` with its payload fields.
     *
     * @returns The world with the timeline added
     */
    static async addTimeline(options: WorldAddTimelineOptions): Promise<WorldInput>;
    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * @param options Wire request for `World.addTimeline` with its payload fields.
     *
     * @returns The world with the timeline added
     */
    static async addTimeline(optionsOrTimeline?: WorldAddTimelineOptions | TimelineContextInput, world?: WorldInput): Promise<WorldInput> {
        const options: WorldAddTimelineOptions = isWorldAddTimelineOptions(optionsOrTimeline)
            ? optionsOrTimeline
            : ({ timeline: optionsOrTimeline, world: world } as WorldAddTimelineOptions);
        return this.api.addTimeline(options);
    }

    /**
     * Create an empty world value with its default 10x-50x scene-space configuration.
     *
     * @returns The new world value
     */
    static async create(): Promise<WorldInput>;
    /**
     * Create an empty world value with its default 10x-50x scene-space configuration.
     *
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     *
     * @returns The new world value
     */
    static async create(kind: SceneKind | null): Promise<WorldInput>;
    /**
     * Create an empty world value with its default 10x-50x scene-space configuration.
     *
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     *
     * @returns The new world value
     */
    static async create(kind: SceneKind | null, name: string | null): Promise<WorldInput>;
    /**
     * Create an empty world value with its default 10x-50x scene-space configuration.
     *
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param space The world space configuration.
     *
     * @returns The new world value
     */
    static async create(kind: SceneKind | null, name: string | null, space: WorldSpaceInput | null): Promise<WorldInput>;
    /**
     * Create an empty world value with its default 10x-50x scene-space configuration.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns The new world value
     */
    static async create(options: WorldCreateOptions): Promise<WorldInput>;
    /**
     * Create an empty world value with its default 10x-50x scene-space configuration.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns The new world value
     */
    static async create(optionsOrKind?: WorldCreateOptions | SceneKind | null, name?: string | null, space?: WorldSpaceInput | null): Promise<WorldInput> {
        const options: WorldCreateOptions = isWorldCreateOptions(optionsOrKind)
            ? optionsOrKind
            : ({ kind: optionsOrKind, name: name, space: space } as WorldCreateOptions);
        return this.api.create(options);
    }

    /**
     * Sample world-space depth-of-field opacity and blur for a camera distance.
     *
     * @param distance The distance in world units.
     * @param world The world to inspect.
     *
     * @returns The world-space DOF sample
     */
    static async dofAt(distance: number, world: WorldInput): Promise<WorldDofResult>;
    /**
     * Sample world-space depth-of-field opacity and blur for a camera distance.
     *
     * @param options A world distance query (LOD/DOF).
     *
     * @returns The world-space DOF sample
     */
    static async dofAt(options: WorldDistanceOptions): Promise<WorldDofResult>;
    /**
     * Sample world-space depth-of-field opacity and blur for a camera distance.
     *
     * @param options A world distance query (LOD/DOF).
     *
     * @returns The world-space DOF sample
     */
    static async dofAt(optionsOrDistance?: WorldDistanceOptions | number, world?: WorldInput): Promise<WorldDofResult> {
        const options: WorldDistanceOptions = isWorldDistanceOptions(optionsOrDistance)
            ? optionsOrDistance
            : ({ distance: optionsOrDistance, world: world } as WorldDistanceOptions);
        return this.api.dofAt(options);
    }

    /**
     * Bake a world's active scenes and cameras through its world space into a storyboard model.
     *
     * @param world The world to bake.
     *
     * @returns The baked storyboard model
     */
    static async generate(world: WorldInput): Promise<Storyboard>;
    /**
     * Bake a world's active scenes and cameras through its world space into a storyboard model.
     *
     * @param world The world to bake.
     * @param options The bake options.
     *
     * @returns The baked storyboard model
     */
    static async generate(world: WorldInput, options: BakeOptionsInput): Promise<Storyboard>;
    /**
     * Bake a world's active scenes and cameras through its world space into a storyboard model.
     *
     * @param options Wire request for `World.generate` with its payload fields.
     *
     * @returns The baked storyboard model
     */
    static async generate(options: WorldGenerateOptions): Promise<Storyboard>;
    /**
     * Bake a world's active scenes and cameras through its world space into a storyboard model.
     *
     * @param options Wire request for `World.generate` with its payload fields.
     *
     * @returns The baked storyboard model
     */
    static async generate(optionsOrWorld?: WorldGenerateOptions | WorldInput, optionsValue?: BakeOptionsInput): Promise<Storyboard> {
        const options: WorldGenerateOptions = isWorldGenerateOptions(optionsOrWorld)
            ? optionsOrWorld
            : ({ world: optionsOrWorld, options: optionsValue } as WorldGenerateOptions);
        return this.api.generate(options);
    }

    /**
     * Select the world-space LOD level for a distance in world units.
     *
     * @param distance The distance in world units.
     * @param world The world to inspect.
     *
     * @returns The selected LOD level and detail scale
     */
    static async lodAt(distance: number, world: WorldInput): Promise<LodSampleResult>;
    /**
     * Select the world-space LOD level for a distance in world units.
     *
     * @param options A world distance query (LOD/DOF).
     *
     * @returns The selected LOD level and detail scale
     */
    static async lodAt(options: WorldDistanceOptions): Promise<LodSampleResult>;
    /**
     * Select the world-space LOD level for a distance in world units.
     *
     * @param options A world distance query (LOD/DOF).
     *
     * @returns The selected LOD level and detail scale
     */
    static async lodAt(optionsOrDistance?: WorldDistanceOptions | number, world?: WorldInput): Promise<LodSampleResult> {
        const options: WorldDistanceOptions = isWorldDistanceOptions(optionsOrDistance)
            ? optionsOrDistance
            : ({ distance: optionsOrDistance, world: world } as WorldDistanceOptions);
        return this.api.lodAt(options);
    }

    /**
     * Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds.
     *
     * @param world The world to inspect.
     *
     * @returns The resolved world space
     */
    static async space(world: WorldInput): Promise<WorldSpaceResult>;
    /**
     * Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds.
     *
     * @param options A world inspection request.
     *
     * @returns The resolved world space
     */
    static async space(options: WorldOptions): Promise<WorldSpaceResult>;
    /**
     * Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds.
     *
     * @param options A world inspection request.
     *
     * @returns The resolved world space
     */
    static async space(optionsOrWorld?: WorldOptions | WorldInput): Promise<WorldSpaceResult> {
        const options: WorldOptions = isWorldOptions(optionsOrWorld)
            ? optionsOrWorld
            : ({ world: optionsOrWorld } as WorldOptions);
        return this.api.space(options);
    }

    /**
     * Return the keyframed time span across a world's scenes, cameras and timelines.
     *
     * @param world The world to inspect.
     *
     * @returns The world's keyframed span
     */
    static async timeRange(world: WorldInput): Promise<TimeRangeResult>;
    /**
     * Return the keyframed time span across a world's scenes, cameras and timelines.
     *
     * @param options A world inspection request.
     *
     * @returns The world's keyframed span
     */
    static async timeRange(options: WorldOptions): Promise<TimeRangeResult>;
    /**
     * Return the keyframed time span across a world's scenes, cameras and timelines.
     *
     * @param options A world inspection request.
     *
     * @returns The world's keyframed span
     */
    static async timeRange(optionsOrWorld?: WorldOptions | WorldInput): Promise<TimeRangeResult> {
        const options: WorldOptions = isWorldOptions(optionsOrWorld)
            ? optionsOrWorld
            : ({ world: optionsOrWorld } as WorldOptions);
        return this.api.timeRange(options);
    }
}
