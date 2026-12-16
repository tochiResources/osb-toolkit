import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { Mesh3dAPI } from '../../../api/scene/Mesh3dAPI';
import { Mesh3d as Mesh3dBase } from '../../base/libraries/scene/Mesh3d';

/**
 * The abstract stateless osbClient `Mesh3d` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Mesh3d extends Mesh3dBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Mesh3d` API client bound to the stateless native bridge. */
    protected static get api(): Mesh3dAPI {
        return new Mesh3dAPI(this.configuration);
    }
}
