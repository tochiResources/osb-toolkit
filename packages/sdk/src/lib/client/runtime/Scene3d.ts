import { Scene3dAPI } from '../../api/Scene3dAPI';
import type { BakedStoryboard } from '../../models/BakedStoryboard';
import type { Node3dInput } from '../../models/Node3dInput';
import type { Scene3dInput } from '../../models/Scene3dInput';
import type { Scene3dTimeRangeResult } from '../../models/Scene3dTimeRangeResult';
import type { Scene3dAddChildOptions, Scene3dCreateSpriteOptions, Scene3dGenerateOptions, Scene3dTimeRangeOptions } from '../options';
import { isScene3dAddChildOptions, isScene3dCreateSpriteOptions, isScene3dGenerateOptions, isScene3dTimeRangeOptions } from '../options';

/**
 * The clean `Scene3d` client.
 */
export class Scene3d {
    constructor(private readonly api: Scene3dAPI) {}

    static instanceOf(value: unknown): value is Scene3d {
        return value instanceof Scene3d;
    }

    /**
     * A `Scene3d.addChild` request: append a node to a scene's root list.
     *
     * @param child The node to append.
     * @param scene The scene to update.
     *
     * @returns The updated scene
     */
    async addChild(child: Node3dInput, scene: Scene3dInput): Promise<Scene3dInput>;
    /**
     * A `Scene3d.addChild` request: append a node to a scene's root list.
     *
     * @param options A `Scene3d.addChild` request: append a node to a scene's root list.
     *
     * @returns The updated scene
     */
    async addChild(options: Scene3dAddChildOptions): Promise<Scene3dInput>;
    async addChild(optionsOrChild?: Scene3dAddChildOptions | Node3dInput, scene?: Scene3dInput): Promise<Scene3dInput> {
        const options: Scene3dAddChildOptions = isScene3dAddChildOptions(optionsOrChild)
            ? optionsOrChild
            : ({ child: optionsOrChild, scene: scene } as Scene3dAddChildOptions);
        return this.api.addChild(options);
    }

    /**
     * Calls the Scene3d.createNode bridge operation.
     *
     * @returns A new 3D node
     */
    async createNode(): Promise<Node3dInput> {
        return this.api.createNode();
    }

    /**
     * A `Scene3d.createSprite` request: a sprite node.
     *
     * @param texturePath The sprite texture path.
     *
     * @returns A new 3D sprite node
     */
    async createSprite(texturePath: string): Promise<Node3dInput>;
    /**
     * A `Scene3d.createSprite` request: a sprite node.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @returns A new 3D sprite node
     */
    async createSprite(texturePath: string, additive: boolean | null): Promise<Node3dInput>;
    /**
     * A `Scene3d.createSprite` request: a sprite node.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param origin The sprite anchor origin id (`0..8`).
     *
     * @returns A new 3D sprite node
     */
    async createSprite(texturePath: string, additive: boolean | null, origin: number | null): Promise<Node3dInput>;
    /**
     * A `Scene3d.createSprite` request: a sprite node.
     *
     * @param options A `Scene3d.createSprite` request: a sprite node.
     *
     * @returns A new 3D sprite node
     */
    async createSprite(options: Scene3dCreateSpriteOptions): Promise<Node3dInput>;
    async createSprite(optionsOrTexturePath?: Scene3dCreateSpriteOptions | string, additive?: boolean | null, origin?: number | null): Promise<Node3dInput> {
        const options: Scene3dCreateSpriteOptions = isScene3dCreateSpriteOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, additive: additive, origin: origin } as Scene3dCreateSpriteOptions);
        return this.api.createSprite(options);
    }

    /**
     * A `Scene3d.generate` request: a plain 3D scene.
     *
     * @param input The 3D scene.
     *
     * @returns Baked command spans
     */
    async generate(input: Scene3dInput): Promise<BakedStoryboard>;
    /**
     * A `Scene3d.generate` request: a plain 3D scene.
     *
     * @param options A `Scene3d.generate` request: a plain 3D scene.
     *
     * @returns Baked command spans
     */
    async generate(options: Scene3dGenerateOptions): Promise<BakedStoryboard>;
    async generate(optionsOrInput?: Scene3dGenerateOptions | Scene3dInput): Promise<BakedStoryboard> {
        const options: Scene3dGenerateOptions = isScene3dGenerateOptions(optionsOrInput)
            ? optionsOrInput
            : ({ input: optionsOrInput } as Scene3dGenerateOptions);
        return this.api.generate(options);
    }

    /**
     * A `Scene3d.timeRange` request: read a scene's keyframed span.
     *
     * @param scene The scene to inspect.
     *
     * @returns The scene's keyframed span
     */
    async timeRange(scene: Scene3dInput): Promise<Scene3dTimeRangeResult>;
    /**
     * A `Scene3d.timeRange` request: read a scene's keyframed span.
     *
     * @param options A `Scene3d.timeRange` request: read a scene's keyframed span.
     *
     * @returns The scene's keyframed span
     */
    async timeRange(options: Scene3dTimeRangeOptions): Promise<Scene3dTimeRangeResult>;
    async timeRange(optionsOrScene?: Scene3dTimeRangeOptions | Scene3dInput): Promise<Scene3dTimeRangeResult> {
        const options: Scene3dTimeRangeOptions = isScene3dTimeRangeOptions(optionsOrScene)
            ? optionsOrScene
            : ({ scene: optionsOrScene } as Scene3dTimeRangeOptions);
        return this.api.timeRange(options);
    }
}
