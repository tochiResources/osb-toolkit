import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { Object2dAPI } from '../../../api/scene/Object2dAPI';
import { Object2d as Object2dBase } from '../../base/libraries/scene/Object2d';

/**
 * The abstract stateless osbClient `Object2d` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Object2d extends Object2dBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Object2d` API client bound to the stateless native bridge. */
    protected static get api(): Object2dAPI {
        return new Object2dAPI(this.configuration);
    }
}
