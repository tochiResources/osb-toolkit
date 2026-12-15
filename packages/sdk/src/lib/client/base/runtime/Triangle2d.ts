import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { Triangle2dAPI } from '../../../api/Triangle2dAPI';
import type { Node2dInput } from '../../../models/Node2dInput';
import type { OsbOrigin } from '../../../models/OsbOrigin';
import type { Triangle2dCreateOptions } from '../../options';
import { isTriangle2dCreateOptions } from '../../options';

/**
 * The abstract osbClient `Triangle2d` base client.
 */
export abstract class Triangle2d implements Disposable {
    /** Creates a new `Triangle2d` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: Triangle2dAPI
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /**
     * Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     *
     * @returns A new 2D triangle node
     */
    async create(texturePath: string): Promise<Node2dInput>;
    /**
     * Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 2D triangle node
     */
    async create(texturePath: string, bitmapSize: number[] | null): Promise<Node2dInput>;
    /**
     * Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     *
     * @returns A new 2D triangle node
     */
    async create(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Promise<Node2dInput>;
    /**
     * Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @param options Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @returns A new 2D triangle node
     */
    async create(options: Triangle2dCreateOptions): Promise<Node2dInput>;
    /**
     * Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @param options Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @returns A new 2D triangle node
     */
    async create(optionsOrTexturePath?: Triangle2dCreateOptions | string, bitmapSize?: number[] | null, origin?: OsbOrigin | null): Promise<Node2dInput> {
        const options: Triangle2dCreateOptions = isTriangle2dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, origin: origin } as Triangle2dCreateOptions);
        return this.api.create(options);
    }
}
