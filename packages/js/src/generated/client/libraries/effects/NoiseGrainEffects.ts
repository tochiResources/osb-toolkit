import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { NoiseGrainEffectsAPI } from '../../../api/effects/NoiseGrainEffectsAPI';
import { NoiseGrainEffects as NoiseGrainEffectsBase } from '../../base/libraries/effects/NoiseGrainEffects';

/**
 * The abstract stateless osbClient `NoiseGrainEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class NoiseGrainEffects extends NoiseGrainEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `NoiseGrainEffects` API client bound to the stateless native bridge. */
    protected static get api(): NoiseGrainEffectsAPI {
        return new NoiseGrainEffectsAPI(this.configuration);
    }
}
