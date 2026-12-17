import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { WorldAPI } from '../../../../api/scene/WorldAPI';
import type { ActiveItemResult } from '../../../../models/api/timeline/ActiveItemResult';
import type { BakeOptions } from '../../../../models/scene/BakeOptions';
import type { DimensionKind } from '../../../../models/scene/DimensionKind';
import type { Keyframe1 } from '../../../../models/keyframe/Keyframe1';
import type { Keyframe3 } from '../../../../models/keyframe/Keyframe3';
import type { Keyframe4 } from '../../../../models/keyframe/Keyframe4';
import type { LodSampleResult } from '../../../../models/api/media/LodSampleResult';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { Scene } from '../../../../models/scene/Scene';
import type { SceneCameraValue } from '../../../../models/scene/SceneCameraValue';
import type { Storyboard } from '../../../../models/storyboard/Storyboard';
import type { TimeRangeResult } from '../../../../models/api/timeline/TimeRangeResult';
import type { TimelineContext } from '../../../../models/timeline/TimelineContext';
import type { TransformTimeline3d } from '../../../../models/storyboard/TransformTimeline3d';
import type { World as WorldModel } from '../../../../models/scene/World';
import type { WorldDofResult } from '../../../../models/api/scene/WorldDofResult';
import type { WorldSpace } from '../../../../models/scene/WorldSpace';
import type { WorldSpaceResult } from '../../../../models/api/scene/WorldSpaceResult';
import type { World as WorldRuntime } from '../../../runtime/scene/World';
import type { WorldAddCameraOptions, WorldAddSceneOptions, WorldAddTimelineOptions, WorldCreateOptions, WorldDistanceOptions, WorldGenerateOptions, WorldTimeOptions } from '../../../options';
import { isWorldAddCameraOptions, isWorldAddSceneOptions, isWorldAddTimelineOptions, isWorldCreateOptions, isWorldDistanceOptions, isWorldGenerateOptions, isWorldTimeOptions } from '../../../options';

/**
 * The abstract osbClient `World` base client.
 */
