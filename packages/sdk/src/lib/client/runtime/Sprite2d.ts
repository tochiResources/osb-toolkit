import { Sprite2dAPI } from '../../api/Sprite2dAPI';
import type { Node2dInput } from '../../models/Node2dInput';
import type { OsbOrigin } from '../../models/OsbOrigin';
import type { Scene2dCreateSpriteOptions } from '../options';
import { isScene2dCreateSpriteOptions } from '../options';

/**
 * The clean `Sprite2d` client.
 */
export class Sprite2d {
    constructor(private readonly api: Sprite2dAPI) {}

    static instanceOf(value: unknown): value is Sprite2d {
        return value instanceof Sprite2d;
    }

    /**
     * A `Scene2d.createSprite` request: a sprite leaf.
     *
     * @param origin The sprite anchor origin.
     * @param texturePath The texture path (relative to the mapset).
     *
     * @returns A new 2D sprite node
     */
    async create(origin: OsbOrigin, texturePath: string): Promise<Node2dInput>;
    /**
     * A `Scene2d.createSprite` request: a sprite leaf.
     *
     * @param origin The sprite anchor origin.
     * @param texturePath The texture path (relative to the mapset).
     * @param additive Whether the sprite composites additively.
     *
     * @returns A new 2D sprite node
     */
    async create(origin: OsbOrigin, texturePath: string, additive: boolean | null): Promise<Node2dInput>;
    /**
     * A `Scene2d.createSprite` request: a sprite leaf.
     *
     * @param options A `Scene2d.createSprite` request: a sprite leaf.
     *
     * @returns A new 2D sprite node
     */
    async create(options: Scene2dCreateSpriteOptions): Promise<Node2dInput>;
    async create(optionsOrOrigin?: Scene2dCreateSpriteOptions | OsbOrigin, texturePath?: string, additive?: boolean | null): Promise<Node2dInput> {
        const options: Scene2dCreateSpriteOptions = isScene2dCreateSpriteOptions(optionsOrOrigin)
            ? optionsOrOrigin
            : ({ origin: optionsOrOrigin, texturePath: texturePath, additive: additive } as Scene2dCreateSpriteOptions);
        return this.api.create(options);
    }
}
