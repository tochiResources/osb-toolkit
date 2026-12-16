import type { Configuration } from '../../../../runtime';
import { Line2dAPI } from '../../../../api/scene/Line2dAPI';
import { Sprite2d as Sprite2dBase } from './Sprite2d';
import type { Node2d } from '../../../../models/scene/Node2d';
import type { OsbOrigin } from '../../../../models/core/OsbOrigin';
import type { Line2dCreateOptions } from '../../../options';
import { isLine2dCreateOptions } from '../../../options';

/**
 * The stateless osbClient `Line2d` base client.
 */
export abstract class Line2d extends Sprite2dBase {
    /** The stateless native bridge configuration resolved by the `Line2d` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Line2d` must be bound to a stateless native bridge.');
    }

    /** The generated `Line2d` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Line2d` must be bound to a stateless native bridge.');
    }

    /**
     * Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param texturePath The line texture path.
     *
     * @returns A new 2D line node
     */
    static async create(texturePath: string): Promise<Node2d>;
    /**
     * Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 2D line node
     */
    static async create(texturePath: string, bitmapSize: number[] | null): Promise<Node2d>;
    /**
     * Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     *
     * @returns A new 2D line node
     */
    static async create(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Promise<Node2d>;
    /**
     * Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     * @param name An optional line node name for generator lookups.
     *
     * @returns A new 2D line node
     */
    static async create(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null, name: string | null): Promise<Node2d>;
    /**
     * Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param options Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns A new 2D line node
     */
    static async create(options: Line2dCreateOptions): Promise<Node2d>;
    /**
     * Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param options Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns A new 2D line node
     */
    static async create(optionsOrTexturePath?: Line2dCreateOptions | string, bitmapSize?: number[] | null, origin?: OsbOrigin | null, name?: string | null): Promise<Node2d> {
        const options: Line2dCreateOptions = isLine2dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, origin: origin, name: name } as Line2dCreateOptions);
        return new Line2dAPI(this.configuration).create(options);
    }
}
