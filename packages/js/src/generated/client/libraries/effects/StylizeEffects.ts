import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { StylizeEffectsAPI } from '../../../api/effects/StylizeEffectsAPI';
import { StylizeEffects as StylizeEffectsBase } from '../../base/libraries/effects/StylizeEffects';

/**
 * The abstract stateless osbClient `StylizeEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class StylizeEffects extends StylizeEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `StylizeEffects` API client bound to the stateless native bridge. */
    protected static get api(): StylizeEffectsAPI {
        return new StylizeEffectsAPI(this.configuration);
    }
}
