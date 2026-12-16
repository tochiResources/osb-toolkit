import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { Line2dAPI } from '../../../api/scene/Line2dAPI';
import { Line2d as Line2dBase } from '../../base/libraries/scene/Line2d';

/**
 * The abstract stateless osbClient `Line2d` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Line2d extends Line2dBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Line2d` API client bound to the stateless native bridge. */
    protected static get api(): Line2dAPI {
        return new Line2dAPI(this.configuration);
    }
}
