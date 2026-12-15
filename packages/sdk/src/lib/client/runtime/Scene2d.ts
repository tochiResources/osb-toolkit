import { Scene2dAPI } from '../../api/Scene2dAPI';
import type { Camera2dInput } from '../../models/Camera2dInput';
import type { Node2dInput } from '../../models/Node2dInput';
import type { OsbLayer } from '../../models/OsbLayer';
import type { OsbOrigin } from '../../models/OsbOrigin';
import type { Scene2dInput } from '../../models/Scene2dInput';
import type { Scene2dTimeRangeResult } from '../../models/Scene2dTimeRangeResult';
import type { Storyboard } from '../../models/Storyboard';
import type { Scene2dAddChildOptions, Scene2dCreateNodeOptions, Scene2dCreateSpriteOptions, Scene2dGenerateOptions, Scene2dTimeRangeOptions } from '../options';
import { isScene2dAddChildOptions, isScene2dCreateNodeOptions, isScene2dCreateSpriteOptions, isScene2dGenerateOptions, isScene2dTimeRangeOptions } from '../options';

/**
 * The osbClient `Scene2d` client.
 */
export class Scene2d {
    /**
     * Creates a new `Scene2d` client.
     */
    constructor(private readonly api: Scene2dAPI) {}

    /**
     * Returns whether `value` is a `Scene2d` instance.
     */
    static instanceOf(value: unknown): value is Scene2d {
        return value instanceof Scene2d;
    }

    /**
     * The updated scene
     *
     * @param child The node to append.
     * @param scene The scene to update.
     *
     * @returns The updated scene
     */
    async addChild(child: Node2dInput, scene: Scene2dInput): Promise<Scene2dInput>;
    /**
     * The updated scene
     *
     * @param options A `Scene2d.addChild` request: append a node to a scene's root.
     *
     * @returns The updated scene
     */
    async addChild(options: Scene2dAddChildOptions): Promise<Scene2dInput>;
    /**
     * The updated scene
     *
     * @param options A `Scene2d.addChild` request: append a node to a scene's root.
     *
     * @returns The updated scene
     */
    async addChild(optionsOrChild?: Scene2dAddChildOptions | Node2dInput, scene?: Scene2dInput): Promise<Scene2dInput> {
        const options: Scene2dAddChildOptions = isScene2dAddChildOptions(optionsOrChild)
            ? optionsOrChild
            : ({ child: optionsOrChild, scene: scene } as Scene2dAddChildOptions);
        return this.api.addChild(options);
    }

    /**
     * A new 2D camera value
     *
     * @returns A new 2D camera value
     */
    async createCamera(): Promise<Camera2dInput> {
        return this.api.createCamera();
    }

    /**
     * A new group node
     *
     * @returns A new group node
     */
    async createNode(): Promise<Node2dInput>;
    /**
     * A new group node
     *
     * @param layer The `layer` value.
     *
     * @returns A new group node
     */
    async createNode(layer: OsbLayer | null): Promise<Node2dInput>;
    /**
     * A new group node
     *
     * @param layer The `layer` value.
     * @param name A label for debugging.
     *
     * @returns A new group node
     */
    async createNode(layer: OsbLayer | null, name: string | null): Promise<Node2dInput>;
    /**
     * A new group node
     *
     * @param options A `Scene2d.createNode` request: an empty group node.
     *
     * @returns A new group node
     */
    async createNode(options: Scene2dCreateNodeOptions): Promise<Node2dInput>;
    /**
     * A new group node
     *
     * @param options A `Scene2d.createNode` request: an empty group node.
     *
     * @returns A new group node
     */
    async createNode(optionsOrLayer?: Scene2dCreateNodeOptions | OsbLayer | null, name?: string | null): Promise<Node2dInput> {
        const options: Scene2dCreateNodeOptions = isScene2dCreateNodeOptions(optionsOrLayer)
            ? optionsOrLayer
            : ({ layer: optionsOrLayer, name: name } as Scene2dCreateNodeOptions);
        return this.api.createNode(options);
    }

    /**
     * A new sprite node
     *
     * @param origin The sprite anchor origin.
     * @param texturePath The texture path (relative to the mapset).
     *
     * @returns A new sprite node
     */
    async createSprite(origin: OsbOrigin, texturePath: string): Promise<Node2dInput>;
    /**
     * A new sprite node
     *
     * @param origin The sprite anchor origin.
     * @param texturePath The texture path (relative to the mapset).
     * @param additive Whether the sprite composites additively.
     *
     * @returns A new sprite node
     */
    async createSprite(origin: OsbOrigin, texturePath: string, additive: boolean | null): Promise<Node2dInput>;
    /**
     * A new sprite node
     *
     * @param options A `Scene2d.createSprite` request: a sprite leaf.
     *
     * @returns A new sprite node
     */
    async createSprite(options: Scene2dCreateSpriteOptions): Promise<Node2dInput>;
    /**
     * A new sprite node
     *
     * @param options A `Scene2d.createSprite` request: a sprite leaf.
     *
     * @returns A new sprite node
     */
    async createSprite(optionsOrOrigin?: Scene2dCreateSpriteOptions | OsbOrigin, texturePath?: string, additive?: boolean | null): Promise<Node2dInput> {
        const options: Scene2dCreateSpriteOptions = isScene2dCreateSpriteOptions(optionsOrOrigin)
            ? optionsOrOrigin
            : ({ origin: optionsOrOrigin, texturePath: texturePath, additive: additive } as Scene2dCreateSpriteOptions);
        return this.api.createSprite(options);
    }

    /**
     * The baked 2D storyboard
     *
     * @param input The 2D scene.
     *
     * @returns The baked 2D storyboard
     */
    async generate(input: Scene2dInput): Promise<Storyboard>;
    /**
     * The baked 2D storyboard
     *
     * @param options A `Scene2d.generate` request: a plain 2D scene.
     *
     * @returns The baked 2D storyboard
     */
    async generate(options: Scene2dGenerateOptions): Promise<Storyboard>;
    /**
     * The baked 2D storyboard
     *
     * @param options A `Scene2d.generate` request: a plain 2D scene.
     *
     * @returns The baked 2D storyboard
     */
    async generate(optionsOrInput?: Scene2dGenerateOptions | Scene2dInput): Promise<Storyboard> {
        const options: Scene2dGenerateOptions = isScene2dGenerateOptions(optionsOrInput)
            ? optionsOrInput
            : ({ input: optionsOrInput } as Scene2dGenerateOptions);
        return this.api.generate(options);
    }

    /**
     * The scene's keyframed span
     *
     * @param scene The scene to inspect.
     *
     * @returns The scene's keyframed span
     */
    async timeRange(scene: Scene2dInput): Promise<Scene2dTimeRangeResult>;
    /**
     * The scene's keyframed span
     *
     * @param options A `Scene2d.timeRange` request: read a scene's keyframed span.
     *
     * @returns The scene's keyframed span
     */
    async timeRange(options: Scene2dTimeRangeOptions): Promise<Scene2dTimeRangeResult>;
    /**
     * The scene's keyframed span
     *
     * @param options A `Scene2d.timeRange` request: read a scene's keyframed span.
     *
     * @returns The scene's keyframed span
     */
    async timeRange(optionsOrScene?: Scene2dTimeRangeOptions | Scene2dInput): Promise<Scene2dTimeRangeResult> {
        const options: Scene2dTimeRangeOptions = isScene2dTimeRangeOptions(optionsOrScene)
            ? optionsOrScene
            : ({ scene: optionsOrScene } as Scene2dTimeRangeOptions);
        return this.api.timeRange(options);
    }
}
