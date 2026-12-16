import type { Configuration } from '../../../../runtime';
import type { Layer } from '../../../runtime/storyboard/Layer';
import { Scene3dAPI } from '../../../../api/scene/Scene3dAPI';
import type { BakedStoryboard } from '../../../../models/scene/BakedStoryboard';
import type { Node3d } from '../../../../models/scene/Node3d';
import type { Node3dChild } from '../../../../models/scene/Node3dChild';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { Scene3d as Scene3dModel } from '../../../../models/scene/Scene3d';
import type { Scene3dTimeRangeResult } from '../../../../models/api/scene/Scene3dTimeRangeResult';
import type { TimelineContext } from '../../../../models/timeline/TimelineContext';
import type { Line3dCreateOptions, Mesh3dCreateOptions, Node3dCreateOptions, Scene3dAddChildOptions, Scene3dAddChildrenOptions, Scene3dAddTimelineOptions, Scene3dGenerateOptions, Scene3dTimeRangeOptions, Sprite3dCreateOptions, Triangle3dCreateOptions } from '../../../options';
import { isLine3dCreateOptions, isMesh3dCreateOptions, isNode3dCreateOptions, isScene3dAddChildOptions, isScene3dAddChildrenOptions, isScene3dAddTimelineOptions, isScene3dGenerateOptions, isScene3dTimeRangeOptions, isSprite3dCreateOptions, isTriangle3dCreateOptions } from '../../../options';

/**
 * The stateless osbClient `Scene3d` base client.
 */
export abstract class Scene3d {
    /** The stateless native bridge configuration resolved by the `Scene3d` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Scene3d` must be bound to a stateless native bridge.');
    }

    /** The generated `Scene3d` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Scene3d` must be bound to a stateless native bridge.');
    }

    /**
     * Append a child node, storyboard sprite or sprite group to a 3D scene and convert it into a 3D node.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     * @param scene The scene to update.
     *
     * @returns The updated scene
     */
    static async addChild(child: Node3dChild, scene: Scene3dModel): Promise<Scene3dModel>;
    /**
     * Append a child node, storyboard sprite or sprite group to a 3D scene and convert it into a 3D node.
     *
     * @param options A `Scene3d.addChild` request: append a child node, sprite or group to a scene's root list.
     *
     * @returns The updated scene
     */
    static async addChild(options: Scene3dAddChildOptions): Promise<Scene3dModel>;
    /**
     * Append a child node, storyboard sprite or sprite group to a 3D scene and convert it into a 3D node.
     *
     * @param options A `Scene3d.addChild` request: append a child node, sprite or group to a scene's root list.
     *
     * @returns The updated scene
     */
    static async addChild(optionsOrChild?: Scene3dAddChildOptions | Node3dChild, scene?: Scene3dModel): Promise<Scene3dModel> {
        const options: Scene3dAddChildOptions = isScene3dAddChildOptions(optionsOrChild)
            ? optionsOrChild
            : ({ child: optionsOrChild, scene: scene } as Scene3dAddChildOptions);
        return new Scene3dAPI(this.configuration).addChild(options);
    }

    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 3D scene in one call.
     *
     * @param children The child nodes, storyboard sprites and storyboard layers/groups to append.
     * @param scene The scene to update.
     *
     * @returns The updated scene with all children appended
     */
    static async addChildren(children: Node3dChild[], scene: Scene3dModel): Promise<Scene3dModel>;
    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 3D scene in one call.
     *
     * @param options A `Scene3d.addChildren` request: append several children to a scene's root list.
     *
     * @returns The updated scene with all children appended
     */
    static async addChildren(options: Scene3dAddChildrenOptions): Promise<Scene3dModel>;
    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 3D scene in one call.
     *
     * @param options A `Scene3d.addChildren` request: append several children to a scene's root list.
     *
     * @returns The updated scene with all children appended
     */
    static async addChildren(optionsOrChildren?: Scene3dAddChildrenOptions | Node3dChild[], scene?: Scene3dModel): Promise<Scene3dModel> {
        const options: Scene3dAddChildrenOptions = isScene3dAddChildrenOptions(optionsOrChildren)
            ? optionsOrChildren
            : ({ children: optionsOrChildren, scene: scene } as Scene3dAddChildrenOptions);
        return new Scene3dAPI(this.configuration).addChildren(options);
    }

