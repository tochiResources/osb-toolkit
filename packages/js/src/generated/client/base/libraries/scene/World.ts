import type { Configuration } from '../../../../runtime';
import { WorldAPI } from '../../../../api/scene/WorldAPI';
import type { ActiveItemResult } from '../../../../models/api/timeline/ActiveItemResult';
import type { BakeOptions } from '../../../../models/scene/BakeOptions';
import type { DimensionKind } from '../../../../models/scene/DimensionKind';
import type { Keyframe1 } from '../../../../models/keyframe/Keyframe1';
import type { Keyframe3 } from '../../../../models/keyframe/Keyframe3';
import type { Keyframe4 } from '../../../../models/keyframe/Keyframe4';
import type { LodSampleResult } from '../../../../models/api/media/LodSampleResult';
import type { Node3d } from '../../../../models/scene/Node3d';
import type { Scene } from '../../../../models/scene/Scene';
import type { SceneCameraValue } from '../../../../models/scene/SceneCameraValue';
import type { Storyboard } from '../../../../models/storyboard/Storyboard';
import type { TimeRangeResult } from '../../../../models/api/timeline/TimeRangeResult';
import type { TimelineContext } from '../../../../models/timeline/TimelineContext';
import type { TransformTimeline3d } from '../../../../models/scene/TransformTimeline3d';
import type { World as WorldModel } from '../../../../models/scene/World';
import type { WorldDofResult } from '../../../../models/api/scene/WorldDofResult';
import type { WorldSpace } from '../../../../models/scene/WorldSpace';
import type { WorldSpaceResult } from '../../../../models/api/scene/WorldSpaceResult';
import type { WorldAddCameraOptions, WorldAddSceneOptions, WorldAddTimelineOptions, WorldCreateOptions, WorldDistanceOptions, WorldGenerateOptions, WorldOptions, WorldTimeOptions } from '../../../options';
import { isWorldAddCameraOptions, isWorldAddSceneOptions, isWorldAddTimelineOptions, isWorldCreateOptions, isWorldDistanceOptions, isWorldGenerateOptions, isWorldOptions, isWorldTimeOptions } from '../../../options';

/**
 * The stateless osbClient `World` base client.
 */
export abstract class World {
    /** The stateless native bridge configuration resolved by the `World` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `World` must be bound to a stateless native bridge.');
    }

    /** The generated `World` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `World` must be bound to a stateless native bridge.');
    }

    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @param world The world to inspect.
     *
     * @returns The active world camera selection
     */
    static async activeCamera(world: WorldModel): Promise<ActiveItemResult>;
    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @param world The world to inspect.
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @returns The active world camera selection
     */
    static async activeCamera(world: WorldModel, time: number | null): Promise<ActiveItemResult>;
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
    static async activeCamera(optionsOrWorld?: WorldTimeOptions | WorldModel, time?: number | null): Promise<ActiveItemResult> {
        const options: WorldTimeOptions = isWorldTimeOptions(optionsOrWorld)
            ? optionsOrWorld
            : ({ world: optionsOrWorld, time: time } as WorldTimeOptions);
        return new WorldAPI(this.configuration).activeCamera(options);
    }

    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @param world The world to inspect.
     *
     * @returns The active world scene selection
     */
    static async activeScene(world: WorldModel): Promise<ActiveItemResult>;
    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @param world The world to inspect.
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @returns The active world scene selection
     */
    static async activeScene(world: WorldModel, time: number | null): Promise<ActiveItemResult>;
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
    static async activeScene(optionsOrWorld?: WorldTimeOptions | WorldModel, time?: number | null): Promise<ActiveItemResult> {
        const options: WorldTimeOptions = isWorldTimeOptions(optionsOrWorld)
            ? optionsOrWorld
            : ({ world: optionsOrWorld, time: time } as WorldTimeOptions);
        return new WorldAPI(this.configuration).activeScene(options);
    }

    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @param world The world to inspect.
     *
     * @returns The active world timeline selection
     */
    static async activeTimeline(world: WorldModel): Promise<ActiveItemResult>;
    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @param world The world to inspect.
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @returns The active world timeline selection
     */
    static async activeTimeline(world: WorldModel, time: number | null): Promise<ActiveItemResult>;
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
    static async activeTimeline(optionsOrWorld?: WorldTimeOptions | WorldModel, time?: number | null): Promise<ActiveItemResult> {
        const options: WorldTimeOptions = isWorldTimeOptions(optionsOrWorld)
            ? optionsOrWorld
            : ({ world: optionsOrWorld, time: time } as WorldTimeOptions);
        return new WorldAPI(this.configuration).activeTimeline(options);
    }

