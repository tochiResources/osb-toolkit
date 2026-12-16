import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { OriginAPI } from '../../../api/core/OriginAPI';
import { Origin as OriginBase } from '../../base/core/core/Origin';

/**
 * The abstract stateless osbClient `Origin` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Origin extends OriginBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Origin` API client bound to the stateless native bridge. */
    protected static get api(): OriginAPI {
        return new OriginAPI(this.configuration);
    }
}
