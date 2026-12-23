import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { GenerateEffectsAPI } from '../../../api/effects/GenerateEffectsAPI';
import { GenerateEffects as GenerateEffectsBase } from '../../base/libraries/effects/GenerateEffects';

/**
 * The abstract stateless osbClient `GenerateEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class GenerateEffects extends GenerateEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `GenerateEffects` API client bound to the stateless native bridge. */
    protected static get api(): GenerateEffectsAPI {
        return new GenerateEffectsAPI(this.configuration);
    }
}
