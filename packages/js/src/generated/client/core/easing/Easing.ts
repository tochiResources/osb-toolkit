import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { EasingAPI } from '../../../api/easing/EasingAPI';
import { Easing as EasingBase } from '../../base/core/easing/Easing';

/**
 * The abstract stateless osbClient `Easing` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Easing extends EasingBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Easing` API client bound to the stateless native bridge. */
    protected static get api(): EasingAPI {
        return new EasingAPI(this.configuration);
    }
}
