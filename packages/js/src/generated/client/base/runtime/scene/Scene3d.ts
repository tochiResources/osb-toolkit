import type { Configuration } from '../../../../runtime';
import type { Layer } from '../../../runtime/storyboard/Layer';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
import { Scene3dAPI } from '../../../../api/scene/Scene3dAPI';
import { StoryboardObjectScene3d as StoryboardObjectScene3dBase } from './StoryboardObjectScene3d';
import type { Color4 } from '../../../../models/color/Color4';
import type { Object3d } from '../../../../models/storyboard/Object3d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { Scene3d as Scene3dModel } from '../../../../models/scene/Scene3d';
import type { Scene3dInfo } from '../../../../models/scene/Scene3dInfo';
import type { Scene3dState } from '../../../../models/scene/Scene3dState';
import type { TimelineContext } from '../../../../models/timeline/TimelineContext';
import type { Vector3 } from '../../../../models/core/Vector3';
import { Camera2dFromJSON } from '../../../../models/scene/Camera2d';
import { Camera3dFromJSON } from '../../../../models/scene/Camera3d';
import { ColorResultFromJSON } from '../../../../models/api/color/ColorResult';
import { Node3dFromJSON } from '../../../../models/storyboard/Node3d';
import { Node3dCreateRequestToJSON } from '../../../../models/api/storyboard/Node3dCreateRequest';
import { RuntimeObjectLookupRequestToJSON } from '../../../../models/api/storyboard/RuntimeObjectLookupRequest';
import { ScalarResultFromJSON } from '../../../../models/api/core/ScalarResult';
import { Scene3dFromJSON } from '../../../../models/scene/Scene3d';
import { Scene3dAddTimelineRequestToJSON } from '../../../../models/api/scene/Scene3dAddTimelineRequest';
import { Scene3dConfigureRequestToJSON } from '../../../../models/api/scene/Scene3dConfigureRequest';
import { Scene3dInfoFromJSON } from '../../../../models/scene/Scene3dInfo';
import { Scene3dRequestToJSON } from '../../../../models/api/scene/Scene3dRequest';
import { Scene3dStateFromJSON } from '../../../../models/scene/Scene3dState';
import { Scene3dStateRequestToJSON } from '../../../../models/api/scene/Scene3dStateRequest';
import { SceneCamera3dCreateRequestToJSON } from '../../../../models/api/scene/SceneCamera3dCreateRequest';
import { SceneCameraCreateRequestToJSON } from '../../../../models/api/scene/SceneCameraCreateRequest';
import { SceneCameraLookupRequestToJSON } from '../../../../models/api/scene/SceneCameraLookupRequest';
import { SceneCameraValueFromJSON } from '../../../../models/scene/SceneCameraValue';
import { Vector3ResultFromJSON } from '../../../../models/api/core/Vector3Result';
import type { Camera2d } from '../../../runtime/scene/Camera2d';
import type { Camera3d } from '../../../runtime/scene/Camera3d';
import type { Node3d } from '../../../runtime/storyboard/Node3d';
import type { Scene3d as Scene3dRuntime } from '../../../runtime/scene/Scene3d';
import type { Node3dCreateOptions, RuntimeObjectLookupOptions, Scene3dAddTimelineOptions, Scene3dConfigureOptions, Scene3dStateOptions, SceneCamera3dCreateOptions, SceneCameraCreateOptions, SceneCameraLookupOptions } from '../../../options';
import { isNode3dCreateOptions, isRuntimeObjectLookupOptions, isScene3dAddTimelineOptions, isScene3dStateOptions, isSceneCamera3dCreateOptions, isSceneCameraCreateOptions, isSceneCameraLookupOptions } from '../../../options';

/**
 * The abstract osbClient `Scene3d` base client.
 */
export abstract class Scene3d extends StoryboardObjectScene3dBase implements Disposable {
    /** Creates a new `Scene3d` base client. */
    constructor(
        configuration: Configuration,
        value: Scene3dModel
    ) {
        super(configuration, value as never);
    }

