import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { WorldAPI } from '../../../api/scene/WorldAPI';
import { World as WorldBase } from '../../base/libraries/scene/World';

/**
 * The abstract stateless osbClient `World` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class World extends WorldBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `World` API client bound to the stateless native bridge. */
    protected static get api(): WorldAPI {
        return new WorldAPI(this.configuration);
    }
}
