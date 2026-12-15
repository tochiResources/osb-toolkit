import { Sprite3dAPI } from '../../api/Sprite3dAPI';
import type { Node3dInput } from '../../models/Node3dInput';
import type { Sprite3dCreateOptions } from '../options';
import { isSprite3dCreateOptions } from '../options';

/**
 * The osbClient `Sprite3d` client.
 */
export class Sprite3d {
    /**
     * Creates a new `Sprite3d` client.
     */
    constructor(private readonly api: Sprite3dAPI) {}

    /**
     * Returns whether `value` is a `Sprite3d` instance.
     */
    static instanceOf(value: unknown): value is Sprite3d {
        return value instanceof Sprite3d;
    }

    /**
     * Create a 3D sprite node with a texture path, origin and optional additive flag.
     *
     * @param texturePath The sprite texture path.
     *
     * @returns A new 3D sprite node
     */
    async create(texturePath: string): Promise<Node3dInput>;
    /**
     * Create a 3D sprite node with a texture path, origin and optional additive flag.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @returns A new 3D sprite node
     */
    async create(texturePath: string, additive: boolean | null): Promise<Node3dInput>;
    /**
     * Create a 3D sprite node with a texture path, origin and optional additive flag.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param origin The sprite anchor origin id (`0..8`).
     *
     * @returns A new 3D sprite node
     */
    async create(texturePath: string, additive: boolean | null, origin: number | null): Promise<Node3dInput>;
    /**
     * Create a 3D sprite node with a texture path, origin and optional additive flag.
     *
     * @param options Create a 3D sprite node with a texture path, origin and optional additive flag.
     *
     * @returns A new 3D sprite node
     */
    async create(options: Sprite3dCreateOptions): Promise<Node3dInput>;
    /**
     * Create a 3D sprite node with a texture path, origin and optional additive flag.
     *
     * @param options Create a 3D sprite node with a texture path, origin and optional additive flag.
     *
     * @returns A new 3D sprite node
     */
    async create(optionsOrTexturePath?: Sprite3dCreateOptions | string, additive?: boolean | null, origin?: number | null): Promise<Node3dInput> {
        const options: Sprite3dCreateOptions = isSprite3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, additive: additive, origin: origin } as Sprite3dCreateOptions);
        return this.api.create(options);
    }
}
