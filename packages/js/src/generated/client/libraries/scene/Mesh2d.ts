import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { Mesh2dAPI } from '../../../api/scene/Mesh2dAPI';
import { Mesh2d as Mesh2dBase } from '../../base/libraries/scene/Mesh2d';

/**
 * The abstract stateless osbClient `Mesh2d` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Mesh2d extends Mesh2dBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Mesh2d` API client bound to the stateless native bridge. */
    protected static get api(): Mesh2dAPI {
        return new Mesh2dAPI(this.configuration);
    }
}
