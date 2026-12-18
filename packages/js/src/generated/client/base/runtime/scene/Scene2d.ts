import type { Configuration } from '../../../../runtime';
import type { Layer } from '../../../runtime/storyboard/Layer';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Scene2dAPI } from '../../../../api/scene/Scene2dAPI';
import { StoryboardObjectScene2d as StoryboardObjectScene2dBase } from './StoryboardObjectScene2d';
import type { Camera3dKind } from '../../../../models/scene/Camera3dKind';
import type { Color4 } from '../../../../models/color/Color4';
import type { Object2d } from '../../../../models/storyboard/Object2d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { Scene2d as Scene2dModel } from '../../../../models/scene/Scene2d';
import type { Scene2dInfo } from '../../../../models/scene/Scene2dInfo';
import type { Scene2dState } from '../../../../models/scene/Scene2dState';
import type { TimelineContext } from '../../../../models/timeline/TimelineContext';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Camera2d } from '../../../runtime/scene/Camera2d';
import type { Camera3d } from '../../../runtime/scene/Camera3d';
import type { Node2d } from '../../../runtime/storyboard/Node2d';
import type { Scene2d as Scene2dRuntime } from '../../../runtime/scene/Scene2d';
import type { Node2dCreateOptions, RuntimeObjectLookupOptions, Scene2dAddTimelineOptions, Scene2dConfigureOptions, Scene2dStateOptions, SceneCamera3dCreateOptions, SceneCameraCreateOptions, SceneCameraLookupOptions } from '../../../options';
import { isNode2dCreateOptions, isRuntimeObjectLookupOptions, isScene2dAddTimelineOptions, isScene2dConfigureOptions, isScene2dStateOptions, isSceneCamera3dCreateOptions, isSceneCameraCreateOptions, isSceneCameraLookupOptions } from '../../../options';

/**
 * The abstract osbClient `Scene2d` base client.
 */
export abstract class Scene2d extends StoryboardObjectScene2dBase implements Disposable {
    /** Creates a new `Scene2d` base client. */
    constructor(
        configuration: Configuration,
        value: Scene2dModel
    ) {
        super(configuration, value as never);
    }

