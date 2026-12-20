import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { AfterEffectsAPI } from '../../../api/interop/AfterEffectsAPI';
import { AfterEffects as AfterEffectsBase } from '../../base/libraries/interop/AfterEffects';

/**
 * The abstract stateless osbClient `AfterEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class AfterEffects extends AfterEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `AfterEffects` API client bound to the stateless native bridge. */
    protected static get api(): AfterEffectsAPI {
        return new AfterEffectsAPI(this.configuration);
    }
}
