import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { TransitionEffectsAPI } from '../../../api/effects/TransitionEffectsAPI';
import { TransitionEffects as TransitionEffectsBase } from '../../base/libraries/effects/TransitionEffects';

/**
 * The abstract stateless osbClient `TransitionEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class TransitionEffects extends TransitionEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `TransitionEffects` API client bound to the stateless native bridge. */
    protected static get api(): TransitionEffectsAPI {
        return new TransitionEffectsAPI(this.configuration);
    }
}
