import type { Configuration } from '../../../runtime';
import type { Layer } from '../../runtime/Layer';
import type { Scene2dAPI } from '../../../api/Scene2dAPI';
import type { ActiveItemResult } from '../../../models/ActiveItemResult';
import type { Camera2d } from '../../../models/Camera2d';
import type { Node2d } from '../../../models/Node2d';
import type { OsbLayer } from '../../../models/OsbLayer';
import type { OsbOrigin } from '../../../models/OsbOrigin';
import type { Scene2d as Scene2dModel } from '../../../models/Scene2d';
import type { Scene2dTimeRangeResult } from '../../../models/Scene2dTimeRangeResult';
import type { Storyboard } from '../../../models/Storyboard';
import type { TimelineContext } from '../../../models/TimelineContext';
import type { Line2dCreateOptions, Mesh2dCreateOptions, Scene2dActiveCameraOptions, Scene2dAddCameraOptions, Scene2dAddChildOptions, Scene2dAddTimelineOptions, Scene2dCreateNodeOptions, Scene2dGenerateOptions, Scene2dTimeRangeOptions, Sprite2dCreateOptions, Triangle2dCreateOptions } from '../../options';
import { isLine2dCreateOptions, isMesh2dCreateOptions, isScene2dActiveCameraOptions, isScene2dAddCameraOptions, isScene2dAddChildOptions, isScene2dAddTimelineOptions, isScene2dCreateNodeOptions, isScene2dGenerateOptions, isScene2dTimeRangeOptions, isSprite2dCreateOptions, isTriangle2dCreateOptions } from '../../options';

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
    static async activeCamera(scene: Scene2dModel): Promise<ActiveItemResult>;
    /**
     * Select a 2D scene's active camera: the active-command camera with the largest index.
     *
     * @param scene The scene to inspect.
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @returns The active 2D scene camera selection
     */
    static async activeCamera(scene: Scene2dModel, time: number | null): Promise<ActiveItemResult>;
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
    static async activeCamera(optionsOrScene?: Scene2dActiveCameraOptions | Scene2dModel, time?: number | null): Promise<ActiveItemResult> {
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
    static async addCamera(camera: Camera2d, scene: Scene2dModel): Promise<Scene2dModel>;
    /**
     * Add a 2D camera node to a scene and return the updated scene.
     *
     * @param options Wire request for `Scene2d.addCamera` with its payload fields.
     *
     * @returns The scene with the camera added
     */
    static async addCamera(options: Scene2dAddCameraOptions): Promise<Scene2dModel>;
    /**
     * Add a 2D camera node to a scene and return the updated scene.
     *
     * @param options Wire request for `Scene2d.addCamera` with its payload fields.
     *
     * @returns The scene with the camera added
     */
    static async addCamera(optionsOrCamera?: Scene2dAddCameraOptions | Camera2d, scene?: Scene2dModel): Promise<Scene2dModel> {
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
    static async addChild(child: Node2d, scene: Scene2dModel): Promise<Scene2dModel>;
    /**
     * Append a child node to a 2D scene and return the updated scene.
     *
     * @param options A `Scene2d.addChild` request: append a node to a scene's root.
     *
     * @returns The updated scene
     */
    static async addChild(options: Scene2dAddChildOptions): Promise<Scene2dModel>;
    /**
     * Append a child node to a 2D scene and return the updated scene.
     *
     * @param options A `Scene2d.addChild` request: append a node to a scene's root.
     *
     * @returns The updated scene
     */
    static async addChild(optionsOrChild?: Scene2dAddChildOptions | Node2d, scene?: Scene2dModel): Promise<Scene2dModel> {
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
    static async addTimeline(scene: Scene2dModel, timeline: TimelineContext): Promise<Scene2dModel>;
    /**
     * Add a timeline context to a 2D scene and return the updated scene.
     *
     * @param options Wire request for `Scene2d.addTimeline` with its payload fields.
     *
     * @returns The scene with the timeline added
     */
    static async addTimeline(options: Scene2dAddTimelineOptions): Promise<Scene2dModel>;
    /**
     * Add a timeline context to a 2D scene and return the updated scene.
     *
     * @param options Wire request for `Scene2d.addTimeline` with its payload fields.
     *
     * @returns The scene with the timeline added
     */
    static async addTimeline(optionsOrScene?: Scene2dAddTimelineOptions | Scene2dModel, timeline?: TimelineContext): Promise<Scene2dModel> {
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
    static async createCamera(): Promise<Camera2d> {
        return this.api.createCamera();
    }

    /**
     * Create a 2D line node value referencing a line texture.
     *
     * @param texturePath The line texture path.
     *
     * @returns A new 2D line node
     */
    static async createLine(texturePath: string): Promise<Node2d>;
    /**
     * Create a 2D line node value referencing a line texture.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 2D line node
     */
    static async createLine(texturePath: string, bitmapSize: number[] | null): Promise<Node2d>;
    /**
     * Create a 2D line node value referencing a line texture.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     *
     * @returns A new 2D line node
     */
    static async createLine(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Promise<Node2d>;
    /**
     * Create a 2D line node value referencing a line texture.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     * @param name An optional line node name for generator lookups.
     *
     * @returns A new 2D line node
     */
    static async createLine(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null, name: string | null): Promise<Node2d>;
    /**
     * Create a 2D line node value referencing a line texture.
     *
     * @param options Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns A new 2D line node
     */
    static async createLine(options: Line2dCreateOptions): Promise<Node2d>;
    /**
     * Create a 2D line node value referencing a line texture.
     *
     * @param options Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns A new 2D line node
     */
    static async createLine(optionsOrTexturePath?: Line2dCreateOptions | string, bitmapSize?: number[] | null, origin?: OsbOrigin | null, name?: string | null): Promise<Node2d> {
        const options: Line2dCreateOptions = isLine2dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, origin: origin, name: name } as Line2dCreateOptions);
        return this.api.createLine(options);
    }

    /**
     * Create a 2D mesh node value with an optional texture, origin and bitmap size.
     *
     * @returns A new 2D mesh node
     */
    static async createMesh(): Promise<Node2d>;
    /**
     * Create a 2D mesh node value with an optional texture, origin and bitmap size.
     *
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 2D mesh node
     */
    static async createMesh(bitmapSize: number[] | null): Promise<Node2d>;
    /**
     * Create a 2D mesh node value with an optional texture, origin and bitmap size.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     *
     * @returns A new 2D mesh node
     */
    static async createMesh(bitmapSize: number[] | null, name: string | null): Promise<Node2d>;
    /**
     * Create a 2D mesh node value with an optional texture, origin and bitmap size.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     * @param origin The texture anchor origin.
     *
     * @returns A new 2D mesh node
     */
    static async createMesh(bitmapSize: number[] | null, name: string | null, origin: OsbOrigin | null): Promise<Node2d>;
    /**
     * Create a 2D mesh node value with an optional texture, origin and bitmap size.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     * @param origin The texture anchor origin.
     * @param texturePath The default texture path.
     *
     * @returns A new 2D mesh node
     */
    static async createMesh(bitmapSize: number[] | null, name: string | null, origin: OsbOrigin | null, texturePath: string | null): Promise<Node2d>;
    /**
     * Create a 2D mesh node value with an optional texture, origin and bitmap size.
     *
     * @param options Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @returns A new 2D mesh node
     */
    static async createMesh(options: Mesh2dCreateOptions): Promise<Node2d>;
    /**
     * Create a 2D mesh node value with an optional texture, origin and bitmap size.
     *
     * @param options Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @returns A new 2D mesh node
     */
    static async createMesh(optionsOrBitmapSize?: Mesh2dCreateOptions | number[] | null, name?: string | null, origin?: OsbOrigin | null, texturePath?: string | null): Promise<Node2d> {
        const options: Mesh2dCreateOptions = isMesh2dCreateOptions(optionsOrBitmapSize)
            ? optionsOrBitmapSize
            : ({ bitmapSize: optionsOrBitmapSize, name: name, origin: origin, texturePath: texturePath } as Mesh2dCreateOptions);
        return this.api.createMesh(options);
    }

    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @returns A new group node
     */
    static async createNode(): Promise<Node2d>;
    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns A new group node
     */
    static async createNode(layer: Layer | OsbLayer | string | null): Promise<Node2d>;
    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns A new group node
     */
    static async createNode(layer: Layer | OsbLayer | string | null, name: string | null): Promise<Node2d>;
    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @param options A `Scene2d.createNode` request: an empty group node.
     *
     * @returns A new group node
     */
    static async createNode(options: Scene2dCreateNodeOptions): Promise<Node2d>;
    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @param options A `Scene2d.createNode` request: an empty group node.
     *
     * @returns A new group node
     */
    static async createNode(optionsOrLayer?: Scene2dCreateNodeOptions | Layer | OsbLayer | string | null, name?: string | null): Promise<Node2d> {
        const options: Scene2dCreateNodeOptions = isScene2dCreateNodeOptions(optionsOrLayer)
            ? optionsOrLayer
            : ({ layer: optionsOrLayer, name: name } as Scene2dCreateNodeOptions);
        return this.api.createNode((() => {
            const layerValue = (options as Scene2dCreateNodeOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Scene2dCreateNodeOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<Scene2dAPI['createNode']>[0];
            }
            return options as unknown as Parameters<Scene2dAPI['createNode']>[0];
        })());
    }

    /**
     * Create a 2D sprite node value with a texture path, origin and optional name.
     *
     * @param texturePath The sprite texture path.
     *
     * @returns A new 2D sprite node
     */
    static async createSprite(texturePath: string): Promise<Node2d>;
    /**
     * Create a 2D sprite node value with a texture path, origin and optional name.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @returns A new 2D sprite node
     */
    static async createSprite(texturePath: string, additive: boolean | null): Promise<Node2d>;
    /**
     * Create a 2D sprite node value with a texture path, origin and optional name.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param name An optional sprite node name for generator lookups.
     *
     * @returns A new 2D sprite node
     */
    static async createSprite(texturePath: string, additive: boolean | null, name: string | null): Promise<Node2d>;
    /**
     * Create a 2D sprite node value with a texture path, origin and optional name.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 2D anchor origin.
     *
     * @returns A new 2D sprite node
     */
    static async createSprite(texturePath: string, additive: boolean | null, name: string | null, origin: OsbOrigin | null): Promise<Node2d>;
    /**
     * Create a 2D sprite node value with a texture path, origin and optional name.
     *
     * @param options Create a 2D sprite node value.
     *
     * @returns A new 2D sprite node
     */
    static async createSprite(options: Sprite2dCreateOptions): Promise<Node2d>;
    /**
     * Create a 2D sprite node value with a texture path, origin and optional name.
     *
     * @param options Create a 2D sprite node value.
     *
     * @returns A new 2D sprite node
     */
    static async createSprite(optionsOrTexturePath?: Sprite2dCreateOptions | string, additive?: boolean | null, name?: string | null, origin?: OsbOrigin | null): Promise<Node2d> {
        const options: Sprite2dCreateOptions = isSprite2dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, additive: additive, name: name, origin: origin } as Sprite2dCreateOptions);
        return this.api.createSprite(options);
    }

    /**
     * Create a 2D triangle node value referencing a triangle texture.
     *
     * @param texturePath The triangle texture path.
     *
     * @returns A new 2D triangle node
     */
    static async createTriangle(texturePath: string): Promise<Node2d>;
    /**
     * Create a 2D triangle node value referencing a triangle texture.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 2D triangle node
     */
    static async createTriangle(texturePath: string, bitmapSize: number[] | null): Promise<Node2d>;
    /**
     * Create a 2D triangle node value referencing a triangle texture.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     *
     * @returns A new 2D triangle node
     */
    static async createTriangle(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Promise<Node2d>;
    /**
     * Create a 2D triangle node value referencing a triangle texture.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     * @param name An optional triangle node name for generator lookups.
     *
     * @returns A new 2D triangle node
     */
    static async createTriangle(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null, name: string | null): Promise<Node2d>;
    /**
     * Create a 2D triangle node value referencing a triangle texture.
     *
     * @param options Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @returns A new 2D triangle node
     */
    static async createTriangle(options: Triangle2dCreateOptions): Promise<Node2d>;
    /**
     * Create a 2D triangle node value referencing a triangle texture.
     *
     * @param options Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @returns A new 2D triangle node
     */
    static async createTriangle(optionsOrTexturePath?: Triangle2dCreateOptions | string, bitmapSize?: number[] | null, origin?: OsbOrigin | null, name?: string | null): Promise<Node2d> {
        const options: Triangle2dCreateOptions = isTriangle2dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, origin: origin, name: name } as Triangle2dCreateOptions);
        return this.api.createTriangle(options);
    }

    /**
     * Bake a 2D scene of animated nodes into a storyboard model.
     *
     * @param input The 2D scene.
     *
     * @returns The baked 2D storyboard
     */
    static async generate(input: Scene2dModel): Promise<Storyboard>;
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
    static async generate(optionsOrInput?: Scene2dGenerateOptions | Scene2dModel): Promise<Storyboard> {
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
    static async timeRange(scene: Scene2dModel): Promise<Scene2dTimeRangeResult>;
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
    static async timeRange(optionsOrScene?: Scene2dTimeRangeOptions | Scene2dModel): Promise<Scene2dTimeRangeResult> {
        const options: Scene2dTimeRangeOptions = isScene2dTimeRangeOptions(optionsOrScene)
            ? optionsOrScene
            : ({ scene: optionsOrScene } as Scene2dTimeRangeOptions);
        return this.api.timeRange(options);
    }
}
