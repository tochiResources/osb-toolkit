import { Scene3dAPI } from '../../api/Scene3dAPI';
import type { BakedStoryboard } from '../../models/BakedStoryboard';
import type { Camera3dInput } from '../../models/Camera3dInput';
import type { Camera3dKind } from '../../models/Camera3dKind';
import type { Node3dInput } from '../../models/Node3dInput';
import type { OsbLayer } from '../../models/OsbLayer';
import type { Scene3dInput } from '../../models/Scene3dInput';
import type { Scene3dTimeRangeResult } from '../../models/Scene3dTimeRangeResult';
import type { Camera3dCreateOptions, Line3dCreateOptions, Mesh3dCreateOptions, Node3dCreateOptions, Scene3dAddChildOptions, Scene3dCreateSpriteOptions, Scene3dGenerateOptions, Scene3dTimeRangeOptions, Triangle3dCreateOptions } from '../options';
import { isCamera3dCreateOptions, isLine3dCreateOptions, isMesh3dCreateOptions, isNode3dCreateOptions, isScene3dAddChildOptions, isScene3dCreateSpriteOptions, isScene3dGenerateOptions, isScene3dTimeRangeOptions, isTriangle3dCreateOptions } from '../options';

/**
 * The osbClient `Scene3d` client.
 */
export class Scene3d {
    /**
     * Creates a new `Scene3d` client.
     */
    constructor(private readonly api: Scene3dAPI) {}

    /**
     * Returns whether `value` is a `Scene3d` instance.
     */
    static instanceOf(value: unknown): value is Scene3d {
        return value instanceof Scene3d;
    }

    /**
     * Append a child node to a 3D scene and return the updated scene.
     *
     * @param child The node to append.
     * @param scene The scene to update.
     *
     * @returns The updated scene
     */
    async addChild(child: Node3dInput, scene: Scene3dInput): Promise<Scene3dInput>;
    /**
     * Append a child node to a 3D scene and return the updated scene.
     *
     * @param options A `Scene3d.addChild` request: append a node to a scene's root list.
     *
     * @returns The updated scene
     */
    async addChild(options: Scene3dAddChildOptions): Promise<Scene3dInput>;
    /**
     * Append a child node to a 3D scene and return the updated scene.
     *
     * @param options A `Scene3d.addChild` request: append a node to a scene's root list.
     *
     * @returns The updated scene
     */
    async addChild(optionsOrChild?: Scene3dAddChildOptions | Node3dInput, scene?: Scene3dInput): Promise<Scene3dInput> {
        const options: Scene3dAddChildOptions = isScene3dAddChildOptions(optionsOrChild)
            ? optionsOrChild
            : ({ child: optionsOrChild, scene: scene } as Scene3dAddChildOptions);
        return this.api.addChild(options);
    }

    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @returns A new 3D camera value
     */
    async createCamera(): Promise<Camera3dInput>;
    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @param kind The camera projection (default perspective).
     *
     * @returns A new 3D camera value
     */
    async createCamera(kind: Camera3dKind | null): Promise<Camera3dInput>;
    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @param options Create an empty 3D camera value of the requested kind.
     *
     * @returns A new 3D camera value
     */
    async createCamera(options: Camera3dCreateOptions): Promise<Camera3dInput>;
    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @param options Create an empty 3D camera value of the requested kind.
     *
     * @returns A new 3D camera value
     */
    async createCamera(optionsOrKind?: Camera3dCreateOptions | Camera3dKind | null): Promise<Camera3dInput> {
        const options: Camera3dCreateOptions = isCamera3dCreateOptions(optionsOrKind)
            ? optionsOrKind
            : ({ kind: optionsOrKind } as Camera3dCreateOptions);
        return this.api.createCamera(options);
    }

