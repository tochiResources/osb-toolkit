import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { AdapterAPI } from '../../../api/interop/AdapterAPI';
import { Adapter as AdapterBase } from '../../base/libraries/interop/Adapter';

/**
 * The abstract stateless osbClient `Adapter` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Adapter extends AdapterBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Adapter` API client bound to the stateless native bridge. */
    protected static get api(): AdapterAPI {
        return new AdapterAPI(this.configuration);
    }
}