export abstract class World implements Disposable {
    /** Creates a new `World` base client. */
    constructor(
        protected readonly configuration: Configuration,
        readonly value: WorldModel
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /** Creates a public runtime value client from an operation result. */
    protected createValueClient(tag: string, value: unknown): unknown {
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
    async activeCamera(optionsOrTime?: WorldTimeOptions | number | null): Promise<ActiveItemResult> {
        const options: WorldTimeOptions = isWorldTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as WorldTimeOptions);
        return new WorldAPI(this.configuration).activeCamera({ ...options, world: this.value } as Parameters<WorldAPI['activeCamera']>[0]);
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
    async activeScene(optionsOrTime?: WorldTimeOptions | number | null): Promise<ActiveItemResult> {
        const options: WorldTimeOptions = isWorldTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as WorldTimeOptions);
        return new WorldAPI(this.configuration).activeScene({ ...options, world: this.value } as Parameters<WorldAPI['activeScene']>[0]);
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
    async activeTimeline(optionsOrTime?: WorldTimeOptions | number | null): Promise<ActiveItemResult> {
        const options: WorldTimeOptions = isWorldTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as WorldTimeOptions);
        return new WorldAPI(this.configuration).activeTimeline({ ...options, world: this.value } as Parameters<WorldAPI['activeTimeline']>[0]);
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
    async addCamera(optionsOrCamera?: WorldAddCameraOptions | SceneCameraValue): Promise<WorldRuntime> {
        const options: WorldAddCameraOptions = isWorldAddCameraOptions(optionsOrCamera)
            ? optionsOrCamera
            : ({ camera: optionsOrCamera } as WorldAddCameraOptions);
        const value = await new WorldAPI(this.configuration).addCamera({ ...options, world: this.value } as Parameters<WorldAPI['addCamera']>[0]);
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
    async addScene(optionsOrScene?: WorldAddSceneOptions | Scene): Promise<WorldRuntime> {
        const options: WorldAddSceneOptions = isWorldAddSceneOptions(optionsOrScene)
            ? optionsOrScene
            : ({ scene: optionsOrScene } as WorldAddSceneOptions);
        const value = await new WorldAPI(this.configuration).addScene({ ...options, world: this.value } as Parameters<WorldAPI['addScene']>[0]);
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
    async addTimeline(optionsOrTimeline?: WorldAddTimelineOptions | TimelineContext): Promise<WorldRuntime> {
        const options: WorldAddTimelineOptions = isWorldAddTimelineOptions(optionsOrTimeline)
            ? optionsOrTimeline
            : ({ timeline: optionsOrTimeline } as WorldAddTimelineOptions);
        const value = await new WorldAPI(this.configuration).addTimeline({ ...options, world: this.value } as Parameters<WorldAPI['addTimeline']>[0]);
        return this.createValueClient('World', value) as WorldRuntime;
    }

    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @returns The new world value
     */
    async create(): Promise<WorldRuntime>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @returns The new world value
     */
    async create(children: Node3d[]): Promise<WorldRuntime>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     *
     * @returns The new world value
     */
    async create(children: Node3d[], color: Keyframe4[]): Promise<WorldRuntime>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     *
     * @returns The new world value
     */
    async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null): Promise<WorldRuntime>;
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
    async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null): Promise<WorldRuntime>;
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
    async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[]): Promise<WorldRuntime>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     *
     * @returns The new world value
     */
    async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[]): Promise<WorldRuntime>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     *
     * @returns The new world value
     */
    async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[]): Promise<WorldRuntime>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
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
     * @returns The new world value
     */
    async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[]): Promise<WorldRuntime>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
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
     * @returns The new world value
     */
    async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[]): Promise<WorldRuntime>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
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
     * @returns The new world value
     */
    async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[]): Promise<WorldRuntime>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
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
     * @returns The new world value
     */
    async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[], rotationY: Keyframe1[]): Promise<WorldRuntime>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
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
     * @returns The new world value
     */
    async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[]): Promise<WorldRuntime>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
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
     * @returns The new world value
     */
    async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[], scale: Keyframe3[]): Promise<WorldRuntime>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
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
     * @returns The new world value
     */
    async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[], scale: Keyframe3[], space: WorldSpace | null): Promise<WorldRuntime>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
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
     * @returns The new world value
     */
    async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[], scale: Keyframe3[], space: WorldSpace | null, timeline: TransformTimeline3d | null): Promise<WorldRuntime>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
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
     * @returns The new world value
     */
    async create(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[], scale: Keyframe3[], space: WorldSpace | null, timeline: TransformTimeline3d | null, zDepth: Keyframe1[]): Promise<WorldRuntime>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns The new world value
     */
    async create(options: WorldCreateOptions): Promise<WorldRuntime>;
    /**
     * Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @returns The new world value
     */
    async create(optionsOrChildren?: WorldCreateOptions | Node3d[], color?: Keyframe4[], kind?: DimensionKind | null, name?: string | null, opacity?: Keyframe1[], orientation?: Keyframe4[], pivot?: Keyframe3[], position?: Keyframe3[], rotation?: Keyframe3[], rotationX?: Keyframe1[], rotationY?: Keyframe1[], rotationZ?: Keyframe1[], scale?: Keyframe3[], space?: WorldSpace | null, timeline?: TransformTimeline3d | null, zDepth?: Keyframe1[]): Promise<WorldRuntime> {
        const options: WorldCreateOptions = isWorldCreateOptions(optionsOrChildren)
            ? optionsOrChildren
            : ({ children: optionsOrChildren, color: color, kind: kind, name: name, opacity: opacity, orientation: orientation, pivot: pivot, position: position, rotation: rotation, rotationX: rotationX, rotationY: rotationY, rotationZ: rotationZ, scale: scale, space: space, timeline: timeline, zDepth: zDepth } as WorldCreateOptions);
        const value = await new WorldAPI(this.configuration).create(options);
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
    async dofAt(optionsOrDistance?: WorldDistanceOptions | number): Promise<WorldDofResult> {
        const options: WorldDistanceOptions = isWorldDistanceOptions(optionsOrDistance)
            ? optionsOrDistance
            : ({ distance: optionsOrDistance } as WorldDistanceOptions);
        return new WorldAPI(this.configuration).dofAt({ ...options, world: this.value } as Parameters<WorldAPI['dofAt']>[0]);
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
    async generate(optionsOrOptions?: WorldGenerateOptions | BakeOptions): Promise<Storyboard> {
        const options: WorldGenerateOptions = isWorldGenerateOptions(optionsOrOptions)
            ? optionsOrOptions
            : ({ options: optionsOrOptions } as WorldGenerateOptions);
        return new WorldAPI(this.configuration).generate({ ...options, world: this.value } as Parameters<WorldAPI['generate']>[0]);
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
    async lodAt(optionsOrDistance?: WorldDistanceOptions | number): Promise<LodSampleResult> {
        const options: WorldDistanceOptions = isWorldDistanceOptions(optionsOrDistance)
            ? optionsOrDistance
            : ({ distance: optionsOrDistance } as WorldDistanceOptions);
        return new WorldAPI(this.configuration).lodAt({ ...options, world: this.value } as Parameters<WorldAPI['lodAt']>[0]);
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
     * Return the keyframed time span across a world's scenes, cameras, timelines and world elements.
     *
     * @returns The world's keyframed span
     */
    async timeRange(): Promise<TimeRangeResult> {
        return new WorldAPI(this.configuration).timeRange({ world: this.value } as Parameters<WorldAPI['timeRange']>[0]);
    }
}