    /**
     * Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
     *
     * @param camera The camera to add.
     * @param world The world to update.
     *
     * @returns The world with the camera added
     */
    static async addCamera(camera: SceneCameraValue, world: WorldModel): Promise<WorldModel>;
    /**
     * Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
     *
     * @param options Wire request for `World.addCamera` with its payload fields.
     *
     * @returns The world with the camera added
     */
    static async addCamera(options: WorldAddCameraOptions): Promise<WorldModel>;
    /**
     * Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
     *
     * @param options Wire request for `World.addCamera` with its payload fields.
     *
     * @returns The world with the camera added
     */
    static async addCamera(optionsOrCamera?: WorldAddCameraOptions | SceneCameraValue, world?: WorldModel): Promise<WorldModel> {
        const options: WorldAddCameraOptions = isWorldAddCameraOptions(optionsOrCamera)
            ? optionsOrCamera
            : ({ camera: optionsOrCamera, world: world } as WorldAddCameraOptions);
        return new WorldAPI(this.configuration).addCamera(options);
    }

    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * @param scene The scene to add.
     * @param world The world to update.
     *
     * @returns The world with the scene added
     */
    static async addScene(scene: Scene, world: WorldModel): Promise<WorldModel>;
    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * @param options Wire request for `World.addScene` with its payload fields.
     *
     * @returns The world with the scene added
     */
    static async addScene(options: WorldAddSceneOptions): Promise<WorldModel>;
    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * @param options Wire request for `World.addScene` with its payload fields.
     *
     * @returns The world with the scene added
     */
    static async addScene(optionsOrScene?: WorldAddSceneOptions | Scene, world?: WorldModel): Promise<WorldModel> {
        const options: WorldAddSceneOptions = isWorldAddSceneOptions(optionsOrScene)
            ? optionsOrScene
            : ({ scene: optionsOrScene, world: world } as WorldAddSceneOptions);
        return new WorldAPI(this.configuration).addScene(options);
    }

    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * @param timeline The timeline to add.
     * @param world The world to update.
     *
     * @returns The world with the timeline added
     */
    static async addTimeline(timeline: TimelineContext, world: WorldModel): Promise<WorldModel>;
    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * @param options Wire request for `World.addTimeline` with its payload fields.
     *
     * @returns The world with the timeline added
     */
    static async addTimeline(options: WorldAddTimelineOptions): Promise<WorldModel>;
    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * @param options Wire request for `World.addTimeline` with its payload fields.
     *
     * @returns The world with the timeline added
     */
    static async addTimeline(optionsOrTimeline?: WorldAddTimelineOptions | TimelineContext, world?: WorldModel): Promise<WorldModel> {
        const options: WorldAddTimelineOptions = isWorldAddTimelineOptions(optionsOrTimeline)
            ? optionsOrTimeline
            : ({ timeline: optionsOrTimeline, world: world } as WorldAddTimelineOptions);
        return new WorldAPI(this.configuration).addTimeline(options);
    }

    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @returns The new world value
     */
    static async create(): Promise<WorldModel>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @returns The new world value
     */
    static async create(children: Node3d[]): Promise<WorldModel>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     *
     * @returns The new world value
     */
    static async create(children: Node3d[], color: Keyframe4[]): Promise<WorldModel>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     *
     * @returns The new world value
     */
    static async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null): Promise<WorldModel>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     *
     * @returns The new world value
     */
    static async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null): Promise<WorldModel>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     *
     * @returns The new world value
     */
    static async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[]): Promise<WorldModel>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     *
     * @returns The new world value
     */
    static async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], pivot: Keyframe3[]): Promise<WorldModel>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     *
     * @returns The new world value
     */
    static async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], pivot: Keyframe3[], position: Keyframe3[]): Promise<WorldModel>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     *
     * @returns The new world value
     */
    static async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[]): Promise<WorldModel>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationQuaternion World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     *
     * @returns The new world value
     */
    static async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationQuaternion: Keyframe4[]): Promise<WorldModel>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationQuaternion World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     *
     * @returns The new world value
     */
    static async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationQuaternion: Keyframe4[], rotationX: Keyframe1[]): Promise<WorldModel>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationQuaternion World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     * @param rotationY World-root Y-axis rotation keyframes applied to elements in the world.
     *
     * @returns The new world value
     */
    static async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationQuaternion: Keyframe4[], rotationX: Keyframe1[], rotationY: Keyframe1[]): Promise<WorldModel>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationQuaternion World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     * @param rotationY World-root Y-axis rotation keyframes applied to elements in the world.
     * @param rotationZ World-root Z-axis rotation keyframes applied to elements in the world.
     *
     * @returns The new world value
     */
    static async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationQuaternion: Keyframe4[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[]): Promise<WorldModel>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationQuaternion World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     * @param rotationY World-root Y-axis rotation keyframes applied to elements in the world.
     * @param rotationZ World-root Z-axis rotation keyframes applied to elements in the world.
     * @param scale World-root scale keyframes applied to elements in the world.
     *
     * @returns The new world value
     */
    static async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationQuaternion: Keyframe4[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[], scale: Keyframe3[]): Promise<WorldModel>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationQuaternion World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     * @param rotationY World-root Y-axis rotation keyframes applied to elements in the world.
     * @param rotationZ World-root Z-axis rotation keyframes applied to elements in the world.
     * @param scale World-root scale keyframes applied to elements in the world.
     * @param space The world space configuration.
     *
     * @returns The new world value
     */
    static async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationQuaternion: Keyframe4[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[], scale: Keyframe3[], space: WorldSpace | null): Promise<WorldModel>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationQuaternion World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     * @param rotationY World-root Y-axis rotation keyframes applied to elements in the world.
     * @param rotationZ World-root Z-axis rotation keyframes applied to elements in the world.
     * @param scale World-root scale keyframes applied to elements in the world.
     * @param space The world space configuration.
     * @param timeline The world node's per-field transform timeline applied to elements in the world.
     *
     * @returns The new world value
     */
    static async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationQuaternion: Keyframe4[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[], scale: Keyframe3[], space: WorldSpace | null, timeline: TransformTimeline3d | null): Promise<WorldModel>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationQuaternion World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     * @param rotationY World-root Y-axis rotation keyframes applied to elements in the world.
     * @param rotationZ World-root Z-axis rotation keyframes applied to elements in the world.
     * @param scale World-root scale keyframes applied to elements in the world.
     * @param space The world space configuration.
     * @param timeline The world node's per-field transform timeline applied to elements in the world.
     * @param zDepth World-root depth-offset keyframes applied to elements in the world.
     *
     * @returns The new world value
     */
    static async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationQuaternion: Keyframe4[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[], scale: Keyframe3[], space: WorldSpace | null, timeline: TransformTimeline3d | null, zDepth: Keyframe1[]): Promise<WorldModel>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns The new world value
     */
    static async create(options: WorldCreateOptions): Promise<WorldModel>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns The new world value
     */
    static async create(optionsOrChildren?: WorldCreateOptions | Node3d[], color?: Keyframe4[], kind?: DimensionKind | null, name?: string | null, opacity?: Keyframe1[], pivot?: Keyframe3[], position?: Keyframe3[], rotation?: Keyframe3[], rotationQuaternion?: Keyframe4[], rotationX?: Keyframe1[], rotationY?: Keyframe1[], rotationZ?: Keyframe1[], scale?: Keyframe3[], space?: WorldSpace | null, timeline?: TransformTimeline3d | null, zDepth?: Keyframe1[]): Promise<WorldModel> {
        const options: WorldCreateOptions = isWorldCreateOptions(optionsOrChildren)
            ? optionsOrChildren
            : ({ children: optionsOrChildren, color: color, kind: kind, name: name, opacity: opacity, pivot: pivot, position: position, rotation: rotation, rotationQuaternion: rotationQuaternion, rotationX: rotationX, rotationY: rotationY, rotationZ: rotationZ, scale: scale, space: space, timeline: timeline, zDepth: zDepth } as WorldCreateOptions);
        return new WorldAPI(this.configuration).create(options);
    }

    /**
     * Sample world-space depth-of-field opacity and blur for a camera distance.
     *
     * @param distance The distance in world units.
     * @param world The world to inspect.
     *
     * @returns The world-space DOF sample
     */
    static async dofAt(distance: number, world: WorldModel): Promise<WorldDofResult>;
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
    static async dofAt(optionsOrDistance?: WorldDistanceOptions | number, world?: WorldModel): Promise<WorldDofResult> {
        const options: WorldDistanceOptions = isWorldDistanceOptions(optionsOrDistance)
            ? optionsOrDistance
            : ({ distance: optionsOrDistance, world: world } as WorldDistanceOptions);
        return new WorldAPI(this.configuration).dofAt(options);
    }

    /**
     * Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
     *
     * @param world The world to bake.
     *
     * @returns The baked storyboard model
     */
    static async generate(world: WorldModel): Promise<Storyboard>;
    /**
     * Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
     *
     * @param world The world to bake.
     * @param options The bake options.
     *
     * @returns The baked storyboard model
     */
    static async generate(world: WorldModel, options: BakeOptions): Promise<Storyboard>;
    /**
     * Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
     *
     * @param options Wire request for `World.generate` with its payload fields.
     *
     * @returns The baked storyboard model
     */
    static async generate(options: WorldGenerateOptions): Promise<Storyboard>;
    /**
     * Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
     *
     * @param options Wire request for `World.generate` with its payload fields.
     *
     * @returns The baked storyboard model
     */
    static async generate(optionsOrWorld?: WorldGenerateOptions | WorldModel, optionsValue?: BakeOptions): Promise<Storyboard> {
        const options: WorldGenerateOptions = isWorldGenerateOptions(optionsOrWorld)
            ? optionsOrWorld
            : ({ world: optionsOrWorld, options: optionsValue } as WorldGenerateOptions);
        return new WorldAPI(this.configuration).generate(options);
    }

    /**
     * Select the world-space LOD level for a distance in world units.
     *
     * @param distance The distance in world units.
     * @param world The world to inspect.
     *
     * @returns The selected LOD level and detail scale
     */
    static async lodAt(distance: number, world: WorldModel): Promise<LodSampleResult>;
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
    static async lodAt(optionsOrDistance?: WorldDistanceOptions | number, world?: WorldModel): Promise<LodSampleResult> {
        const options: WorldDistanceOptions = isWorldDistanceOptions(optionsOrDistance)
            ? optionsOrDistance
            : ({ distance: optionsOrDistance, world: world } as WorldDistanceOptions);
        return new WorldAPI(this.configuration).lodAt(options);
    }

    /**
     * Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips.
     *
     * @param world The world to inspect.
     *
     * @returns The resolved world space
     */
    static async space(world: WorldModel): Promise<WorldSpaceResult>;
    /**
     * Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips.
     *
     * @param options A world inspection request.
     *
     * @returns The resolved world space
     */
    static async space(options: WorldOptions): Promise<WorldSpaceResult>;
    /**
     * Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips.
     *
     * @param options A world inspection request.
     *
     * @returns The resolved world space
     */
    static async space(optionsOrWorld?: WorldOptions | WorldModel): Promise<WorldSpaceResult> {
        const options: WorldOptions = isWorldOptions(optionsOrWorld)
            ? optionsOrWorld
            : ({ world: optionsOrWorld } as WorldOptions);
        return new WorldAPI(this.configuration).space(options);
    }

    /**
     * Return the keyframed time span across a world's scenes, cameras, timelines and world elements.
     *
     * @param world The world to inspect.
     *
     * @returns The world's keyframed span
     */
    static async timeRange(world: WorldModel): Promise<TimeRangeResult>;
    /**
     * Return the keyframed time span across a world's scenes, cameras, timelines and world elements.
     *
     * @param options A world inspection request.
     *
     * @returns The world's keyframed span
     */
    static async timeRange(options: WorldOptions): Promise<TimeRangeResult>;
    /**
     * Return the keyframed time span across a world's scenes, cameras, timelines and world elements.
     *
     * @param options A world inspection request.
     *
     * @returns The world's keyframed span
     */
    static async timeRange(optionsOrWorld?: WorldOptions | WorldModel): Promise<TimeRangeResult> {
        const options: WorldOptions = isWorldOptions(optionsOrWorld)
            ? optionsOrWorld
            : ({ world: optionsOrWorld } as WorldOptions);
        return new WorldAPI(this.configuration).timeRange(options);
    }
}
