import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { CoreAPI } from '../../../api/core/CoreAPI';
import { Core as CoreBase } from '../../base/core/core/Core';

/**
 * The abstract stateless osbClient `Core` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Core extends CoreBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Core` API client bound to the stateless native bridge. */
    protected static get api(): CoreAPI {
        return new CoreAPI(this.configuration);
    }
}
