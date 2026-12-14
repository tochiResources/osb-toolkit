import { Triangle2dAPI } from '../../api/Triangle2dAPI';
import type { Node2dInput } from '../../models/Node2dInput';
import type { OsbOrigin } from '../../models/OsbOrigin';
import type { Triangle2dCreateOptions } from '../options';
import { isTriangle2dCreateOptions } from '../options';

/**
 * The clean `Triangle2d` client.
 */
export class Triangle2d {
    constructor(private readonly api: Triangle2dAPI) {}

    static instanceOf(value: unknown): value is Triangle2d {
        return value instanceof Triangle2d;
    }

    /**
     * A `Triangle2d.create` request.
     *
     * @param texturePath The triangle texture path.
     *
     * @returns A new 2D triangle node
     */
    async create(texturePath: string): Promise<Node2dInput>;
    /**
     * A `Triangle2d.create` request.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 2D triangle node
     */
    async create(texturePath: string, bitmapSize: number[] | null): Promise<Node2dInput>;
    /**
     * A `Triangle2d.create` request.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     *
     * @returns A new 2D triangle node
     */
    async create(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Promise<Node2dInput>;
    /**
     * A `Triangle2d.create` request.
     *
     * @param options A `Triangle2d.create` request.
     *
     * @returns A new 2D triangle node
     */
    async create(options: Triangle2dCreateOptions): Promise<Node2dInput>;
    async create(optionsOrTexturePath?: Triangle2dCreateOptions | string, bitmapSize?: number[] | null, origin?: OsbOrigin | null): Promise<Node2dInput> {
        const options: Triangle2dCreateOptions = isTriangle2dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, origin: origin } as Triangle2dCreateOptions);
        return this.api.create(options);
    }
}
