import type { Configuration } from '../../../runtime';
import type { Triangle2dAPI } from '../../../api/Triangle2dAPI';
import type { Node2d } from '../../../models/Node2d';
import type { OsbOrigin } from '../../../models/OsbOrigin';
import type { Triangle2dCreateOptions } from '../../options';
import { isTriangle2dCreateOptions } from '../../options';

/**
 * The stateless osbClient `Triangle2d` base client.
 */
export class Triangle2d {
    /** The stateless native bridge configuration resolved by the `Triangle2d` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Triangle2d` must be bound to a stateless native bridge.');
    }

    /** The generated `Triangle2d` API client bound to the stateless native bridge. */
    protected static get api(): Triangle2dAPI {
        throw new Error('osbClient `Triangle2d` must be bound to a stateless native bridge.');
    }

    /**
     * Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     *
     * @returns A new 2D triangle node
     */
    static async create(texturePath: string): Promise<Node2d>;
    /**
     * Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 2D triangle node
     */
    static async create(texturePath: string, bitmapSize: number[] | null): Promise<Node2d>;
    /**
     * Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     *
     * @returns A new 2D triangle node
     */
    static async create(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Promise<Node2d>;
    /**
     * Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     * @param name An optional triangle node name for generator lookups.
     *
     * @returns A new 2D triangle node
     */
    static async create(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null, name: string | null): Promise<Node2d>;
    /**
     * Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @param options Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @returns A new 2D triangle node
     */
    static async create(options: Triangle2dCreateOptions): Promise<Node2d>;
    /**
     * Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @param options Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @returns A new 2D triangle node
     */
    static async create(optionsOrTexturePath?: Triangle2dCreateOptions | string, bitmapSize?: number[] | null, origin?: OsbOrigin | null, name?: string | null): Promise<Node2d> {
        const options: Triangle2dCreateOptions = isTriangle2dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, origin: origin, name: name } as Triangle2dCreateOptions);
        return this.api.create(options);
    }
}