    /**
     * Create a 3D line node for a scene with optional thickness and bitmap size.
     *
     * @param texturePath The line texture path.
     *
     * @returns A new 3D line node
     */
    async createLine(texturePath: string): Promise<Node3dInput>;
    /**
     * Create a 3D line node for a scene with optional thickness and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 3D line node
     */
    async createLine(texturePath: string, bitmapSize: number[] | null): Promise<Node3dInput>;
    /**
     * Create a 3D line node for a scene with optional thickness and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @returns A new 3D line node
     */
    async createLine(texturePath: string, bitmapSize: number[] | null, origin: number | null): Promise<Node3dInput>;
    /**
     * Create a 3D line node for a scene with optional thickness and bitmap size.
     *
     * @param options Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns A new 3D line node
     */
    async createLine(options: Line3dCreateOptions): Promise<Node3dInput>;
    /**
     * Create a 3D line node for a scene with optional thickness and bitmap size.
     *
     * @param options Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns A new 3D line node
     */
    async createLine(optionsOrTexturePath?: Line3dCreateOptions | string, bitmapSize?: number[] | null, origin?: number | null): Promise<Node3dInput> {
        const options: Line3dCreateOptions = isLine3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, origin: origin } as Line3dCreateOptions);
        return this.api.createLine(options);
    }

    /**
     * Create a 3D mesh node for a scene with optional texture and bitmap size.
     *
     * @returns A new 3D mesh node
     */
    async createMesh(): Promise<Node3dInput>;
    /**
     * Create a 3D mesh node for a scene with optional texture and bitmap size.
     *
     * @param name A label for debugging.
     *
     * @returns A new 3D mesh node
     */
    async createMesh(name: string | null): Promise<Node3dInput>;
    /**
     * Create a 3D mesh node for a scene with optional texture and bitmap size.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @returns A new 3D mesh node
     */
    async createMesh(options: Mesh3dCreateOptions): Promise<Node3dInput>;
    /**
     * Create a 3D mesh node for a scene with optional texture and bitmap size.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @returns A new 3D mesh node
     */
    async createMesh(optionsOrName?: Mesh3dCreateOptions | string | null): Promise<Node3dInput> {
        const options: Mesh3dCreateOptions = isMesh3dCreateOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as Mesh3dCreateOptions);
        return this.api.createMesh(options);
    }

    /**
     * Create an empty 3D group node for a scene with optional layer and name.
     *
     * @returns A new 3D node
     */
    async createNode(): Promise<Node3dInput>;
    /**
     * Create an empty 3D group node for a scene with optional layer and name.
     *
     * @param layer The osu! layer this node writes to.
     *
     * @returns A new 3D node
     */
    async createNode(layer: OsbLayer | null): Promise<Node3dInput>;
    /**
     * Create an empty 3D group node for a scene with optional layer and name.
     *
     * @param layer The osu! layer this node writes to.
     * @param name A label for debugging.
     *
     * @returns A new 3D node
     */
    async createNode(layer: OsbLayer | null, name: string | null): Promise<Node3dInput>;
    /**
     * Create an empty 3D group node for a scene with optional layer and name.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns A new 3D node
     */
    async createNode(options: Node3dCreateOptions): Promise<Node3dInput>;
    /**
     * Create an empty 3D group node for a scene with optional layer and name.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns A new 3D node
     */
    async createNode(optionsOrLayer?: Node3dCreateOptions | OsbLayer | null, name?: string | null): Promise<Node3dInput> {
        const options: Node3dCreateOptions = isNode3dCreateOptions(optionsOrLayer)
            ? optionsOrLayer
            : ({ layer: optionsOrLayer, name: name } as Node3dCreateOptions);
        return this.api.createNode(options);
    }

    /**
     * Create a 3D sprite node for a scene with a texture path and optional origin.
     *
     * @param texturePath The sprite texture path.
     *
     * @returns A new 3D sprite node
     */
    async createSprite(texturePath: string): Promise<Node3dInput>;
    /**
     * Create a 3D sprite node for a scene with a texture path and optional origin.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @returns A new 3D sprite node
     */
    async createSprite(texturePath: string, additive: boolean | null): Promise<Node3dInput>;
    /**
     * Create a 3D sprite node for a scene with a texture path and optional origin.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param origin The sprite anchor origin id (`0..8`).
     *
     * @returns A new 3D sprite node
     */
    async createSprite(texturePath: string, additive: boolean | null, origin: number | null): Promise<Node3dInput>;
    /**
     * Create a 3D sprite node for a scene with a texture path and optional origin.
     *
     * @param options A `Scene3d.createSprite` request: a sprite node.
     *
     * @returns A new 3D sprite node
     */
    async createSprite(options: Scene3dCreateSpriteOptions): Promise<Node3dInput>;
    /**
     * Create a 3D sprite node for a scene with a texture path and optional origin.
     *
     * @param options A `Scene3d.createSprite` request: a sprite node.
     *
     * @returns A new 3D sprite node
     */
    async createSprite(optionsOrTexturePath?: Scene3dCreateSpriteOptions | string, additive?: boolean | null, origin?: number | null): Promise<Node3dInput> {
        const options: Scene3dCreateSpriteOptions = isScene3dCreateSpriteOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, additive: additive, origin: origin } as Scene3dCreateSpriteOptions);
        return this.api.createSprite(options);
    }

    /**
     * Create a 3D triangle node for a scene with a texture path and optional origin.
     *
     * @param texturePath The triangle texture path.
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(texturePath: string): Promise<Node3dInput>;
    /**
     * Create a 3D triangle node for a scene with a texture path and optional origin.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(texturePath: string, bitmapSize: number[] | null): Promise<Node3dInput>;
    /**
     * Create a 3D triangle node for a scene with a texture path and optional origin.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin id (`0..8`).
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(texturePath: string, bitmapSize: number[] | null, origin: number | null): Promise<Node3dInput>;
    /**
     * Create a 3D triangle node for a scene with a texture path and optional origin.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(options: Triangle3dCreateOptions): Promise<Node3dInput>;
    /**
     * Create a 3D triangle node for a scene with a texture path and optional origin.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @returns A new 3D triangle node
     */
    async createTriangle(optionsOrTexturePath?: Triangle3dCreateOptions | string, bitmapSize?: number[] | null, origin?: number | null): Promise<Node3dInput> {
        const options: Triangle3dCreateOptions = isTriangle3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, origin: origin } as Triangle3dCreateOptions);
        return this.api.createTriangle(options);
    }

    /**
     * Bake a 3D scene into a storyboard model with resolved command spans.
     *
     * @param input The 3D scene.
     *
     * @returns Baked command spans
     */
    async generate(input: Scene3dInput): Promise<BakedStoryboard>;
    /**
     * Bake a 3D scene into a storyboard model with resolved command spans.
     *
     * @param options A `Scene3d.generate` request: a plain 3D scene.
     *
     * @returns Baked command spans
     */
    async generate(options: Scene3dGenerateOptions): Promise<BakedStoryboard>;
    /**
     * Bake a 3D scene into a storyboard model with resolved command spans.
     *
     * @param options A `Scene3d.generate` request: a plain 3D scene.
     *
     * @returns Baked command spans
     */
    async generate(optionsOrInput?: Scene3dGenerateOptions | Scene3dInput): Promise<BakedStoryboard> {
        const options: Scene3dGenerateOptions = isScene3dGenerateOptions(optionsOrInput)
            ? optionsOrInput
            : ({ input: optionsOrInput } as Scene3dGenerateOptions);
        return this.api.generate(options);
    }

    /**
     * Return the 3D scene's keyframed time span.
     *
     * @param scene The scene to inspect.
     *
     * @returns The scene's keyframed span
     */
    async timeRange(scene: Scene3dInput): Promise<Scene3dTimeRangeResult>;
    /**
     * Return the 3D scene's keyframed time span.
     *
     * @param options A `Scene3d.timeRange` request: read a scene's keyframed span.
     *
     * @returns The scene's keyframed span
     */
    async timeRange(options: Scene3dTimeRangeOptions): Promise<Scene3dTimeRangeResult>;
    /**
     * Return the 3D scene's keyframed time span.
     *
     * @param options A `Scene3d.timeRange` request: read a scene's keyframed span.
     *
     * @returns The scene's keyframed span
     */
    async timeRange(optionsOrScene?: Scene3dTimeRangeOptions | Scene3dInput): Promise<Scene3dTimeRangeResult> {
        const options: Scene3dTimeRangeOptions = isScene3dTimeRangeOptions(optionsOrScene)
            ? optionsOrScene
            : ({ scene: optionsOrScene } as Scene3dTimeRangeOptions);
        return this.api.timeRange(options);
    }
}
