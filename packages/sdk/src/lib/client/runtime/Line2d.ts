import { Line2dAPI } from '../../api/Line2dAPI';
import type { Node2dInput } from '../../models/Node2dInput';
import type { OsbOrigin } from '../../models/OsbOrigin';
import type { Line2dCreateOptions } from '../options';
import { isLine2dCreateOptions } from '../options';

/**
 * The osbClient `Line2d` client.
 */
export class Line2d {
    /**
     * Creates a new `Line2d` client.
     */
    constructor(private readonly api: Line2dAPI) {}

    /**
     * Returns whether `value` is a `Line2d` instance.
     */
    static instanceOf(value: unknown): value is Line2d {
        return value instanceof Line2d;
    }

    /**
     * Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param texturePath The line texture path.
     *
     * @returns A new 2D line node
     */
    async create(texturePath: string): Promise<Node2dInput>;
    /**
     * Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 2D line node
     */
    async create(texturePath: string, bitmapSize: number[] | null): Promise<Node2dInput>;
    /**
     * Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     *
     * @returns A new 2D line node
     */
    async create(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Promise<Node2dInput>;
    /**
     * Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param options Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns A new 2D line node
     */
    async create(options: Line2dCreateOptions): Promise<Node2dInput>;
    /**
     * Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param options Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns A new 2D line node
     */
    async create(optionsOrTexturePath?: Line2dCreateOptions | string, bitmapSize?: number[] | null, origin?: OsbOrigin | null): Promise<Node2dInput> {
        const options: Line2dCreateOptions = isLine2dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, origin: origin } as Line2dCreateOptions);
        return this.api.create(options);
    }
}
