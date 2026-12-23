import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { TimeEffectsAPI } from '../../../api/effects/TimeEffectsAPI';
import { TimeEffects as TimeEffectsBase } from '../../base/libraries/effects/TimeEffects';

/**
 * The abstract stateless osbClient `TimeEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class TimeEffects extends TimeEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `TimeEffects` API client bound to the stateless native bridge. */
    protected static get api(): TimeEffectsAPI {
        return new TimeEffectsAPI(this.configuration);
    }
}
