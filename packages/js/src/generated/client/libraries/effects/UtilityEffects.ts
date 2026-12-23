import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { UtilityEffectsAPI } from '../../../api/effects/UtilityEffectsAPI';
import { UtilityEffects as UtilityEffectsBase } from '../../base/libraries/effects/UtilityEffects';

/**
 * The abstract stateless osbClient `UtilityEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class UtilityEffects extends UtilityEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `UtilityEffects` API client bound to the stateless native bridge. */
    protected static get api(): UtilityEffectsAPI {
        return new UtilityEffectsAPI(this.configuration);
    }
}
