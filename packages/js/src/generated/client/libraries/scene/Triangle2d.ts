import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { Triangle2dAPI } from '../../../api/scene/Triangle2dAPI';
import { Triangle2d as Triangle2dBase } from '../../base/libraries/scene/Triangle2d';

/**
 * The abstract stateless osbClient `Triangle2d` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Triangle2d extends Triangle2dBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Triangle2d` API client bound to the stateless native bridge. */
    protected static get api(): Triangle2dAPI {
        return new Triangle2dAPI(this.configuration);
    }
}
