import type { Configuration } from '../../runtime';
import { statelessConfiguration } from '../../bridge';
import { Box2API } from '../../api/core/Box2API';
import { Box2 as Box2Base } from '../base/core/Box2';

/**
 * The abstract stateless osbClient `Box2` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Box2 extends Box2Base {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Box2` API client bound to the stateless native bridge. */
    protected static get api(): Box2API {
        return new Box2API(this.configuration);
    }
}
