import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { ParsingAPI } from '../../../api/storyboarding/ParsingAPI';
import { Parsing as ParsingBase } from '../../base/core/storyboarding/Parsing';

/**
 * The abstract stateless osbClient `Parsing` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Parsing extends ParsingBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Parsing` API client bound to the stateless native bridge. */
    protected static get api(): ParsingAPI {
        return new ParsingAPI(this.configuration);
    }
}
