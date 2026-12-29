import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { OsuPlayfieldAPI } from '../../../api/storyboarding/OsuPlayfieldAPI';
import { OsuPlayfield as OsuPlayfieldBase } from '../../base/core/storyboarding/OsuPlayfield';

/**
 * The abstract stateless osbClient `OsuPlayfield` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class OsuPlayfield extends OsuPlayfieldBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `OsuPlayfield` API client bound to the stateless native bridge. */
    protected static get api(): OsuPlayfieldAPI {
        return new OsuPlayfieldAPI(this.configuration);
    }
}
