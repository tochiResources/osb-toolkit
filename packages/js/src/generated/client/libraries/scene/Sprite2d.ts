import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { Object2dAPI } from '../../../api/scene/Object2dAPI';
import { Sprite2d as Sprite2dBase } from '../../base/libraries/scene/Sprite2d';

/**
 * The abstract stateless osbClient `Sprite2d` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Sprite2d extends Sprite2dBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Object2d` API client bound to the stateless native bridge. */
    protected static get api(): Object2dAPI {
        return new Object2dAPI(this.configuration);
    }
}
