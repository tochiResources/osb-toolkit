import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { SimulationEffectsAPI } from '../../../api/effects/SimulationEffectsAPI';
import { SimulationEffects as SimulationEffectsBase } from '../../base/libraries/effects/SimulationEffects';

/**
 * The abstract stateless osbClient `SimulationEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class SimulationEffects extends SimulationEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `SimulationEffects` API client bound to the stateless native bridge. */
    protected static get api(): SimulationEffectsAPI {
        return new SimulationEffectsAPI(this.configuration);
    }
}