    /**
     * Add a timeline context to a 3D scene and return the updated scene.
     *
     * @param scene The scene to update.
     * @param timeline The timeline to add.
     *
     * @returns The scene with the timeline added
     */
    static async addTimeline(scene: Scene3dModel, timeline: TimelineContext): Promise<Scene3dModel>;
    /**
     * Add a timeline context to a 3D scene and return the updated scene.
     *
     * @param options Wire request for `Scene3d.addTimeline` with its payload fields.
     *
     * @returns The scene with the timeline added
     */
    static async addTimeline(options: Scene3dAddTimelineOptions): Promise<Scene3dModel>;
    /**
     * Add a timeline context to a 3D scene and return the updated scene.
     *
     * @param options Wire request for `Scene3d.addTimeline` with its payload fields.
     *
     * @returns The scene with the timeline added
     */
    static async addTimeline(optionsOrScene?: Scene3dAddTimelineOptions | Scene3dModel, timeline?: TimelineContext): Promise<Scene3dModel> {
        const options: Scene3dAddTimelineOptions = isScene3dAddTimelineOptions(optionsOrScene)
            ? optionsOrScene
            : ({ scene: optionsOrScene, timeline: timeline } as Scene3dAddTimelineOptions);
        return new Scene3dAPI(this.configuration).addTimeline(options);
    }

