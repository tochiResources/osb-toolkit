import type { Configuration } from '../../../../runtime';
import { Mesh3dAPI } from '../../../../api/scene/Mesh3dAPI';
import { Sprite3d as Sprite3dBase } from './Sprite3d';
import type { Node3d } from '../../../../models/scene/Node3d';
import type { Mesh3dCreateOptions } from '../../../options';
import { isMesh3dCreateOptions } from '../../../options';

/**
 * The stateless osbClient `Mesh3d` base client.
 */
export abstract class Mesh3d extends Sprite3dBase {
    /** The stateless native bridge configuration resolved by the `Mesh3d` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Mesh3d` must be bound to a stateless native bridge.');
    }

    /** The generated `Mesh3d` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Mesh3d` must be bound to a stateless native bridge.');
    }

    /**
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @returns A new 3D mesh node
     */
    static async create(): Promise<Node3d>;
    /**
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @param name A label for debugging.
     *
     * @returns A new 3D mesh node
     */
    static async create(name: string | null): Promise<Node3d>;
    /**
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @returns A new 3D mesh node
     */
    static async create(options: Mesh3dCreateOptions): Promise<Node3d>;
    /**
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @returns A new 3D mesh node
     */
    static async create(optionsOrName?: Mesh3dCreateOptions | string | null): Promise<Node3d> {
        const options: Mesh3dCreateOptions = isMesh3dCreateOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as Mesh3dCreateOptions);
        return new Mesh3dAPI(this.configuration).create(options);
    }
}
