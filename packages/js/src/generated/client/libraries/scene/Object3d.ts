import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { Object3dAPI } from '../../../api/scene/Object3dAPI';
import { Object3d as Object3dBase } from '../../base/libraries/scene/Object3d';

/**
 * The abstract stateless osbClient `Object3d` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Object3d extends Object3dBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Object3d` API client bound to the stateless native bridge. */
    protected static get api(): Object3dAPI {
        return new Object3dAPI(this.configuration);
    }
}
