import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { Line3dAPI } from '../../../api/scene/Line3dAPI';
import { Line3d as Line3dBase } from '../../base/libraries/scene/Line3d';

/**
 * The abstract stateless osbClient `Line3d` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Line3d extends Line3dBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Line3d` API client bound to the stateless native bridge. */
    protected static get api(): Line3dAPI {
        return new Line3dAPI(this.configuration);
    }
}
