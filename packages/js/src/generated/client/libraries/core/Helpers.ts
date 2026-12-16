import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { HelpersAPI } from '../../../api/core/HelpersAPI';
import { Helpers as HelpersBase } from '../../base/libraries/core/Helpers';

/**
 * The abstract stateless osbClient `Helpers` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Helpers extends HelpersBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Helpers` API client bound to the stateless native bridge. */
    protected static get api(): HelpersAPI {
        return new HelpersAPI(this.configuration);
    }
}
