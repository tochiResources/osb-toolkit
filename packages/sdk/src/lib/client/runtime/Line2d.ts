import { Line2dAPI } from '../../api/Line2dAPI';
import type { Node2dInput } from '../../models/Node2dInput';
import type { OsbOrigin } from '../../models/OsbOrigin';
import type { Line2dCreateOptions } from '../options';
import { isLine2dCreateOptions } from '../options';

/**
 * The clean `Line2d` client.
 */
export class Line2d {
    constructor(private readonly api: Line2dAPI) {}

    static instanceOf(value: unknown): value is Line2d {
        return value instanceof Line2d;
    }

    /**
     * A `Line2d.create` request.
     *
     * @param texturePath The line texture path.
     *
     * @returns A new 2D line node
     */
    async create(texturePath: string): Promise<Node2dInput>;
    /**
     * A `Line2d.create` request.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 2D line node
     */
    async create(texturePath: string, bitmapSize: number[] | null): Promise<Node2dInput>;
    /**
     * A `Line2d.create` request.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     *
     * @returns A new 2D line node
     */
    async create(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Promise<Node2dInput>;
    /**
     * A `Line2d.create` request.
     *
     * @param options A `Line2d.create` request.
     *
     * @returns A new 2D line node
     */
    async create(options: Line2dCreateOptions): Promise<Node2dInput>;
    async create(optionsOrTexturePath?: Line2dCreateOptions | string, bitmapSize?: number[] | null, origin?: OsbOrigin | null): Promise<Node2dInput> {
        const options: Line2dCreateOptions = isLine2dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, origin: origin } as Line2dCreateOptions);
        return this.api.create(options);
    }
}
