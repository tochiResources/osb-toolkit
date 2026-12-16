import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { Triangle3dAPI } from '../../../api/scene/Triangle3dAPI';
import { Triangle3d as Triangle3dBase } from '../../base/libraries/scene/Triangle3d';

/**
 * The abstract stateless osbClient `Triangle3d` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Triangle3d extends Triangle3dBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Triangle3d` API client bound to the stateless native bridge. */
    protected static get api(): Triangle3dAPI {
        return new Triangle3dAPI(this.configuration);
    }
}
