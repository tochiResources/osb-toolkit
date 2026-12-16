import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { Camera3dAPI } from '../../../api/scene/Camera3dAPI';
import { Camera3d as Camera3dBase } from '../../base/libraries/scene/Camera3d';

/**
 * The abstract stateless osbClient `Camera3d` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Camera3d extends Camera3dBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Camera3d` API client bound to the stateless native bridge. */
    protected static get api(): Camera3dAPI {
        return new Camera3dAPI(this.configuration);
    }
}
