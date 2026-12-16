import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { Scene2dAPI } from '../../../api/scene/Scene2dAPI';
import { Scene2d as Scene2dBase } from '../../base/libraries/scene/Scene2d';

/**
 * The abstract stateless osbClient `Scene2d` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Scene2d extends Scene2dBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Scene2d` API client bound to the stateless native bridge. */
    protected static get api(): Scene2dAPI {
        return new Scene2dAPI(this.configuration);
    }
}
