import type { Configuration } from '../../../../runtime';
import { Triangle3dAPI } from '../../../../api/scene/Triangle3dAPI';
import { Sprite3d as Sprite3dBase } from './Sprite3d';
import type { Node3d } from '../../../../models/scene/Node3d';
import type { Triangle3dCreateOptions } from '../../../options';
import { isTriangle3dCreateOptions } from '../../../options';

/**
 * The stateless osbClient `Triangle3d` base client.
 */
export abstract class Triangle3d extends Sprite3dBase {
    /** The stateless native bridge configuration resolved by the `Triangle3d` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Triangle3d` must be bound to a stateless native bridge.');
    }

    /** The generated `Triangle3d` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Triangle3d` must be bound to a stateless native bridge.');
    }

    /**
     * Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     *
     * @returns A new 3D triangle node
     */
    static async create(texturePath: string): Promise<Node3d>;
    /**
     * Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 3D triangle node
     */
    static async create(texturePath: string, bitmapSize: number[] | null): Promise<Node3d>;
    /**
     * Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional triangle node name for generator lookups.
     *
     * @returns A new 3D triangle node
     */
    static async create(texturePath: string, bitmapSize: number[] | null, name: string | null): Promise<Node3d>;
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
    static async create(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Promise<Node3d>;
    /**
     * Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @returns A new 3D triangle node
     */
    static async create(options: Triangle3dCreateOptions): Promise<Node3d>;
    /**
     * Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @returns A new 3D triangle node
     */
    static async create(optionsOrTexturePath?: Triangle3dCreateOptions | string, bitmapSize?: number[] | null, name?: string | null, origin?: number | null): Promise<Node3d> {
        const options: Triangle3dCreateOptions = isTriangle3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, name: name, origin: origin } as Triangle3dCreateOptions);
        return new Triangle3dAPI(this.configuration).create(options);
    }
}
