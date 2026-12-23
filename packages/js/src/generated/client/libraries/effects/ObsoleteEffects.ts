import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { ObsoleteEffectsAPI } from '../../../api/effects/ObsoleteEffectsAPI';
import { ObsoleteEffects as ObsoleteEffectsBase } from '../../base/libraries/effects/ObsoleteEffects';

/**
 * The abstract stateless osbClient `ObsoleteEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class ObsoleteEffects extends ObsoleteEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `ObsoleteEffects` API client bound to the stateless native bridge. */
    protected static get api(): ObsoleteEffectsAPI {
        return new ObsoleteEffectsAPI(this.configuration);
    }
}
