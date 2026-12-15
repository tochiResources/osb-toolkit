import { Mesh2dAPI } from '../../api/Mesh2dAPI';
import type { Node2dInput } from '../../models/Node2dInput';
import type { OsbOrigin } from '../../models/OsbOrigin';
import type { Mesh2dCreateOptions } from '../options';
import { isMesh2dCreateOptions } from '../options';

/**
 * The osbClient `Mesh2d` client.
 */
export class Mesh2d {
    /**
     * Creates a new `Mesh2d` client.
     */
    constructor(private readonly api: Mesh2dAPI) {}

    /**
     * Returns whether `value` is a `Mesh2d` instance.
     */
    static instanceOf(value: unknown): value is Mesh2d {
        return value instanceof Mesh2d;
    }

    /**
     * Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @returns A new 2D mesh node
     */
    async create(): Promise<Node2dInput>;
    /**
     * Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 2D mesh node
     */
    async create(bitmapSize: number[] | null): Promise<Node2dInput>;
    /**
     * Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     *
     * @returns A new 2D mesh node
     */
    async create(bitmapSize: number[] | null, name: string | null): Promise<Node2dInput>;
    /**
     * Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     * @param origin The texture anchor origin.
     *
     * @returns A new 2D mesh node
     */
    async create(bitmapSize: number[] | null, name: string | null, origin: OsbOrigin | null): Promise<Node2dInput>;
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
    async create(bitmapSize: number[] | null, name: string | null, origin: OsbOrigin | null, texturePath: string | null): Promise<Node2dInput>;
    /**
     * Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @param options Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @returns A new 2D mesh node
     */
    async create(options: Mesh2dCreateOptions): Promise<Node2dInput>;
    /**
     * Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @param options Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @returns A new 2D mesh node
     */
    async create(optionsOrBitmapSize?: Mesh2dCreateOptions | number[] | null, name?: string | null, origin?: OsbOrigin | null, texturePath?: string | null): Promise<Node2dInput> {
        const options: Mesh2dCreateOptions = isMesh2dCreateOptions(optionsOrBitmapSize)
            ? optionsOrBitmapSize
            : ({ bitmapSize: optionsOrBitmapSize, name: name, origin: origin, texturePath: texturePath } as Mesh2dCreateOptions);
        return this.api.create(options);
    }
}
