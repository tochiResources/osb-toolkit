import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import type { Layer } from '../../../runtime/storyboard/Layer';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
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
    addTimeline(timeline: TimelineContext): Scene3dRuntime;
    /**
     * Add a timeline context to a 3D scene and return the updated scene.
     *
     * @param options Wire request for `Scene3d.addTimeline` with its payload fields.
     *
     * @returns The scene with the timeline added
     */
    addTimeline(options: Scene3dAddTimelineOptions): Scene3dRuntime;
    /**
     * Add a timeline context to a 3D scene and return the updated scene.
     *
     * @param options Wire request for `Scene3d.addTimeline` with its payload fields.
     *
     * @returns The scene with the timeline added
     */
    addTimeline(...args: unknown[]): Scene3dRuntime {
        const options: Scene3dAddTimelineOptions =
            args.length === 1 && isScene3dAddTimelineOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as Scene3dAddTimelineOptions)
            : (() => {
                  throw new TypeError(`addTimeline: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).addTimeline({ ...options, scene: this.value } as Parameters<Scene3dAPI['addTimeline']>[0]));
        return this.createValueClient('Scene3d', value) as Scene3dRuntime;
    }

    /**
     * Sample the 3d scene's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's color at a time.
     */
    colorAt(time: number): Color4;
    /**
     * Sample the 3d scene's color at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's color at a time.
     */
    colorAt(options: Scene3dStateOptions): Color4;
    /**
     * Sample the 3d scene's color at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's color at a time.
     */
    colorAt(...args: unknown[]): Color4 {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`colorAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).colorAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['colorAt']>[0])).value;
    }

    /**
     * Set the 3d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 3d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configure(options: Scene3dConfigureOptions): Scene3dInfo {
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).configure({ ...options, scene: this.value } as Parameters<Scene3dAPI['configure']>[0]));
    }

    /**
     * Create a 2D camera value for the 3d scene.
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    createCamera2d(): Camera2d;
    /**
     * Create a 2D camera value for the 3d scene.
     *
     * @param index An optional camera selection index.
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    createCamera2d(index: number | null): Camera2d;
    /**
     * Create a 2D camera value for the 3d scene.
     *
     * @param index An optional camera selection index.
     * @param options The remaining options (`name`).
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    createCamera2d(index: number | null, options?: Omit<SceneCameraCreateOptions, 'index'>): Camera2d;
    /**
     * Create a 2D camera value for the 3d scene.
     *
     * @param options A 2D scene camera factory request.
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    createCamera2d(options: SceneCameraCreateOptions): Camera2d;
    /**
     * Create a 2D camera value for the 3d scene.
     *
     * @param options A 2D scene camera factory request.
     *
     * @returns Create a 2D camera value for the 3d scene.
     */
    createCamera2d(...args: unknown[]): Camera2d {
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
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).createCamera2d(options));
        return this.createValueClient('Camera2d', value) as Camera2d;
    }

    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    createCamera3d(): Camera3d;
    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @param index An optional camera selection index.
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    createCamera3d(index: number | null): Camera3d;
    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @param index An optional camera selection index.
     * @param options The remaining options (`kind`, `name`, `occlusion`).
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    createCamera3d(index: number | null, options?: Omit<SceneCamera3dCreateOptions, 'index'>): Camera3d;
    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @param options A 3D scene camera factory request.
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    createCamera3d(options: SceneCamera3dCreateOptions): Camera3d;
    /**
     * Create a 3D camera value for the 3d scene.
     *
     * @param options A 3D scene camera factory request.
     *
     * @returns Create a 3D camera value for the 3d scene.
     */
    createCamera3d(...args: unknown[]): Camera3d {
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
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).createCamera3d(options));
        return this.createValueClient('Camera3d', value) as Camera3d;
    }

    /**
     * Create a group node in the 3d scene.
     *
     * @returns Create a group node in the 3d scene.
     */
    createNode(): Node3d;
    /**
     * Create a group node in the 3d scene.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns Create a group node in the 3d scene.
     */
    createNode(layer: Layer | OsbLayer | string | null): Node3d;
    /**
     * Create a group node in the 3d scene.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns Create a group node in the 3d scene.
     */
    createNode(layer: Layer | OsbLayer | string | null, name: string | null): Node3d;
    /**
     * Create a group node in the 3d scene.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns Create a group node in the 3d scene.
     */
    createNode(options: Node3dCreateOptions): Node3d;
    /**
     * Create a group node in the 3d scene.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns Create a group node in the 3d scene.
     */
    createNode(...args: unknown[]): Node3d {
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
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).createNode((() => {
            const layerValue = (options as Node3dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node3dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<Scene3dAPI['createNode']>[0];
            }
            return options as unknown as Parameters<Scene3dAPI['createNode']>[0];
        })()));
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    getCamera(): Camera2d | Camera3d;
    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    getCamera(index: number | null): Camera2d | Camera3d;
    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param options The remaining options (`name`).
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    getCamera(index: number | null, options?: Omit<SceneCameraLookupOptions, 'index'>): Camera2d | Camera3d;
    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    getCamera(options: SceneCameraLookupOptions): Camera2d | Camera3d;
    /**
     * Find a camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a camera attached to the 3d scene by index or name.
     */
    getCamera(...args: unknown[]): Camera2d | Camera3d {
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
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).getCamera({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getCamera']>[0])) as { camera2d?: unknown; camera3d?: unknown };
        return value.camera2d != null
            ? (this.createValueClient('Camera2d', value.camera2d) as Camera2d)
            : (this.createValueClient('Camera3d', value.camera3d ?? {}) as Camera3d);
    }

    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    getCamera2d(): Camera2d;
    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    getCamera2d(index: number | null): Camera2d;
    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param options The remaining options (`name`).
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    getCamera2d(index: number | null, options?: Omit<SceneCameraLookupOptions, 'index'>): Camera2d;
    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    getCamera2d(options: SceneCameraLookupOptions): Camera2d;
    /**
     * Find a 2D camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 2D camera attached to the 3d scene by index or name.
     */
    getCamera2d(...args: unknown[]): Camera2d {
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
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).getCamera2d({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getCamera2d']>[0]));
        return this.createValueClient('Camera2d', value) as Camera2d;
    }

    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    getCamera3d(): Camera3d;
    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    getCamera3d(index: number | null): Camera3d;
    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * @param index The camera index to look up.
     * @param options The remaining options (`name`).
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    getCamera3d(index: number | null, options?: Omit<SceneCameraLookupOptions, 'index'>): Camera3d;
    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    getCamera3d(options: SceneCameraLookupOptions): Camera3d;
    /**
     * Find a 3D camera attached to the 3d scene by index or name.
     *
     * @param options A scene camera lookup request.
     *
     * @returns Find a 3D camera attached to the 3d scene by index or name.
     */
    getCamera3d(...args: unknown[]): Camera3d {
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
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).getCamera3d({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getCamera3d']>[0]));
        return this.createValueClient('Camera3d', value) as Camera3d;
    }

    /**
     * Find a node in the 3d scene by index or name.
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    getNode(): Node3d;
    /**
     * Find a node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    getNode(index: number | null): Node3d;
    /**
     * Find a node in the 3d scene by index or name.
     *
     * @param index The object index to look up.
     * @param options The remaining options (`name`).
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    getNode(index: number | null, options?: Omit<RuntimeObjectLookupOptions, 'index'>): Node3d;
    /**
     * Find a node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    getNode(options: RuntimeObjectLookupOptions): Node3d;
    /**
     * Find a node in the 3d scene by index or name.
     *
     * @param options A generic object lookup request against a scene or the generator runtime.
     *
     * @returns Find a node in the 3d scene by index or name.
     */
    getNode(...args: unknown[]): Node3d {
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
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).getNode({ ...options, scene3d: this.value } as Parameters<Scene3dAPI['getNode']>[0]));
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Return the 3d scene's identity, root, timeline and bake information.
     *
     * @returns Return the 3d scene's identity, root, timeline and bake information.
     */
    info(): Scene3dInfo {
        return new Scene3dAPI(this.configuration).info({ scene: this.value } as Parameters<Scene3dAPI['info']>[0]);
    }

    /**
     * Sample the 3d scene's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's opacity at a time.
     */
    opacityAt(time: number): number;
    /**
     * Sample the 3d scene's opacity at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's opacity at a time.
     */
    opacityAt(options: Scene3dStateOptions): number;
    /**
     * Sample the 3d scene's opacity at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's opacity at a time.
     */
    opacityAt(...args: unknown[]): number {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`opacityAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).opacityAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['opacityAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's position at a time.
     */
    positionAt(time: number): Vector3;
    /**
     * Sample the 3d scene's position at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's position at a time.
     */
    positionAt(options: Scene3dStateOptions): Vector3;
    /**
     * Sample the 3d scene's position at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's position at a time.
     */
    positionAt(...args: unknown[]): Vector3 {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`positionAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).positionAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['positionAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's rotation at a time.
     */
    rotationAt(time: number): Vector3;
    /**
     * Sample the 3d scene's rotation at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's rotation at a time.
     */
    rotationAt(options: Scene3dStateOptions): Vector3;
    /**
     * Sample the 3d scene's rotation at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's rotation at a time.
     */
    rotationAt(...args: unknown[]): Vector3 {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`rotationAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).rotationAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['rotationAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's scale at a time.
     */
    scaleAt(time: number): Vector3;
    /**
     * Sample the 3d scene's scale at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's scale at a time.
     */
    scaleAt(options: Scene3dStateOptions): Vector3;
    /**
     * Sample the 3d scene's scale at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's scale at a time.
     */
    scaleAt(...args: unknown[]): Vector3 {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`scaleAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).scaleAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['scaleAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's state at a time.
     */
    stateAt(time: number): Scene3dState;
    /**
     * Sample the 3d scene's state at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's state at a time.
     */
    stateAt(options: Scene3dStateOptions): Scene3dState;
    /**
     * Sample the 3d scene's state at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's state at a time.
     */
    stateAt(...args: unknown[]): Scene3dState {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).stateAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['stateAt']>[0]));
    }

    /**
     * Sample the 3d scene's world color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world color at a time.
     */
    worldColorAt(time: number): Color4;
    /**
     * Sample the 3d scene's world color at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world color at a time.
     */
    worldColorAt(options: Scene3dStateOptions): Color4;
    /**
     * Sample the 3d scene's world color at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world color at a time.
     */
    worldColorAt(...args: unknown[]): Color4 {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`worldColorAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).worldColorAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldColorAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's world opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world opacity at a time.
     */
    worldOpacityAt(time: number): number;
    /**
     * Sample the 3d scene's world opacity at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world opacity at a time.
     */
    worldOpacityAt(options: Scene3dStateOptions): number;
    /**
     * Sample the 3d scene's world opacity at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world opacity at a time.
     */
    worldOpacityAt(...args: unknown[]): number {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`worldOpacityAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).worldOpacityAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldOpacityAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world position at a time.
     */
    worldPositionAt(time: number): Vector3;
    /**
     * Sample the 3d scene's world position at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world position at a time.
     */
    worldPositionAt(options: Scene3dStateOptions): Vector3;
    /**
     * Sample the 3d scene's world position at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world position at a time.
     */
    worldPositionAt(...args: unknown[]): Vector3 {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`worldPositionAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).worldPositionAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldPositionAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world rotation at a time.
     */
    worldRotationAt(time: number): Vector3;
    /**
     * Sample the 3d scene's world rotation at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world rotation at a time.
     */
    worldRotationAt(options: Scene3dStateOptions): Vector3;
    /**
     * Sample the 3d scene's world rotation at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world rotation at a time.
     */
    worldRotationAt(...args: unknown[]): Vector3 {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`worldRotationAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).worldRotationAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldRotationAt']>[0])).value;
    }

    /**
     * Sample the 3d scene's world scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d scene's world scale at a time.
     */
    worldScaleAt(time: number): Vector3;
    /**
     * Sample the 3d scene's world scale at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world scale at a time.
     */
    worldScaleAt(options: Scene3dStateOptions): Vector3;
    /**
     * Sample the 3d scene's world scale at a time.
     *
     * @param options A 3D scene sampling request.
     *
     * @returns Sample the 3d scene's world scale at a time.
     */
    worldScaleAt(...args: unknown[]): Vector3 {
        const options: Scene3dStateOptions =
            args.length === 1 && isScene3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Scene3dStateOptions)
            : (() => {
                  throw new TypeError(`worldScaleAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Scene3dAPI(this.configuration).worldScaleAt({ ...options, scene: this.value } as Parameters<Scene3dAPI['worldScaleAt']>[0])).value;
    }
}
