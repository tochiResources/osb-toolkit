import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { KeyingEffectsAPI } from '../../../api/effects/KeyingEffectsAPI';
import { KeyingEffects as KeyingEffectsBase } from '../../base/libraries/effects/KeyingEffects';

/**
 * The abstract stateless osbClient `KeyingEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class KeyingEffects extends KeyingEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `KeyingEffects` API client bound to the stateless native bridge. */
    protected static get api(): KeyingEffectsAPI {
        return new KeyingEffectsAPI(this.configuration);
    }
}
