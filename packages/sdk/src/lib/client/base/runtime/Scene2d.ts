import type { Configuration } from '../../../runtime';
import type { Scene2dAPI } from '../../../api/Scene2dAPI';
import type { ActiveItemResult } from '../../../models/ActiveItemResult';
import type { Camera2dInput } from '../../../models/Camera2dInput';
import type { Node2dInput } from '../../../models/Node2dInput';
import type { OsbLayer } from '../../../models/OsbLayer';
import type { Scene2dInput } from '../../../models/Scene2dInput';
import type { Scene2dTimeRangeResult } from '../../../models/Scene2dTimeRangeResult';
import type { Storyboard } from '../../../models/Storyboard';
import type { TimelineContextInput } from '../../../models/TimelineContextInput';
import type { Scene2dActiveCameraOptions, Scene2dAddCameraOptions, Scene2dAddChildOptions, Scene2dAddTimelineOptions, Scene2dCreateNodeOptions, Scene2dGenerateOptions, Scene2dTimeRangeOptions } from '../../options';
import { isScene2dActiveCameraOptions, isScene2dAddCameraOptions, isScene2dAddChildOptions, isScene2dAddTimelineOptions, isScene2dCreateNodeOptions, isScene2dGenerateOptions, isScene2dTimeRangeOptions } from '../../options';

/**
 * The stateless osbClient `Scene2d` base client.
 */
export class Scene2d {
    /** The stateless native bridge configuration resolved by the `Scene2d` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Scene2d` must be bound to a stateless native bridge.');
    }

    /** The generated `Scene2d` API client bound to the stateless native bridge. */
    protected static get api(): Scene2dAPI {
        throw new Error('osbClient `Scene2d` must be bound to a stateless native bridge.');
    }

    /**
     * Select a 2D scene's active camera: the active-command camera with the largest index.
     *
     * @param scene The scene to inspect.
     *
     * @returns The active 2D scene camera selection
     */
    static async activeCamera(scene: Scene2dInput): Promise<ActiveItemResult>;
    /**
     * Select a 2D scene's active camera: the active-command camera with the largest index.
     *
     * @param scene The scene to inspect.
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @returns The active 2D scene camera selection
     */
    static async activeCamera(scene: Scene2dInput, time: number | null): Promise<ActiveItemResult>;
    /**
     * Select a 2D scene's active camera: the active-command camera with the largest index.
     *
     * @param options Wire request for `Scene2d.activeCamera` with its payload fields.
     *
     * @returns The active 2D scene camera selection
     */
    static async activeCamera(options: Scene2dActiveCameraOptions): Promise<ActiveItemResult>;
    /**
     * Select a 2D scene's active camera: the active-command camera with the largest index.
     *
     * @param options Wire request for `Scene2d.activeCamera` with its payload fields.
     *
     * @returns The active 2D scene camera selection
     */
    static async activeCamera(optionsOrScene?: Scene2dActiveCameraOptions | Scene2dInput, time?: number | null): Promise<ActiveItemResult> {
        const options: Scene2dActiveCameraOptions = isScene2dActiveCameraOptions(optionsOrScene)
            ? optionsOrScene
            : ({ scene: optionsOrScene, time: time } as Scene2dActiveCameraOptions);
        return this.api.activeCamera(options);
    }

    /**
     * Add a 2D camera node to a scene and return the updated scene.
     *
     * @param camera The camera to add.
     * @param scene The scene to update.
     *
     * @returns The scene with the camera added
     */
    static async addCamera(camera: Camera2dInput, scene: Scene2dInput): Promise<Scene2dInput>;
    /**
     * Add a 2D camera node to a scene and return the updated scene.
     *
     * @param options Wire request for `Scene2d.addCamera` with its payload fields.
     *
     * @returns The scene with the camera added
     */
    static async addCamera(options: Scene2dAddCameraOptions): Promise<Scene2dInput>;
    /**
     * Add a 2D camera node to a scene and return the updated scene.
     *
     * @param options Wire request for `Scene2d.addCamera` with its payload fields.
     *
     * @returns The scene with the camera added
     */
    static async addCamera(optionsOrCamera?: Scene2dAddCameraOptions | Camera2dInput, scene?: Scene2dInput): Promise<Scene2dInput> {
        const options: Scene2dAddCameraOptions = isScene2dAddCameraOptions(optionsOrCamera)
            ? optionsOrCamera
            : ({ camera: optionsOrCamera, scene: scene } as Scene2dAddCameraOptions);
        return this.api.addCamera(options);
    }

    /**
     * Append a child node to a 2D scene and return the updated scene.
     *
     * @param child The node to append.
     * @param scene The scene to update.
     *
     * @returns The updated scene
     */
    static async addChild(child: Node2dInput, scene: Scene2dInput): Promise<Scene2dInput>;
    /**
     * Append a child node to a 2D scene and return the updated scene.
     *
     * @param options A `Scene2d.addChild` request: append a node to a scene's root.
     *
     * @returns The updated scene
     */
    static async addChild(options: Scene2dAddChildOptions): Promise<Scene2dInput>;
    /**
     * Append a child node to a 2D scene and return the updated scene.
     *
     * @param options A `Scene2d.addChild` request: append a node to a scene's root.
     *
     * @returns The updated scene
     */
    static async addChild(optionsOrChild?: Scene2dAddChildOptions | Node2dInput, scene?: Scene2dInput): Promise<Scene2dInput> {
        const options: Scene2dAddChildOptions = isScene2dAddChildOptions(optionsOrChild)
            ? optionsOrChild
            : ({ child: optionsOrChild, scene: scene } as Scene2dAddChildOptions);
        return this.api.addChild(options);
    }

