import type { Configuration } from '../../../runtime';
import type { Mesh2dAPI } from '../../../api/Mesh2dAPI';
import type { Node2dInput } from '../../../models/Node2dInput';
import type { OsbOrigin } from '../../../models/OsbOrigin';
import type { Mesh2dCreateOptions } from '../../options';
import { isMesh2dCreateOptions } from '../../options';

/**
 * The stateless osbClient `Mesh2d` base client.
 */
export class Mesh2d {
    /** The stateless native bridge configuration resolved by the `Mesh2d` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Mesh2d` must be bound to a stateless native bridge.');
    }

    /** The generated `Mesh2d` API client bound to the stateless native bridge. */
    protected static get api(): Mesh2dAPI {
        throw new Error('osbClient `Mesh2d` must be bound to a stateless native bridge.');
    }

    /**
     * Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @returns A new 2D mesh node
     */
    static async create(): Promise<Node2dInput>;
    /**
     * Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 2D mesh node
     */
    static async create(bitmapSize: number[] | null): Promise<Node2dInput>;
    /**
     * Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     *
     * @returns A new 2D mesh node
     */
    static async create(bitmapSize: number[] | null, name: string | null): Promise<Node2dInput>;
    /**
     * Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     * @param origin The texture anchor origin.
     *
     * @returns A new 2D mesh node
     */
    static async create(bitmapSize: number[] | null, name: string | null, origin: OsbOrigin | null): Promise<Node2dInput>;
    /**
     * Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     * @param origin The texture anchor origin.
     * @param texturePath The default texture path.
     *
     * @returns A new 2D mesh node
     */
    static async create(bitmapSize: number[] | null, name: string | null, origin: OsbOrigin | null, texturePath: string | null): Promise<Node2dInput>;
    /**
     * Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @param options Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @returns A new 2D mesh node
     */
    static async create(options: Mesh2dCreateOptions): Promise<Node2dInput>;
    /**
     * Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @param options Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @returns A new 2D mesh node
     */
    static async create(optionsOrBitmapSize?: Mesh2dCreateOptions | number[] | null, name?: string | null, origin?: OsbOrigin | null, texturePath?: string | null): Promise<Node2dInput> {
        const options: Mesh2dCreateOptions = isMesh2dCreateOptions(optionsOrBitmapSize)
            ? optionsOrBitmapSize
            : ({ bitmapSize: optionsOrBitmapSize, name: name, origin: origin, texturePath: texturePath } as Mesh2dCreateOptions);
        return this.api.create(options);
    }
}
