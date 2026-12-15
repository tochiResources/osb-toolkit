import { Triangle3dAPI } from '../../api/Triangle3dAPI';
import type { Node3dInput } from '../../models/Node3dInput';
import type { Triangle3dCreateOptions } from '../options';
import { isTriangle3dCreateOptions } from '../options';

/**
 * The osbClient `Triangle3d` client.
 */
export class Triangle3d {
    /**
     * Creates a new `Triangle3d` client.
     */
    constructor(private readonly api: Triangle3dAPI) {}

    /**
     * Returns whether `value` is a `Triangle3d` instance.
     */
    static instanceOf(value: unknown): value is Triangle3d {
        return value instanceof Triangle3d;
    }

    /**
     * Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     *
     * @returns A new 3D triangle node
     */
    async create(texturePath: string): Promise<Node3dInput>;
    /**
     * Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 3D triangle node
     */
    async create(texturePath: string, bitmapSize: number[] | null): Promise<Node3dInput>;
    /**
     * Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional triangle node name for generator lookups.
     *
     * @returns A new 3D triangle node
     */
    async create(texturePath: string, bitmapSize: number[] | null, name: string | null): Promise<Node3dInput>;
    /**
     * Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional triangle node name for generator lookups.
     * @param origin The triangle anchor origin id (`0..8`).
     *
     * @returns A new 3D triangle node
     */
    async create(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Promise<Node3dInput>;
    /**
     * Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @returns A new 3D triangle node
     */
    async create(options: Triangle3dCreateOptions): Promise<Node3dInput>;
    /**
     * Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @returns A new 3D triangle node
     */
    async create(optionsOrTexturePath?: Triangle3dCreateOptions | string, bitmapSize?: number[] | null, name?: string | null, origin?: number | null): Promise<Node3dInput> {
        const options: Triangle3dCreateOptions = isTriangle3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, name: name, origin: origin } as Triangle3dCreateOptions);
        return this.api.create(options);
    }
}