    /**
     * Add a timeline context to a 2D scene and return the updated scene.
     *
     * @param scene The scene to update.
     * @param timeline The timeline to add.
     *
     * @returns The scene with the timeline added
     */
    static async addTimeline(scene: Scene2dInput, timeline: TimelineContextInput): Promise<Scene2dInput>;
    /**
     * Add a timeline context to a 2D scene and return the updated scene.
     *
     * @param options Wire request for `Scene2d.addTimeline` with its payload fields.
     *
     * @returns The scene with the timeline added
     */
    static async addTimeline(options: Scene2dAddTimelineOptions): Promise<Scene2dInput>;
    /**
     * Add a timeline context to a 2D scene and return the updated scene.
     *
     * @param options Wire request for `Scene2d.addTimeline` with its payload fields.
     *
     * @returns The scene with the timeline added
     */
    static async addTimeline(optionsOrScene?: Scene2dAddTimelineOptions | Scene2dInput, timeline?: TimelineContextInput): Promise<Scene2dInput> {
        const options: Scene2dAddTimelineOptions = isScene2dAddTimelineOptions(optionsOrScene)
            ? optionsOrScene
            : ({ scene: optionsOrScene, timeline: timeline } as Scene2dAddTimelineOptions);
        return this.api.addTimeline(options);
    }

    /**
     * Create an empty 2D camera value for a 2D scene.
     *
     * @returns A new 2D camera value
     */
    static async createCamera(): Promise<Camera2dInput> {
        return this.api.createCamera();
    }

    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @returns A new group node
     */
    static async createNode(): Promise<Node2dInput>;
    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @param layer The osu! layer this node writes to.
     *
     * @returns A new group node
     */
    static async createNode(layer: OsbLayer | null): Promise<Node2dInput>;
    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @param layer The osu! layer this node writes to.
     * @param name A label for debugging.
     *
     * @returns A new group node
     */
    static async createNode(layer: OsbLayer | null, name: string | null): Promise<Node2dInput>;
    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @param options A `Scene2d.createNode` request: an empty group node.
     *
     * @returns A new group node
     */
    static async createNode(options: Scene2dCreateNodeOptions): Promise<Node2dInput>;
    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @param options A `Scene2d.createNode` request: an empty group node.
     *
     * @returns A new group node
     */
    static async createNode(optionsOrLayer?: Scene2dCreateNodeOptions | OsbLayer | null, name?: string | null): Promise<Node2dInput> {
        const options: Scene2dCreateNodeOptions = isScene2dCreateNodeOptions(optionsOrLayer)
            ? optionsOrLayer
            : ({ layer: optionsOrLayer, name: name } as Scene2dCreateNodeOptions);
        return this.api.createNode(options);
    }

    /**
     * Bake a 2D scene of animated nodes into a storyboard model.
     *
     * @param input The 2D scene.
     *
     * @returns The baked 2D storyboard
     */
    static async generate(input: Scene2dInput): Promise<Storyboard>;
    /**
     * Bake a 2D scene of animated nodes into a storyboard model.
     *
     * @param options A `Scene2d.generate` request: a plain 2D scene.
     *
     * @returns The baked 2D storyboard
     */
    static async generate(options: Scene2dGenerateOptions): Promise<Storyboard>;
    /**
     * Bake a 2D scene of animated nodes into a storyboard model.
     *
     * @param options A `Scene2d.generate` request: a plain 2D scene.
     *
     * @returns The baked 2D storyboard
     */
    static async generate(optionsOrInput?: Scene2dGenerateOptions | Scene2dInput): Promise<Storyboard> {
        const options: Scene2dGenerateOptions = isScene2dGenerateOptions(optionsOrInput)
            ? optionsOrInput
            : ({ input: optionsOrInput } as Scene2dGenerateOptions);
        return this.api.generate(options);
    }

    /**
     * Return the 2D scene's keyframed time span.
     *
     * @param scene The scene to inspect.
     *
     * @returns The scene's keyframed span
     */
    static async timeRange(scene: Scene2dInput): Promise<Scene2dTimeRangeResult>;
    /**
     * Return the 2D scene's keyframed time span.
     *
     * @param options A `Scene2d.timeRange` request: read a scene's keyframed span.
     *
     * @returns The scene's keyframed span
     */
    static async timeRange(options: Scene2dTimeRangeOptions): Promise<Scene2dTimeRangeResult>;
    /**
     * Return the 2D scene's keyframed time span.
     *
     * @param options A `Scene2d.timeRange` request: read a scene's keyframed span.
     *
     * @returns The scene's keyframed span
     */
    static async timeRange(optionsOrScene?: Scene2dTimeRangeOptions | Scene2dInput): Promise<Scene2dTimeRangeResult> {
        const options: Scene2dTimeRangeOptions = isScene2dTimeRangeOptions(optionsOrScene)
            ? optionsOrScene
            : ({ scene: optionsOrScene } as Scene2dTimeRangeOptions);
        return this.api.timeRange(options);
    }
}