    /**
     * Create a 3D line node for a scene with optional thickness and bitmap size.
     *
     * @param texturePath The line texture path.
     *
     * @returns A new 3D line node
     */
    static async createLine(texturePath: string): Promise<Node3d>;
    /**
     * Create a 3D line node for a scene with optional thickness and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 3D line node
     */
    static async createLine(texturePath: string, bitmapSize: number[] | null): Promise<Node3d>;
    /**
     * Create a 3D line node for a scene with optional thickness and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional line node name for generator lookups.
     *
     * @returns A new 3D line node
     */
    static async createLine(texturePath: string, bitmapSize: number[] | null, name: string | null): Promise<Node3d>;
    /**
     * Create a 3D line node for a scene with optional thickness and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional line node name for generator lookups.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @returns A new 3D line node
     */
    static async createLine(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Promise<Node3d>;
    /**
     * Create a 3D line node for a scene with optional thickness and bitmap size.
     *
     * @param options Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns A new 3D line node
     */
    static async createLine(options: Line3dCreateOptions): Promise<Node3d>;
    /**
     * Create a 3D line node for a scene with optional thickness and bitmap size.
     *
     * @param options Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns A new 3D line node
     */
    static async createLine(optionsOrTexturePath?: Line3dCreateOptions | string, bitmapSize?: number[] | null, name?: string | null, origin?: number | null): Promise<Node3d> {
        const options: Line3dCreateOptions = isLine3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, name: name, origin: origin } as Line3dCreateOptions);
        return new Scene3dAPI(this.configuration).createLine(options);
    }

    /**
     * Create a 3D mesh node for a scene with optional texture and bitmap size.
     *
     * @returns A new 3D mesh node
     */
    static async createMesh(): Promise<Node3d>;
    /**
     * Create a 3D mesh node for a scene with optional texture and bitmap size.
     *
     * @param name A label for debugging.
     *
     * @returns A new 3D mesh node
     */
    static async createMesh(name: string | null): Promise<Node3d>;
    /**
     * Create a 3D mesh node for a scene with optional texture and bitmap size.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @returns A new 3D mesh node
     */
    static async createMesh(options: Mesh3dCreateOptions): Promise<Node3d>;
    /**
     * Create a 3D mesh node for a scene with optional texture and bitmap size.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @returns A new 3D mesh node
     */
    static async createMesh(optionsOrName?: Mesh3dCreateOptions | string | null): Promise<Node3d> {
        const options: Mesh3dCreateOptions = isMesh3dCreateOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as Mesh3dCreateOptions);
        return new Scene3dAPI(this.configuration).createMesh(options);
    }

    /**
     * Create an empty 3D group node for a scene with optional layer and name.
     *
     * @returns A new 3D node
     */
    static async createNode(): Promise<Node3d>;
    /**
     * Create an empty 3D group node for a scene with optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns A new 3D node
     */
    static async createNode(layer: Layer | OsbLayer | string | null): Promise<Node3d>;
    /**
     * Create an empty 3D group node for a scene with optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns A new 3D node
     */
    static async createNode(layer: Layer | OsbLayer | string | null, name: string | null): Promise<Node3d>;
    /**
     * Create an empty 3D group node for a scene with optional layer and name.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns A new 3D node
     */
    static async createNode(options: Node3dCreateOptions): Promise<Node3d>;
    /**
     * Create an empty 3D group node for a scene with optional layer and name.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns A new 3D node
     */
    static async createNode(optionsOrLayer?: Node3dCreateOptions | Layer | OsbLayer | string | null, name?: string | null): Promise<Node3d> {
        const options: Node3dCreateOptions = isNode3dCreateOptions(optionsOrLayer)
            ? optionsOrLayer
            : ({ layer: optionsOrLayer, name: name } as Node3dCreateOptions);
        return new Scene3dAPI(this.configuration).createNode((() => {
            const layerValue = (options as Node3dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node3dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<Scene3dAPI['createNode']>[0];
            }
            return options as unknown as Parameters<Scene3dAPI['createNode']>[0];
        })());
    }

    /**
     * Create a 3D sprite node value with a texture path, origin and optional name.
     *
     * @param texturePath The sprite texture path.
     *
     * @returns A new 3D sprite node
     */
    static async createSprite(texturePath: string): Promise<Node3d>;
    /**
     * Create a 3D sprite node value with a texture path, origin and optional name.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @returns A new 3D sprite node
     */
    static async createSprite(texturePath: string, additive: boolean | null): Promise<Node3d>;
    /**
     * Create a 3D sprite node value with a texture path, origin and optional name.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param name An optional sprite node name for generator lookups.
     *
     * @returns A new 3D sprite node
     */
    static async createSprite(texturePath: string, additive: boolean | null, name: string | null): Promise<Node3d>;
    /**
     * Create a 3D sprite node value with a texture path, origin and optional name.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 3D anchor origin id (`0..8`).
     *
     * @returns A new 3D sprite node
     */
    static async createSprite(texturePath: string, additive: boolean | null, name: string | null, origin: number | null): Promise<Node3d>;
    /**
     * Create a 3D sprite node value with a texture path, origin and optional name.
     *
     * @param options Create a 3D sprite node value.
     *
     * @returns A new 3D sprite node
     */
    static async createSprite(options: Sprite3dCreateOptions): Promise<Node3d>;
    /**
     * Create a 3D sprite node value with a texture path, origin and optional name.
     *
     * @param options Create a 3D sprite node value.
     *
     * @returns A new 3D sprite node
     */
    static async createSprite(optionsOrTexturePath?: Sprite3dCreateOptions | string, additive?: boolean | null, name?: string | null, origin?: number | null): Promise<Node3d> {
        const options: Sprite3dCreateOptions = isSprite3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, additive: additive, name: name, origin: origin } as Sprite3dCreateOptions);
        return new Scene3dAPI(this.configuration).createSprite(options);
    }

    /**
     * Create a 3D triangle node for a scene with a texture path and optional origin.
     *
     * @param texturePath The triangle texture path.
     *
     * @returns A new 3D triangle node
     */
    static async createTriangle(texturePath: string): Promise<Node3d>;
    /**
     * Create a 3D triangle node for a scene with a texture path and optional origin.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 3D triangle node
     */
    static async createTriangle(texturePath: string, bitmapSize: number[] | null): Promise<Node3d>;
    /**
     * Create a 3D triangle node for a scene with a texture path and optional origin.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional triangle node name for generator lookups.
     *
     * @returns A new 3D triangle node
     */
    static async createTriangle(texturePath: string, bitmapSize: number[] | null, name: string | null): Promise<Node3d>;
    /**
     * Create a 3D triangle node for a scene with a texture path and optional origin.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional triangle node name for generator lookups.
     * @param origin The triangle anchor origin id (`0..8`).
     *
     * @returns A new 3D triangle node
     */
    static async createTriangle(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Promise<Node3d>;
    /**
     * Create a 3D triangle node for a scene with a texture path and optional origin.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @returns A new 3D triangle node
     */
    static async createTriangle(options: Triangle3dCreateOptions): Promise<Node3d>;
    /**
     * Create a 3D triangle node for a scene with a texture path and optional origin.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @returns A new 3D triangle node
     */
    static async createTriangle(optionsOrTexturePath?: Triangle3dCreateOptions | string, bitmapSize?: number[] | null, name?: string | null, origin?: number | null): Promise<Node3d> {
        const options: Triangle3dCreateOptions = isTriangle3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, name: name, origin: origin } as Triangle3dCreateOptions);
        return new Scene3dAPI(this.configuration).createTriangle(options);
    }

    /**
     * Bake a 3D scene into a storyboard model through a default 3D camera with resolved command spans; use World.generate to render through a hosted world camera.
     *
     * @param input The 3D scene.
     *
     * @returns Baked command spans
     */
    static async generate(input: Scene3dModel): Promise<BakedStoryboard>;
    /**
     * Bake a 3D scene into a storyboard model through a default 3D camera with resolved command spans; use World.generate to render through a hosted world camera.
     *
     * @param options A `Scene3d.generate` request: a plain 3D scene.
     *
     * @returns Baked command spans
     */
    static async generate(options: Scene3dGenerateOptions): Promise<BakedStoryboard>;
    /**
     * Bake a 3D scene into a storyboard model through a default 3D camera with resolved command spans; use World.generate to render through a hosted world camera.
     *
     * @param options A `Scene3d.generate` request: a plain 3D scene.
     *
     * @returns Baked command spans
     */
    static async generate(optionsOrInput?: Scene3dGenerateOptions | Scene3dModel): Promise<BakedStoryboard> {
        const options: Scene3dGenerateOptions = isScene3dGenerateOptions(optionsOrInput)
            ? optionsOrInput
            : ({ input: optionsOrInput } as Scene3dGenerateOptions);
        return new Scene3dAPI(this.configuration).generate(options);
    }

    /**
     * Return the 3D scene's node and timeline keyframed time span.
     *
     * @param scene The scene to inspect.
     *
     * @returns The scene's keyframed span
     */
    static async timeRange(scene: Scene3dModel): Promise<Scene3dTimeRangeResult>;
    /**
     * Return the 3D scene's node and timeline keyframed time span.
     *
     * @param options A `Scene3d.timeRange` request: read a scene's keyframed span.
     *
     * @returns The scene's keyframed span
     */
    static async timeRange(options: Scene3dTimeRangeOptions): Promise<Scene3dTimeRangeResult>;
    /**
     * Return the 3D scene's node and timeline keyframed time span.
     *
     * @param options A `Scene3d.timeRange` request: read a scene's keyframed span.
     *
     * @returns The scene's keyframed span
     */
    static async timeRange(optionsOrScene?: Scene3dTimeRangeOptions | Scene3dModel): Promise<Scene3dTimeRangeResult> {
        const options: Scene3dTimeRangeOptions = isScene3dTimeRangeOptions(optionsOrScene)
            ? optionsOrScene
            : ({ scene: optionsOrScene } as Scene3dTimeRangeOptions);
        return new Scene3dAPI(this.configuration).timeRange(options);
    }
}
