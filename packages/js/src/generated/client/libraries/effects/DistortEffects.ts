import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { DistortEffectsAPI } from '../../../api/effects/DistortEffectsAPI';
import { DistortEffects as DistortEffectsBase } from '../../base/libraries/effects/DistortEffects';

/**
 * The abstract stateless osbClient `DistortEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class DistortEffects extends DistortEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `DistortEffects` API client bound to the stateless native bridge. */
    protected static get api(): DistortEffectsAPI {
        return new DistortEffectsAPI(this.configuration);
    }
}
