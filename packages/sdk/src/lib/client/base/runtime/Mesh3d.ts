import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { Mesh3dAPI } from '../../../api/Mesh3dAPI';
import type { Node3dInput } from '../../../models/Node3dInput';
import type { Mesh3dCreateOptions } from '../../options';
import { isMesh3dCreateOptions } from '../../options';

/**
 * The abstract osbClient `Mesh3d` base client.
 */
export abstract class Mesh3d implements Disposable {
    /** Creates a new `Mesh3d` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: Mesh3dAPI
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
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @returns A new 3D mesh node
     */
    async create(): Promise<Node3dInput>;
    /**
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @param name A label for debugging.
     *
     * @returns A new 3D mesh node
     */
    async create(name: string | null): Promise<Node3dInput>;
    /**
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @returns A new 3D mesh node
     */
    async create(options: Mesh3dCreateOptions): Promise<Node3dInput>;
    /**
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @returns A new 3D mesh node
     */
    async create(optionsOrName?: Mesh3dCreateOptions | string | null): Promise<Node3dInput> {
        const options: Mesh3dCreateOptions = isMesh3dCreateOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as Mesh3dCreateOptions);
        return this.api.create(options);
    }
}
