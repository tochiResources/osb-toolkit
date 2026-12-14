import { Line3dAPI } from '../../api/Line3dAPI';
import type { Node3dInput } from '../../models/Node3dInput';
import type { Line3dCreateOptions } from '../options';
import { isLine3dCreateOptions } from '../options';

/**
 * The clean `Line3d` client.
 */
export class Line3d {
    constructor(private readonly api: Line3dAPI) {}

    static instanceOf(value: unknown): value is Line3d {
        return value instanceof Line3d;
    }

    /**
     * A `Line3d.create` request.
     *
     * @param texturePath The line texture path.
     *
     * @returns A new 3D line node
     */
    async create(texturePath: string): Promise<Node3dInput>;
    /**
     * A `Line3d.create` request.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 3D line node
     */
    async create(texturePath: string, bitmapSize: number[] | null): Promise<Node3dInput>;
    /**
     * A `Line3d.create` request.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @returns A new 3D line node
     */
    async create(texturePath: string, bitmapSize: number[] | null, origin: number | null): Promise<Node3dInput>;
    /**
     * A `Line3d.create` request.
     *
     * @param options A `Line3d.create` request.
     *
     * @returns A new 3D line node
     */
    async create(options: Line3dCreateOptions): Promise<Node3dInput>;
    async create(optionsOrTexturePath?: Line3dCreateOptions | string, bitmapSize?: number[] | null, origin?: number | null): Promise<Node3dInput> {
        const options: Line3dCreateOptions = isLine3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, origin: origin } as Line3dCreateOptions);
        return this.api.create(options);
    }
}