    declare readonly value: Scene3dModel & Object3d;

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
     * Add a timeline context to a 3D scene and return the updated scene.
     *
     * @param timeline The timeline to add.
     *
     * @returns The scene with the timeline added
     */
    async addTimeline(timeline: TimelineContext): Promise<Scene3dRuntime>;
    /**
     * Add a timeline context to a 3D scene and return the updated scene.
     *
     * @param options Wire request for `Scene3d.addTimeline` with its payload fields.
     *
     * @returns The scene with the timeline added
     */
    async addTimeline(options: Scene3dAddTimelineOptions): Promise<Scene3dRuntime>;
    /**
     * Add a timeline context to a 3D scene and return the updated scene.
     *
     * @param options Wire request for `Scene3d.addTimeline` with its payload fields.
     *
     * @returns The scene with the timeline added
     */
    async addTimeline(...args: unknown[]): Promise<Scene3dRuntime> {
        const options: Scene3dAddTimelineOptions =
            args.length === 1 && isScene3dAddTimelineOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as Scene3dAddTimelineOptions)
            : (() => {
                  throw new TypeError(`addTimeline: unsupported arguments`);
              })();
        const value = await new Scene3dAPI(this.configuration).addTimeline({ ...options, scene: this.value } as Parameters<Scene3dAPI['addTimeline']>[0]);
        return this.createValueClient('Scene3d', value) as Scene3dRuntime;
    }

    /**
     * Add a timeline context to a 3D scene and return the updated scene.
     *
     * Synchronous variant of `addTimeline`.
     *
     * @param timeline The timeline to add.
     *
     * @returns The scene with the timeline added
     */
    addTimelineSync(timeline: TimelineContext): Scene3dRuntime;
    /**
     * Add a timeline context to a 3D scene and return the updated scene.
     *
     * Synchronous variant of `addTimeline`.
     *
     * @param options Wire request for `Scene3d.addTimeline` with its payload fields.
     *
     * @returns The scene with the timeline added
     */
    addTimelineSync(options: Scene3dAddTimelineOptions): Scene3dRuntime;
    /**
     * Add a timeline context to a 3D scene and return the updated scene.
     *
     * Synchronous variant of `addTimeline`.
     *
     * @param options Wire request for `Scene3d.addTimeline` with its payload fields.
     *
     * @returns The scene with the timeline added
     */
    addTimelineSync(...args: unknown[]): Scene3dRuntime {
        const options: Scene3dAddTimelineOptions =
            args.length === 1 && isScene3dAddTimelineOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as Scene3dAddTimelineOptions)
            : (() => {
                  throw new TypeError(`addTimeline: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Scene3d.addTimeline', Scene3dAddTimelineRequestToJSON({ ...options, scene: this.value } as Parameters<Scene3dAPI['addTimeline']>[0]), Scene3dFromJSON);
        return this.createValueClient('Scene3d', value) as Scene3dRuntime;
    }

    /**
     * Sample the 3d scene's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's color at a time.
     */
    async colorAt(time: number): Promise<Color4>;
    /**
     * Sample the 3d scene's color at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's color at a time.
     */
    async colorAt(options: Scene3dStateOptions): Promise<Color4>;
    /**
     * Sample the 3d scene's color at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's color at a time.
     */
    async colorAt(...args: unknown[]): Promise<Color4> {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`colorAt: unsupported arguments`);
              })();
        return (await new Scene3dAPI(this.configuration).colorAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['colorAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's color at a time.
     *
     * Synchronous variant of `colorAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's color at a time.
     */
    colorAtSync(time: number): Color4;
    /**
     * Sample the 3d scene's color at a time.
     *
     * Synchronous variant of `colorAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's color at a time.
     */
    colorAtSync(options: Scene3dStateOptions): Color4;
    /**
     * Sample the 3d scene's color at a time.
     *
     * Synchronous variant of `colorAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's color at a time.
     */
    colorAtSync(...args: unknown[]): Color4 {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`colorAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Scene3d.colorAt', Scene3dStateRequestToJSON({ ...options, scene: this.value } as Parameters<Scene3dAPI['colorAt']>[0]), ColorResultFromJSON)).value;
    }

    /**
     * Set the 3d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 3d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    async configure(options: Scene3dConfigureOptions): Promise<Scene3dInfo> {
        return new Scene3dAPI(this.configuration).configure({ ...options, scene: this.value } as Parameters<Scene3dAPI['configure']>[0]);
    }

    /**
     * Set the 3d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * Synchronous variant of `configure`.
     *
     * @returns Set the 3d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configureSync(options: Scene3dConfigureOptions): Scene3dInfo {
        return syncBridgeCall(this.configuration, 'Scene3d.configure', Scene3dConfigureRequestToJSON({ ...options, scene: this.value } as Parameters<Scene3dAPI['configure']>[0]), Scene3dInfoFromJSON);
    }

    /**
     * Create a 2D camera value for the 3d scene.
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    async createCamera2d(): Promise<Camera2d>;
    /**
     * Create a 2D camera value for the 3d scene.
     *
     * @param index An optional camera selection index.
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    async createCamera2d(index: number | null): Promise<Camera2d>;
    /**
     * Create a 2D camera value for the 3d scene.
     *
     * @param index An optional camera selection index.
     * @param options The remaining options (`name`).
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    async createCamera2d(index: number | null, options?: Omit<SceneCameraCreateOptions, 'index'>): Promise<Camera2d>;
    /**
     * Create a 2D camera value for the 3d scene.
     *
     * @param options A 2D scene camera factory request.
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    async createCamera2d(options: SceneCameraCreateOptions): Promise<Camera2d>;
    /**
     * Create a 2D camera value for the 3d scene.
     *
     * @param options A 2D scene camera factory request.
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    async createCamera2d(...args: unknown[]): Promise<Camera2d> {
        const options: SceneCameraCreateOptions =
            args.length === 1 && isSceneCameraCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SceneCameraCreateOptions)
            : args.length === 1
            ? ({ index: args[0] } as SceneCameraCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as SceneCameraCreateOptions)
            : (() => {
                  throw new TypeError(`createCamera2d: unsupported arguments`);
              })();
        const value = await new Scene3dAPI(this.configuration).createCamera2d(options);
        return this.createValueClient('Camera2d', value) as Camera2d;
    }

    /**
     * Create a 2D camera value for the 3d scene.
     *
     * Synchronous variant of `createCamera2d`.
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    createCamera2dSync(): Camera2d;
    /**
     * Create a 2D camera value for the 3d scene.
     *
     * Synchronous variant of `createCamera2d`.
     *
     * @param index An optional camera selection index.
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    createCamera2dSync(index: number | null): Camera2d;
    /**
     * Create a 2D camera value for the 3d scene.
     *
     * Synchronous variant of `createCamera2d`.
     *
     * @param index An optional camera selection index.
     * @param options The remaining options (`name`).
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    createCamera2dSync(index: number | null, options?: Omit<SceneCameraCreateOptions, 'index'>): Camera2d;
    /**
     * Create a 2D camera value for the 3d scene.
     *
     * Synchronous variant of `createCamera2d`.
     *
     * @param options A 2D scene camera factory request.
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    createCamera2dSync(options: SceneCameraCreateOptions): Camera2d;
    /**
     * Create a 2D camera value for the 3d scene.
     *
     * Synchronous variant of `createCamera2d`.
     *
     * @param options A 2D scene camera factory request.
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    createCamera2dSync(...args: unknown[]): Camera2d {
        const options: SceneCameraCreateOptions =
            args.length === 1 && isSceneCameraCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SceneCameraCreateOptions)
            : args.length === 1
            ? ({ index: args[0] } as SceneCameraCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as SceneCameraCreateOptions)
            : (() => {
                  throw new TypeError(`createCamera2d: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Scene3d.createCamera2d', SceneCameraCreateRequestToJSON(options), Camera2dFromJSON);
        return this.createValueClient('Camera2d', value) as Camera2d;
    }

    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    async createCamera3d(): Promise<Camera3d>;
    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @param index An optional camera selection index.
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    async createCamera3d(index: number | null): Promise<Camera3d>;
    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @param index An optional camera selection index.
     * @param options The remaining options (`kind`, `name`).
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    async createCamera3d(index: number | null, options?: Omit<SceneCamera3dCreateOptions, 'index'>): Promise<Camera3d>;
    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @param options A 3D scene camera factory request.
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    async createCamera3d(options: SceneCamera3dCreateOptions): Promise<Camera3d>;
    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @param options A 3D scene camera factory request.
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    async createCamera3d(...args: unknown[]): Promise<Camera3d> {
        const options: SceneCamera3dCreateOptions =
            args.length === 1 && isSceneCamera3dCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SceneCamera3dCreateOptions)
            : args.length === 1
            ? ({ index: args[0] } as SceneCamera3dCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as SceneCamera3dCreateOptions)
            : (() => {
                  throw new TypeError(`createCamera3d: unsupported arguments`);
              })();
        const value = await new Scene3dAPI(this.configuration).createCamera3d(options);
        return this.createValueClient('Camera3d', value) as Camera3d;
    }

    /**
     * Create a 3D camera value for the 3d scene.
     *
     * Synchronous variant of `createCamera3d`.
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    createCamera3dSync(): Camera3d;
    /**
     * Create a 3D camera value for the 3d scene.
     *
     * Synchronous variant of `createCamera3d`.
     *
     * @param index An optional camera selection index.
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    createCamera3dSync(index: number | null): Camera3d;
    /**
     * Create a 3D camera value for the 3d scene.
     *
     * Synchronous variant of `createCamera3d`.
     *
     * @param index An optional camera selection index.
     * @param options The remaining options (`kind`, `name`).
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    createCamera3dSync(index: number | null, options?: Omit<SceneCamera3dCreateOptions, 'index'>): Camera3d;
    /**
     * Create a 3D camera value for the 3d scene.
     *
     * Synchronous variant of `createCamera3d`.
     *
     * @param options A 3D scene camera factory request.
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    createCamera3dSync(options: SceneCamera3dCreateOptions): Camera3d;
    /**
     * Create a 3D camera value for the 3d scene.
     *
     * Synchronous variant of `createCamera3d`.
     *
     * @param options A 3D scene camera factory request.
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    createCamera3dSync(...args: unknown[]): Camera3d {
        const options: SceneCamera3dCreateOptions =
            args.length === 1 && isSceneCamera3dCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SceneCamera3dCreateOptions)
            : args.length === 1
            ? ({ index: args[0] } as SceneCamera3dCreateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as SceneCamera3dCreateOptions)
            : (() => {
                  throw new TypeError(`createCamera3d: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Scene3d.createCamera3d', SceneCamera3dCreateRequestToJSON(options), Camera3dFromJSON);
        return this.createValueClient('Camera3d', value) as Camera3d;
    }

    /**
     * Create a group node in the 3d scene.
     *
     * @returns Create a group node in the 3d scene.
     */
    async createNode(): Promise<Node3d>;
    /**
     * Create a group node in the 3d scene.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns Create a group node in the 3d scene.
     */
    async createNode(layer: Layer | OsbLayer | string | null): Promise<Node3d>;
    /**
     * Create a group node in the 3d scene.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns Create a group node in the 3d scene.
     */
    async createNode(layer: Layer | OsbLayer | string | null, name: string | null): Promise<Node3d>;
    /**
     * Create a group node in the 3d scene.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns Create a group node in the 3d scene.
     */
    async createNode(options: Node3dCreateOptions): Promise<Node3d>;
    /**
     * Create a group node in the 3d scene.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns Create a group node in the 3d scene.
     */
    async createNode(...args: unknown[]): Promise<Node3d> {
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
                  throw new TypeError(`createNode: unsupported arguments`);
              })();
        const value = await new Scene3dAPI(this.configuration).createNode((() => {
            const layerValue = (options as Node3dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node3dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<Scene3dAPI['createNode']>[0];
            }
            return options as unknown as Parameters<Scene3dAPI['createNode']>[0];
        })());
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Create a group node in the 3d scene.
     *
     * Synchronous variant of `createNode`.
     *
     * @returns Create a group node in the 3d scene.
     */
    createNodeSync(): Node3d;
    /**
     * Create a group node in the 3d scene.
     *
     * Synchronous variant of `createNode`.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns Create a group node in the 3d scene.
     */
    createNodeSync(layer: Layer | OsbLayer | string | null): Node3d;
    /**
     * Create a group node in the 3d scene.
     *
     * Synchronous variant of `createNode`.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns Create a group node in the 3d scene.
     */
    createNodeSync(layer: Layer | OsbLayer | string | null, name: string | null): Node3d;
    /**
     * Create a group node in the 3d scene.
     *
     * Synchronous variant of `createNode`.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns Create a group node in the 3d scene.
     */
    createNodeSync(options: Node3dCreateOptions): Node3d;
    /**
     * Create a group node in the 3d scene.
     *
     * Synchronous variant of `createNode`.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns Create a group node in the 3d scene.
     */
    createNodeSync(...args: unknown[]): Node3d {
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
                  throw new TypeError(`createNode: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Scene3d.createNode', Node3dCreateRequestToJSON((() => {
            const layerValue = (options as Node3dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node3dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<Scene3dAPI['createNode']>[0];
            }
            return options as unknown as Parameters<Scene3dAPI['createNode']>[0];
        })()), Node3dFromJSON);
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    async getCamera(): Promise<Camera2d | Camera3d>;
    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    async getCamera(index: number | null): Promise<Camera2d | Camera3d>;
    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param options The remaining options (`name`).
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    async getCamera(index: number | null, options?: Omit<SceneCameraLookupOptions, 'index'>): Promise<Camera2d | Camera3d>;
    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    async getCamera(options: SceneCameraLookupOptions): Promise<Camera2d | Camera3d>;
    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    async getCamera(...args: unknown[]): Promise<Camera2d | Camera3d> {
        const options: SceneCameraLookupOptions =
            args.length === 1 && isSceneCameraLookupOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SceneCameraLookupOptions)
            : args.length === 1
            ? ({ index: args[0] } as SceneCameraLookupOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as SceneCameraLookupOptions)
            : (() => {
                  throw new TypeError(`getCamera: unsupported arguments`);
              })();
        const value = await new Scene3dAPI(this.configuration).getCamera({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getCamera']>[0]) as { camera2d?: unknown; camera3d?: unknown };
        return value.camera2d != null
            ? (this.createValueClient('Camera2d', value.camera2d) as Camera2d)
            : (this.createValueClient('Camera3d', value.camera3d ?? {}) as Camera3d);
    }

    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * Synchronous variant of `getCamera`.
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    getCameraSync(): Camera2d | Camera3d;
    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * Synchronous variant of `getCamera`.
     *
     * @param index The camera index to look up.
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    getCameraSync(index: number | null): Camera2d | Camera3d;
    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * Synchronous variant of `getCamera`.
     *
     * @param index The camera index to look up.
     * @param options The remaining options (`name`).
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    getCameraSync(index: number | null, options?: Omit<SceneCameraLookupOptions, 'index'>): Camera2d | Camera3d;
    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * Synchronous variant of `getCamera`.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    getCameraSync(options: SceneCameraLookupOptions): Camera2d | Camera3d;
    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * Synchronous variant of `getCamera`.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    getCameraSync(...args: unknown[]): Camera2d | Camera3d {
        const options: SceneCameraLookupOptions =
            args.length === 1 && isSceneCameraLookupOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SceneCameraLookupOptions)
            : args.length === 1
            ? ({ index: args[0] } as SceneCameraLookupOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as SceneCameraLookupOptions)
            : (() => {
                  throw new TypeError(`getCamera: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Scene3d.getCamera', SceneCameraLookupRequestToJSON({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getCamera']>[0]), SceneCameraValueFromJSON) as { camera2d?: unknown; camera3d?: unknown };
        return value.camera2d != null
            ? (this.createValueClient('Camera2d', value.camera2d) as Camera2d)
            : (this.createValueClient('Camera3d', value.camera3d ?? {}) as Camera3d);
    }

    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    async getCamera2d(): Promise<Camera2d>;
    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    async getCamera2d(index: number | null): Promise<Camera2d>;
    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param options The remaining options (`name`).
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    async getCamera2d(index: number | null, options?: Omit<SceneCameraLookupOptions, 'index'>): Promise<Camera2d>;
    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    async getCamera2d(options: SceneCameraLookupOptions): Promise<Camera2d>;
    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    async getCamera2d(...args: unknown[]): Promise<Camera2d> {
        const options: SceneCameraLookupOptions =
            args.length === 1 && isSceneCameraLookupOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SceneCameraLookupOptions)
            : args.length === 1
            ? ({ index: args[0] } as SceneCameraLookupOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as SceneCameraLookupOptions)
            : (() => {
                  throw new TypeError(`getCamera2d: unsupported arguments`);
              })();
        const value = await new Scene3dAPI(this.configuration).getCamera2d({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getCamera2d']>[0]);
        return this.createValueClient('Camera2d', value) as Camera2d;
    }

    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * Synchronous variant of `getCamera2d`.
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    getCamera2dSync(): Camera2d;
    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * Synchronous variant of `getCamera2d`.
     *
     * @param index The camera index to look up.
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    getCamera2dSync(index: number | null): Camera2d;
    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * Synchronous variant of `getCamera2d`.
     *
     * @param index The camera index to look up.
     * @param options The remaining options (`name`).
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    getCamera2dSync(index: number | null, options?: Omit<SceneCameraLookupOptions, 'index'>): Camera2d;
    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * Synchronous variant of `getCamera2d`.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    getCamera2dSync(options: SceneCameraLookupOptions): Camera2d;
    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * Synchronous variant of `getCamera2d`.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    getCamera2dSync(...args: unknown[]): Camera2d {
        const options: SceneCameraLookupOptions =
            args.length === 1 && isSceneCameraLookupOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SceneCameraLookupOptions)
            : args.length === 1
            ? ({ index: args[0] } as SceneCameraLookupOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as SceneCameraLookupOptions)
            : (() => {
                  throw new TypeError(`getCamera2d: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Scene3d.getCamera2d', SceneCameraLookupRequestToJSON({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getCamera2d']>[0]), Camera2dFromJSON);
        return this.createValueClient('Camera2d', value) as Camera2d;
    }

    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    async getCamera3d(): Promise<Camera3d>;
    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    async getCamera3d(index: number | null): Promise<Camera3d>;
    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param options The remaining options (`name`).
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    async getCamera3d(index: number | null, options?: Omit<SceneCameraLookupOptions, 'index'>): Promise<Camera3d>;
    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    async getCamera3d(options: SceneCameraLookupOptions): Promise<Camera3d>;
    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    async getCamera3d(...args: unknown[]): Promise<Camera3d> {
        const options: SceneCameraLookupOptions =
            args.length === 1 && isSceneCameraLookupOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SceneCameraLookupOptions)
            : args.length === 1
            ? ({ index: args[0] } as SceneCameraLookupOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as SceneCameraLookupOptions)
            : (() => {
                  throw new TypeError(`getCamera3d: unsupported arguments`);
              })();
        const value = await new Scene3dAPI(this.configuration).getCamera3d({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getCamera3d']>[0]);
        return this.createValueClient('Camera3d', value) as Camera3d;
    }

    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * Synchronous variant of `getCamera3d`.
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    getCamera3dSync(): Camera3d;
    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * Synchronous variant of `getCamera3d`.
     *
     * @param index The camera index to look up.
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    getCamera3dSync(index: number | null): Camera3d;
    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * Synchronous variant of `getCamera3d`.
     *
     * @param index The camera index to look up.
     * @param options The remaining options (`name`).
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    getCamera3dSync(index: number | null, options?: Omit<SceneCameraLookupOptions, 'index'>): Camera3d;
    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * Synchronous variant of `getCamera3d`.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    getCamera3dSync(options: SceneCameraLookupOptions): Camera3d;
    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * Synchronous variant of `getCamera3d`.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    getCamera3dSync(...args: unknown[]): Camera3d {
        const options: SceneCameraLookupOptions =
            args.length === 1 && isSceneCameraLookupOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SceneCameraLookupOptions)
            : args.length === 1
            ? ({ index: args[0] } as SceneCameraLookupOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as SceneCameraLookupOptions)
            : (() => {
                  throw new TypeError(`getCamera3d: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Scene3d.getCamera3d', SceneCameraLookupRequestToJSON({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getCamera3d']>[0]), Camera3dFromJSON);
        return this.createValueClient('Camera3d', value) as Camera3d;
    }

    /**
     * Find a node in the 3d scene by index or name.
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    async getNode(): Promise<Node3d>;
    /**
     * Find a node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    async getNode(index: number | null): Promise<Node3d>;
    /**
     * Find a node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     * @param options The remaining options (`name`).
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    async getNode(index: number | null, options?: Omit<RuntimeObjectLookupOptions, 'index'>): Promise<Node3d>;
    /**
     * Find a node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    async getNode(options: RuntimeObjectLookupOptions): Promise<Node3d>;
    /**
     * Find a node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    async getNode(...args: unknown[]): Promise<Node3d> {
        const options: RuntimeObjectLookupOptions =
            args.length === 1 && isRuntimeObjectLookupOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as RuntimeObjectLookupOptions)
            : args.length === 1
            ? ({ index: args[0] } as RuntimeObjectLookupOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as RuntimeObjectLookupOptions)
            : (() => {
                  throw new TypeError(`getNode: unsupported arguments`);
              })();
        const value = await new Scene3dAPI(this.configuration).getNode({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getNode']>[0]);
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Find a node in the 3d scene by index or name.
     *
     * Synchronous variant of `getNode`.
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    getNodeSync(): Node3d;
    /**
     * Find a node in the 3d scene by index or name.
     *
     * Synchronous variant of `getNode`.
     *
     * @param index The object index to look up.
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    getNodeSync(index: number | null): Node3d;
    /**
     * Find a node in the 3d scene by index or name.
     *
     * Synchronous variant of `getNode`.
     *
     * @param index The object index to look up.
     * @param options The remaining options (`name`).
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    getNodeSync(index: number | null, options?: Omit<RuntimeObjectLookupOptions, 'index'>): Node3d;
    /**
     * Find a node in the 3d scene by index or name.
     *
     * Synchronous variant of `getNode`.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    getNodeSync(options: RuntimeObjectLookupOptions): Node3d;
    /**
     * Find a node in the 3d scene by index or name.
     *
     * Synchronous variant of `getNode`.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    getNodeSync(...args: unknown[]): Node3d {
        const options: RuntimeObjectLookupOptions =
            args.length === 1 && isRuntimeObjectLookupOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as RuntimeObjectLookupOptions)
            : args.length === 1
            ? ({ index: args[0] } as RuntimeObjectLookupOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), index: args[0] } as RuntimeObjectLookupOptions)
            : (() => {
                  throw new TypeError(`getNode: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Scene3d.getNode', RuntimeObjectLookupRequestToJSON({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getNode']>[0]), Node3dFromJSON);
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Return the 3d scene's identity, root, timeline and bake information.
     *
     * @returns Return the 3d scene's identity, root, timeline and bake information.
     */
    async info(): Promise<Scene3dInfo> {
        return new Scene3dAPI(this.configuration).info({ scene: this.value } as Parameters<Scene3dAPI['info']>[0]);
    }

    /**
     * Return the 3d scene's identity, root, timeline and bake information.
     *
     * Synchronous variant of `info`.
     *
     * @returns Return the 3d scene's identity, root, timeline and bake information.
     */
    infoSync(): Scene3dInfo {
        return syncBridgeCall(this.configuration, 'Scene3d.info', Scene3dRequestToJSON({ scene: this.value } as Parameters<Scene3dAPI['info']>[0]), Scene3dInfoFromJSON);
    }

    /**
     * Sample the 3d scene's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's opacity at a time.
     */
    async opacityAt(time: number): Promise<number>;
    /**
     * Sample the 3d scene's opacity at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's opacity at a time.
     */
    async opacityAt(options: Scene3dStateOptions): Promise<number>;
    /**
     * Sample the 3d scene's opacity at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's opacity at a time.
     */
    async opacityAt(...args: unknown[]): Promise<number> {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`opacityAt: unsupported arguments`);
              })();
        return (await new Scene3dAPI(this.configuration).opacityAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['opacityAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's opacity at a time.
     *
     * Synchronous variant of `opacityAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's opacity at a time.
     */
    opacityAtSync(time: number): number;
    /**
     * Sample the 3d scene's opacity at a time.
     *
     * Synchronous variant of `opacityAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's opacity at a time.
     */
    opacityAtSync(options: Scene3dStateOptions): number;
    /**
     * Sample the 3d scene's opacity at a time.
     *
     * Synchronous variant of `opacityAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's opacity at a time.
     */
    opacityAtSync(...args: unknown[]): number {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`opacityAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Scene3d.opacityAt', Scene3dStateRequestToJSON({ ...options, scene: this.value } as Parameters<Scene3dAPI['opacityAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 3d scene's position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's position at a time.
     */
    async positionAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d scene's position at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's position at a time.
     */
    async positionAt(options: Scene3dStateOptions): Promise<Vector3>;
    /**
     * Sample the 3d scene's position at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's position at a time.
     */
    async positionAt(...args: unknown[]): Promise<Vector3> {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`positionAt: unsupported arguments`);
              })();
        return (await new Scene3dAPI(this.configuration).positionAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['positionAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's position at a time.
     *
     * Synchronous variant of `positionAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's position at a time.
     */
    positionAtSync(time: number): Vector3;
    /**
     * Sample the 3d scene's position at a time.
     *
     * Synchronous variant of `positionAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's position at a time.
     */
    positionAtSync(options: Scene3dStateOptions): Vector3;
    /**
     * Sample the 3d scene's position at a time.
     *
     * Synchronous variant of `positionAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's position at a time.
     */
    positionAtSync(...args: unknown[]): Vector3 {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`positionAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Scene3d.positionAt', Scene3dStateRequestToJSON({ ...options, scene: this.value } as Parameters<Scene3dAPI['positionAt']>[0]), Vector3ResultFromJSON)).value;
    }

    /**
     * Sample the 3d scene's rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's rotation at a time.
     */
    async rotationAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d scene's rotation at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's rotation at a time.
     */
    async rotationAt(options: Scene3dStateOptions): Promise<Vector3>;
    /**
     * Sample the 3d scene's rotation at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's rotation at a time.
     */
    async rotationAt(...args: unknown[]): Promise<Vector3> {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`rotationAt: unsupported arguments`);
              })();
        return (await new Scene3dAPI(this.configuration).rotationAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['rotationAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's rotation at a time.
     *
     * Synchronous variant of `rotationAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's rotation at a time.
     */
    rotationAtSync(time: number): Vector3;
    /**
     * Sample the 3d scene's rotation at a time.
     *
     * Synchronous variant of `rotationAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's rotation at a time.
     */
    rotationAtSync(options: Scene3dStateOptions): Vector3;
    /**
     * Sample the 3d scene's rotation at a time.
     *
     * Synchronous variant of `rotationAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's rotation at a time.
     */
    rotationAtSync(...args: unknown[]): Vector3 {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`rotationAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Scene3d.rotationAt', Scene3dStateRequestToJSON({ ...options, scene: this.value } as Parameters<Scene3dAPI['rotationAt']>[0]), Vector3ResultFromJSON)).value;
    }

    /**
     * Sample the 3d scene's scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's scale at a time.
     */
    async scaleAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d scene's scale at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's scale at a time.
     */
    async scaleAt(options: Scene3dStateOptions): Promise<Vector3>;
    /**
     * Sample the 3d scene's scale at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's scale at a time.
     */
    async scaleAt(...args: unknown[]): Promise<Vector3> {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`scaleAt: unsupported arguments`);
              })();
        return (await new Scene3dAPI(this.configuration).scaleAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['scaleAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's scale at a time.
     *
     * Synchronous variant of `scaleAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's scale at a time.
     */
    scaleAtSync(time: number): Vector3;
    /**
     * Sample the 3d scene's scale at a time.
     *
     * Synchronous variant of `scaleAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's scale at a time.
     */
    scaleAtSync(options: Scene3dStateOptions): Vector3;
    /**
     * Sample the 3d scene's scale at a time.
     *
     * Synchronous variant of `scaleAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's scale at a time.
     */
    scaleAtSync(...args: unknown[]): Vector3 {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`scaleAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Scene3d.scaleAt', Scene3dStateRequestToJSON({ ...options, scene: this.value } as Parameters<Scene3dAPI['scaleAt']>[0]), Vector3ResultFromJSON)).value;
    }

    /**
     * Sample the 3d scene's state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's state at a time.
     */
    async stateAt(time: number): Promise<Scene3dState>;
    /**
     * Sample the 3d scene's state at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's state at a time.
     */
    async stateAt(options: Scene3dStateOptions): Promise<Scene3dState>;
    /**
     * Sample the 3d scene's state at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's state at a time.
     */
    async stateAt(...args: unknown[]): Promise<Scene3dState> {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return new Scene3dAPI(this.configuration).stateAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['stateAt']>[0]);
    }

    /**
     * Sample the 3d scene's state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's state at a time.
     */
    stateAtSync(time: number): Scene3dState;
    /**
     * Sample the 3d scene's state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's state at a time.
     */
    stateAtSync(options: Scene3dStateOptions): Scene3dState;
    /**
     * Sample the 3d scene's state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's state at a time.
     */
    stateAtSync(...args: unknown[]): Scene3dState {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Scene3d.stateAt', Scene3dStateRequestToJSON({ ...options, scene: this.value } as Parameters<Scene3dAPI['stateAt']>[0]), Scene3dStateFromJSON);
    }

    /**
     * Sample the 3d scene's world color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world color at a time.
     */
    async worldColorAt(time: number): Promise<Color4>;
    /**
     * Sample the 3d scene's world color at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world color at a time.
     */
    async worldColorAt(options: Scene3dStateOptions): Promise<Color4>;
    /**
     * Sample the 3d scene's world color at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world color at a time.
     */
    async worldColorAt(...args: unknown[]): Promise<Color4> {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`worldColorAt: unsupported arguments`);
              })();
        return (await new Scene3dAPI(this.configuration).worldColorAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldColorAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's world color at a time.
     *
     * Synchronous variant of `worldColorAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world color at a time.
     */
    worldColorAtSync(time: number): Color4;
    /**
     * Sample the 3d scene's world color at a time.
     *
     * Synchronous variant of `worldColorAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world color at a time.
     */
    worldColorAtSync(options: Scene3dStateOptions): Color4;
    /**
     * Sample the 3d scene's world color at a time.
     *
     * Synchronous variant of `worldColorAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world color at a time.
     */
    worldColorAtSync(...args: unknown[]): Color4 {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`worldColorAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Scene3d.worldColorAt', Scene3dStateRequestToJSON({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldColorAt']>[0]), ColorResultFromJSON)).value;
    }

    /**
     * Sample the 3d scene's world opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world opacity at a time.
     */
    async worldOpacityAt(time: number): Promise<number>;
    /**
     * Sample the 3d scene's world opacity at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world opacity at a time.
     */
    async worldOpacityAt(options: Scene3dStateOptions): Promise<number>;
    /**
     * Sample the 3d scene's world opacity at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world opacity at a time.
     */
    async worldOpacityAt(...args: unknown[]): Promise<number> {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`worldOpacityAt: unsupported arguments`);
              })();
        return (await new Scene3dAPI(this.configuration).worldOpacityAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldOpacityAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's world opacity at a time.
     *
     * Synchronous variant of `worldOpacityAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world opacity at a time.
     */
    worldOpacityAtSync(time: number): number;
    /**
     * Sample the 3d scene's world opacity at a time.
     *
     * Synchronous variant of `worldOpacityAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world opacity at a time.
     */
    worldOpacityAtSync(options: Scene3dStateOptions): number;
    /**
     * Sample the 3d scene's world opacity at a time.
     *
     * Synchronous variant of `worldOpacityAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world opacity at a time.
     */
    worldOpacityAtSync(...args: unknown[]): number {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`worldOpacityAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Scene3d.worldOpacityAt', Scene3dStateRequestToJSON({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldOpacityAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 3d scene's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world position at a time.
     */
    async worldPositionAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d scene's world position at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world position at a time.
     */
    async worldPositionAt(options: Scene3dStateOptions): Promise<Vector3>;
    /**
     * Sample the 3d scene's world position at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world position at a time.
     */
    async worldPositionAt(...args: unknown[]): Promise<Vector3> {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`worldPositionAt: unsupported arguments`);
              })();
        return (await new Scene3dAPI(this.configuration).worldPositionAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldPositionAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's world position at a time.
     *
     * Synchronous variant of `worldPositionAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world position at a time.
     */
    worldPositionAtSync(time: number): Vector3;
    /**
     * Sample the 3d scene's world position at a time.
     *
     * Synchronous variant of `worldPositionAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world position at a time.
     */
    worldPositionAtSync(options: Scene3dStateOptions): Vector3;
    /**
     * Sample the 3d scene's world position at a time.
     *
     * Synchronous variant of `worldPositionAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world position at a time.
     */
    worldPositionAtSync(...args: unknown[]): Vector3 {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`worldPositionAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Scene3d.worldPositionAt', Scene3dStateRequestToJSON({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldPositionAt']>[0]), Vector3ResultFromJSON)).value;
    }

    /**
     * Sample the 3d scene's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world rotation at a time.
     */
    async worldRotationAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d scene's world rotation at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world rotation at a time.
     */
    async worldRotationAt(options: Scene3dStateOptions): Promise<Vector3>;
    /**
     * Sample the 3d scene's world rotation at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world rotation at a time.
     */
    async worldRotationAt(...args: unknown[]): Promise<Vector3> {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`worldRotationAt: unsupported arguments`);
              })();
        return (await new Scene3dAPI(this.configuration).worldRotationAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldRotationAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's world rotation at a time.
     *
     * Synchronous variant of `worldRotationAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world rotation at a time.
     */
    worldRotationAtSync(time: number): Vector3;
    /**
     * Sample the 3d scene's world rotation at a time.
     *
     * Synchronous variant of `worldRotationAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world rotation at a time.
     */
    worldRotationAtSync(options: Scene3dStateOptions): Vector3;
    /**
     * Sample the 3d scene's world rotation at a time.
     *
     * Synchronous variant of `worldRotationAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world rotation at a time.
     */
    worldRotationAtSync(...args: unknown[]): Vector3 {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`worldRotationAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Scene3d.worldRotationAt', Scene3dStateRequestToJSON({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldRotationAt']>[0]), Vector3ResultFromJSON)).value;
    }

    /**
     * Sample the 3d scene's world scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world scale at a time.
     */
    async worldScaleAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d scene's world scale at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world scale at a time.
     */
    async worldScaleAt(options: Scene3dStateOptions): Promise<Vector3>;
    /**
     * Sample the 3d scene's world scale at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world scale at a time.
     */
    async worldScaleAt(...args: unknown[]): Promise<Vector3> {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`worldScaleAt: unsupported arguments`);
              })();
        return (await new Scene3dAPI(this.configuration).worldScaleAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldScaleAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's world scale at a time.
     *
     * Synchronous variant of `worldScaleAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world scale at a time.
     */
    worldScaleAtSync(time: number): Vector3;
    /**
     * Sample the 3d scene's world scale at a time.
     *
     * Synchronous variant of `worldScaleAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world scale at a time.
     */
    worldScaleAtSync(options: Scene3dStateOptions): Vector3;
    /**
     * Sample the 3d scene's world scale at a time.
     *
     * Synchronous variant of `worldScaleAt`.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world scale at a time.
     */
    worldScaleAtSync(...args: unknown[]): Vector3 {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`worldScaleAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Scene3d.worldScaleAt', Scene3dStateRequestToJSON({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldScaleAt']>[0]), Vector3ResultFromJSON)).value;
    }
}
