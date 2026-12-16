import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { SubdivisionAPI } from '../../../api/subdivision/SubdivisionAPI';
import { Subdivision as SubdivisionBase } from '../../base/libraries/subdivision/Subdivision';

/**
 * The abstract stateless osbClient `Subdivision` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Subdivision extends SubdivisionBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Subdivision` API client bound to the stateless native bridge. */
    protected static get api(): SubdivisionAPI {
        return new SubdivisionAPI(this.configuration);
    }
}
