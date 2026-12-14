import { Mesh3dAPI } from '../../api/Mesh3dAPI';
import type { Node3dInput } from '../../models/Node3dInput';
import type { Mesh3dCreateOptions } from '../options';
import { isMesh3dCreateOptions } from '../options';

/**
 * The clean `Mesh3d` client.
 */
export class Mesh3d {
    constructor(private readonly api: Mesh3dAPI) {}

    static instanceOf(value: unknown): value is Mesh3d {
        return value instanceof Mesh3d;
    }

    /**
     * A `Mesh3d.create` request.
     *
     * @returns A new 3D mesh node
     */
    async create(): Promise<Node3dInput>;
    /**
     * A `Mesh3d.create` request.
     *
     * @param name A label for debugging.
     *
     * @returns A new 3D mesh node
     */
    async create(name: string | null): Promise<Node3dInput>;
    /**
     * A `Mesh3d.create` request.
     *
     * @param options A `Mesh3d.create` request.
     *
     * @returns A new 3D mesh node
     */
    async create(options: Mesh3dCreateOptions): Promise<Node3dInput>;
    async create(optionsOrName?: Mesh3dCreateOptions | string | null): Promise<Node3dInput> {
        const options: Mesh3dCreateOptions = isMesh3dCreateOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as Mesh3dCreateOptions);
        return this.api.create(options);
    }
}
