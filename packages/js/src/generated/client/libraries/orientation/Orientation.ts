import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { OrientationAPI } from '../../../api/orientation/OrientationAPI';
import { Orientation as OrientationBase } from '../../base/libraries/orientation/Orientation';

/**
 * The abstract stateless osbClient `Orientation` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Orientation extends OrientationBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Orientation` API client bound to the stateless native bridge. */
    protected static get api(): OrientationAPI {
        return new OrientationAPI(this.configuration);
    }
}