    declare readonly value: Scene2dModel & Object2d;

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
     * Add a timeline context to a 2D scene and return the updated scene.
     *
     * @param timeline The timeline to add.
     *
     * @returns The scene with the timeline added
     */
    async addTimeline(timeline: TimelineContext): Promise<Scene2dRuntime>;
    /**
     * Add a timeline context to a 2D scene and return the updated scene.
     *
     * @param options Wire request for `Scene2d.addTimeline` with its payload fields.
     *
     * @returns The scene with the timeline added
     */
    async addTimeline(options: Scene2dAddTimelineOptions): Promise<Scene2dRuntime>;
    /**
     * Add a timeline context to a 2D scene and return the updated scene.
     *
     * @param options Wire request for `Scene2d.addTimeline` with its payload fields.
     *
     * @returns The scene with the timeline added
     */
    async addTimeline(...args: unknown[]): Promise<Scene2dRuntime> {
        const options: Scene2dAddTimelineOptions =
            args.length === 1 && isScene2dAddTimelineOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as Scene2dAddTimelineOptions)
            : (() => {
                  throw new TypeError(`addTimeline: unsupported arguments`);
              })();
        const value = await new Scene2dAPI(this.configuration).addTimeline({ ...options, scene: this.value } as Parameters<Scene2dAPI['addTimeline']>[0]);
        return this.createValueClient('Scene2d', value) as Scene2dRuntime;
    }

    /**
     * Sample the 2d scene's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's color at a time.
     */
    async colorAt(time: number): Promise<Color4>;
    /**
     * Sample the 2d scene's color at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's color at a time.
     */
    async colorAt(options: Scene2dStateOptions): Promise<Color4>;
    /**
     * Sample the 2d scene's color at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's color at a time.
     */
    async colorAt(...args: unknown[]): Promise<Color4> {
        const options: Scene2dStateOptions =
            args.length === 1 && isScene2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene2dStateOptions)
            : (() => {
                  throw new TypeError(`colorAt: unsupported arguments`);
              })();
        return (await new Scene2dAPI(this.configuration).colorAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['colorAt']>[0])).value;
    }

    /**
     * Set the 2d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 2d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    async configure(options: Scene2dConfigureOptions): Promise<Scene2dInfo> {
        return new Scene2dAPI(this.configuration).configure({ ...options, scene: this.value } as Parameters<Scene2dAPI['configure']>[0]);
    }

    /**
     * Create a 2D camera value for the 2d scene.
     *
     * @returns Create a 2D camera value for the 2d scene.
     */
    async createCamera2d(): Promise<Camera2d>;
    /**
     * Create a 2D camera value for the 2d scene.
     *
     * @param index An optional camera selection index.
     *
     * @returns Create a 2D camera value for the 2d scene.
     */
    async createCamera2d(index: number | null): Promise<Camera2d>;
    /**
     * Create a 2D camera value for the 2d scene.
     *
     * @param index An optional camera selection index.
     * @param options The remaining options (`name`).
     *
     * @returns Create a 2D camera value for the 2d scene.
     */
    async createCamera2d(index: number | null, options?: Omit<SceneCameraCreateOptions, 'index'>): Promise<Camera2d>;
    /**
     * Create a 2D camera value for the 2d scene.
     *
     * @param options A 2D scene camera factory request.
     *
     * @returns Create a 2D camera value for the 2d scene.
     */
    async createCamera2d(options: SceneCameraCreateOptions): Promise<Camera2d>;
    /**
     * Create a 2D camera value for the 2d scene.
     *
     * @param options A 2D scene camera factory request.
     *
     * @returns Create a 2D camera value for the 2d scene.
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
        const value = await new Scene2dAPI(this.configuration).createCamera2d(options);
        return this.createValueClient('Camera2d', value) as Camera2d;
    }

    /**
     * Create a 3D camera value for the 2d scene.
     *
     * @returns Create a 3D camera value for the 2d scene.
     */
    async createCamera3d(): Promise<Camera3d>;
    /**
     * Create a 3D camera value for the 2d scene.
     *
     * @param index An optional camera selection index.
     *
     * @returns Create a 3D camera value for the 2d scene.
     */
    async createCamera3d(index: number | null): Promise<Camera3d>;
    /**
     * Create a 3D camera value for the 2d scene.
     *
     * @param index An optional camera selection index.
     * @param options The remaining options (`kind`, `name`).
     *
     * @returns Create a 3D camera value for the 2d scene.
     */
    async createCamera3d(index: number | null, options?: Omit<SceneCamera3dCreateOptions, 'index'>): Promise<Camera3d>;
    /**
     * Create a 3D camera value for the 2d scene.
     *
     * @param options A 3D scene camera factory request.
     *
     * @returns Create a 3D camera value for the 2d scene.
     */
    async createCamera3d(options: SceneCamera3dCreateOptions): Promise<Camera3d>;
    /**
     * Create a 3D camera value for the 2d scene.
     *
     * @param options A 3D scene camera factory request.
     *
     * @returns Create a 3D camera value for the 2d scene.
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
        const value = await new Scene2dAPI(this.configuration).createCamera3d(options);
        return this.createValueClient('Camera3d', value) as Camera3d;
    }

    /**
     * Create a group node in the 2d scene.
     *
     * @returns Create a group node in the 2d scene.
     */
    async createNode(): Promise<Node2d>;
    /**
     * Create a group node in the 2d scene.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns Create a group node in the 2d scene.
     */
    async createNode(layer: Layer | OsbLayer | string | null): Promise<Node2d>;
    /**
     * Create a group node in the 2d scene.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns Create a group node in the 2d scene.
     */
    async createNode(layer: Layer | OsbLayer | string | null, name: string | null): Promise<Node2d>;
    /**
     * Create a group node in the 2d scene.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns Create a group node in the 2d scene.
     */
    async createNode(options: Node2dCreateOptions): Promise<Node2d>;
    /**
     * Create a group node in the 2d scene.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns Create a group node in the 2d scene.
     */
    async createNode(...args: unknown[]): Promise<Node2d> {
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
                  throw new TypeError(`createNode: unsupported arguments`);
              })();
        const value = await new Scene2dAPI(this.configuration).createNode((() => {
            const layerValue = (options as Node2dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node2dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<Scene2dAPI['createNode']>[0];
            }
            return options as unknown as Parameters<Scene2dAPI['createNode']>[0];
        })());
        return this.createValueClient('Node2d', value) as Node2d;
    }

    /**
     * Find a camera attached to the 2d scene by index or name.
     *
     * @returns Find a camera attached to the 2d scene by index or name.
     */
    async getCamera(): Promise<Camera2d | Camera3d>;
    /**
     * Find a camera attached to the 2d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @returns Find a camera attached to the 2d scene by index or name.
     */
    async getCamera(index: number | null): Promise<Camera2d | Camera3d>;
    /**
     * Find a camera attached to the 2d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param options The remaining options (`name`).
     *
     * @returns Find a camera attached to the 2d scene by index or name.
     */
    async getCamera(index: number | null, options?: Omit<SceneCameraLookupOptions, 'index'>): Promise<Camera2d | Camera3d>;
    /**
     * Find a camera attached to the 2d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a camera attached to the 2d scene by index or name.
     */
    async getCamera(options: SceneCameraLookupOptions): Promise<Camera2d | Camera3d>;
    /**
     * Find a camera attached to the 2d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a camera attached to the 2d scene by index or name.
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
        const value = await new Scene2dAPI(this.configuration).getCamera({ ...options, scene: this.value } as Parameters<Scene2dAPI['getCamera']>[0]) as { camera2d?: unknown; camera3d?: unknown };
        return value.camera2d != null
            ? (this.createValueClient('Camera2d', value.camera2d) as Camera2d)
            : (this.createValueClient('Camera3d', value.camera3d ?? {}) as Camera3d);
    }

    /**
     * Find a 2D camera attached to the 2d scene by index or name.
     *
     * @returns Find a 2D camera attached to the 2d scene by index or name.
     */
    async getCamera2d(): Promise<Camera2d>;
    /**
     * Find a 2D camera attached to the 2d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @returns Find a 2D camera attached to the 2d scene by index or name.
     */
    async getCamera2d(index: number | null): Promise<Camera2d>;
    /**
     * Find a 2D camera attached to the 2d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param options The remaining options (`name`).
     *
     * @returns Find a 2D camera attached to the 2d scene by index or name.
     */
    async getCamera2d(index: number | null, options?: Omit<SceneCameraLookupOptions, 'index'>): Promise<Camera2d>;
    /**
     * Find a 2D camera attached to the 2d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 2D camera attached to the 2d scene by index or name.
     */
    async getCamera2d(options: SceneCameraLookupOptions): Promise<Camera2d>;
    /**
     * Find a 2D camera attached to the 2d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 2D camera attached to the 2d scene by index or name.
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
        const value = await new Scene2dAPI(this.configuration).getCamera2d({ ...options, scene: this.value } as Parameters<Scene2dAPI['getCamera2d']>[0]);
        return this.createValueClient('Camera2d', value) as Camera2d;
    }

    /**
     * Find a 3D camera attached to the 2d scene by index or name.
     *
     * @returns Find a 3D camera attached to the 2d scene by index or name.
     */
    async getCamera3d(): Promise<Camera3d>;
    /**
     * Find a 3D camera attached to the 2d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @returns Find a 3D camera attached to the 2d scene by index or name.
     */
    async getCamera3d(index: number | null): Promise<Camera3d>;
    /**
     * Find a 3D camera attached to the 2d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param options The remaining options (`name`).
     *
     * @returns Find a 3D camera attached to the 2d scene by index or name.
     */
    async getCamera3d(index: number | null, options?: Omit<SceneCameraLookupOptions, 'index'>): Promise<Camera3d>;
    /**
     * Find a 3D camera attached to the 2d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 3D camera attached to the 2d scene by index or name.
     */
    async getCamera3d(options: SceneCameraLookupOptions): Promise<Camera3d>;
    /**
     * Find a 3D camera attached to the 2d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 3D camera attached to the 2d scene by index or name.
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
        const value = await new Scene2dAPI(this.configuration).getCamera3d({ ...options, scene: this.value } as Parameters<Scene2dAPI['getCamera3d']>[0]);
        return this.createValueClient('Camera3d', value) as Camera3d;
    }

    /**
     * Find a node in the 2d scene by index or name.
     *
     * @returns Find a node in the 2d scene by index or name.
     */
    async getNode(): Promise<Node2d>;
    /**
     * Find a node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @returns Find a node in the 2d scene by index or name.
     */
    async getNode(index: number | null): Promise<Node2d>;
    /**
     * Find a node in the 2d scene by index or name.
     *
     * @param index The object index to look up.
     * @param options The remaining options (`name`).
     *
     * @returns Find a node in the 2d scene by index or name.
     */
    async getNode(index: number | null, options?: Omit<RuntimeObjectLookupOptions, 'index'>): Promise<Node2d>;
    /**
     * Find a node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a node in the 2d scene by index or name.
     */
    async getNode(options: RuntimeObjectLookupOptions): Promise<Node2d>;
    /**
     * Find a node in the 2d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a node in the 2d scene by index or name.
     */
    async getNode(...args: unknown[]): Promise<Node2d> {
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
        const value = await new Scene2dAPI(this.configuration).getNode({ ...options, scene: this.value } as Parameters<Scene2dAPI['getNode']>[0]);
        return this.createValueClient('Node2d', value) as Node2d;
    }

    /**
     * Return the 2d scene's identity, root, timeline and bake information.
     *
     * @returns Return the 2d scene's identity, root, timeline and bake information.
     */
    async info(): Promise<Scene2dInfo> {
        return new Scene2dAPI(this.configuration).info({ scene: this.value } as Parameters<Scene2dAPI['info']>[0]);
    }

    /**
     * Sample the 2d scene's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's opacity at a time.
     */
    async opacityAt(time: number): Promise<number>;
    /**
     * Sample the 2d scene's opacity at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's opacity at a time.
     */
    async opacityAt(options: Scene2dStateOptions): Promise<number>;
    /**
     * Sample the 2d scene's opacity at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's opacity at a time.
     */
    async opacityAt(...args: unknown[]): Promise<number> {
        const options: Scene2dStateOptions =
            args.length === 1 && isScene2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene2dStateOptions)
            : (() => {
                  throw new TypeError(`opacityAt: unsupported arguments`);
              })();
        return (await new Scene2dAPI(this.configuration).opacityAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['opacityAt']>[0])).value;
    }

    /**
     * Sample the 2d scene's position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's position at a time.
     */
    async positionAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2d scene's position at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's position at a time.
     */
    async positionAt(options: Scene2dStateOptions): Promise<Vector2>;
    /**
     * Sample the 2d scene's position at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's position at a time.
     */
    async positionAt(...args: unknown[]): Promise<Vector2> {
        const options: Scene2dStateOptions =
            args.length === 1 && isScene2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene2dStateOptions)
            : (() => {
                  throw new TypeError(`positionAt: unsupported arguments`);
              })();
        return (await new Scene2dAPI(this.configuration).positionAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['positionAt']>[0])).value;
    }

    /**
     * Sample the 2d scene's rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's rotation at a time.
     */
    async rotationAt(time: number): Promise<number>;
    /**
     * Sample the 2d scene's rotation at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's rotation at a time.
     */
    async rotationAt(options: Scene2dStateOptions): Promise<number>;
    /**
     * Sample the 2d scene's rotation at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's rotation at a time.
     */
    async rotationAt(...args: unknown[]): Promise<number> {
        const options: Scene2dStateOptions =
            args.length === 1 && isScene2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene2dStateOptions)
            : (() => {
                  throw new TypeError(`rotationAt: unsupported arguments`);
              })();
        return (await new Scene2dAPI(this.configuration).rotationAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['rotationAt']>[0])).value;
    }

    /**
     * Sample the 2d scene's scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's scale at a time.
     */
    async scaleAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2d scene's scale at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's scale at a time.
     */
    async scaleAt(options: Scene2dStateOptions): Promise<Vector2>;
    /**
     * Sample the 2d scene's scale at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's scale at a time.
     */
    async scaleAt(...args: unknown[]): Promise<Vector2> {
        const options: Scene2dStateOptions =
            args.length === 1 && isScene2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene2dStateOptions)
            : (() => {
                  throw new TypeError(`scaleAt: unsupported arguments`);
              })();
        return (await new Scene2dAPI(this.configuration).scaleAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['scaleAt']>[0])).value;
    }

    /**
     * Sample the 2d scene's state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's state at a time.
     */
    async stateAt(time: number): Promise<Scene2dState>;
    /**
     * Sample the 2d scene's state at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's state at a time.
     */
    async stateAt(options: Scene2dStateOptions): Promise<Scene2dState>;
    /**
     * Sample the 2d scene's state at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's state at a time.
     */
    async stateAt(...args: unknown[]): Promise<Scene2dState> {
        const options: Scene2dStateOptions =
            args.length === 1 && isScene2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return new Scene2dAPI(this.configuration).stateAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['stateAt']>[0]);
    }

    /**
     * Sample the 2d scene's world color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's world color at a time.
     */
    async worldColorAt(time: number): Promise<Color4>;
    /**
     * Sample the 2d scene's world color at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world color at a time.
     */
    async worldColorAt(options: Scene2dStateOptions): Promise<Color4>;
    /**
     * Sample the 2d scene's world color at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world color at a time.
     */
    async worldColorAt(...args: unknown[]): Promise<Color4> {
        const options: Scene2dStateOptions =
            args.length === 1 && isScene2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene2dStateOptions)
            : (() => {
                  throw new TypeError(`worldColorAt: unsupported arguments`);
              })();
        return (await new Scene2dAPI(this.configuration).worldColorAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['worldColorAt']>[0])).value;
    }

    /**
     * Sample the 2d scene's world opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's world opacity at a time.
     */
    async worldOpacityAt(time: number): Promise<number>;
    /**
     * Sample the 2d scene's world opacity at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world opacity at a time.
     */
    async worldOpacityAt(options: Scene2dStateOptions): Promise<number>;
    /**
     * Sample the 2d scene's world opacity at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world opacity at a time.
     */
    async worldOpacityAt(...args: unknown[]): Promise<number> {
        const options: Scene2dStateOptions =
            args.length === 1 && isScene2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene2dStateOptions)
            : (() => {
                  throw new TypeError(`worldOpacityAt: unsupported arguments`);
              })();
        return (await new Scene2dAPI(this.configuration).worldOpacityAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['worldOpacityAt']>[0])).value;
    }

    /**
     * Sample the 2d scene's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's world position at a time.
     */
    async worldPositionAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2d scene's world position at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world position at a time.
     */
    async worldPositionAt(options: Scene2dStateOptions): Promise<Vector2>;
    /**
     * Sample the 2d scene's world position at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world position at a time.
     */
    async worldPositionAt(...args: unknown[]): Promise<Vector2> {
        const options: Scene2dStateOptions =
            args.length === 1 && isScene2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene2dStateOptions)
            : (() => {
                  throw new TypeError(`worldPositionAt: unsupported arguments`);
              })();
        return (await new Scene2dAPI(this.configuration).worldPositionAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['worldPositionAt']>[0])).value;
    }

    /**
     * Sample the 2d scene's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's world rotation at a time.
     */
    async worldRotationAt(time: number): Promise<number>;
    /**
     * Sample the 2d scene's world rotation at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world rotation at a time.
     */
    async worldRotationAt(options: Scene2dStateOptions): Promise<number>;
    /**
     * Sample the 2d scene's world rotation at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world rotation at a time.
     */
    async worldRotationAt(...args: unknown[]): Promise<number> {
        const options: Scene2dStateOptions =
            args.length === 1 && isScene2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene2dStateOptions)
            : (() => {
                  throw new TypeError(`worldRotationAt: unsupported arguments`);
              })();
        return (await new Scene2dAPI(this.configuration).worldRotationAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['worldRotationAt']>[0])).value;
    }

    /**
     * Sample the 2d scene's world scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d scene's world scale at a time.
     */
    async worldScaleAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2d scene's world scale at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world scale at a time.
     */
    async worldScaleAt(options: Scene2dStateOptions): Promise<Vector2>;
    /**
     * Sample the 2d scene's world scale at a time.
     *
     * @param options A 2D scene sampling request.
     *
     * @returns Sample the 2d scene's world scale at a time.
     */
    async worldScaleAt(...args: unknown[]): Promise<Vector2> {
        const options: Scene2dStateOptions =
            args.length === 1 && isScene2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene2dStateOptions)
            : (() => {
                  throw new TypeError(`worldScaleAt: unsupported arguments`);
              })();
        return (await new Scene2dAPI(this.configuration).worldScaleAt({ ...options, scene: this.value } as Parameters<Scene2dAPI['worldScaleAt']>[0])).value;
    }
}
