import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { Scene3dAPI } from '../../../api/scene/Scene3dAPI';
import { Scene3d as Scene3dBase } from '../../base/libraries/scene/Scene3d';

/**
 * The abstract stateless osbClient `Scene3d` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Scene3d extends Scene3dBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Scene3d` API client bound to the stateless native bridge. */
    protected static get api(): Scene3dAPI {
        return new Scene3dAPI(this.configuration);
    }
}
