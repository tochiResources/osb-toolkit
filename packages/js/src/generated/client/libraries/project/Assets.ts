import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { AssetsAPI } from '../../../api/project/AssetsAPI';
import { Assets as AssetsBase } from '../../base/libraries/project/Assets';

/**
 * The abstract stateless osbClient `Assets` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Assets extends AssetsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Assets` API client bound to the stateless native bridge. */
    protected static get api(): AssetsAPI {
        return new AssetsAPI(this.configuration);
    }
}
