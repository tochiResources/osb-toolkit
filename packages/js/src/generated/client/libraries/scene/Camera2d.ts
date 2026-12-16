import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { Camera2dAPI } from '../../../api/scene/Camera2dAPI';
import { Camera2d as Camera2dBase } from '../../base/libraries/scene/Camera2d';

/**
 * The abstract stateless osbClient `Camera2d` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Camera2d extends Camera2dBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Camera2d` API client bound to the stateless native bridge. */
    protected static get api(): Camera2dAPI {
        return new Camera2dAPI(this.configuration);
    }
}
