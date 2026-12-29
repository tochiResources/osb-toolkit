import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { ThreeDChannelEffectsAPI } from '../../../api/effects/ThreeDChannelEffectsAPI';
import { ThreeDChannelEffects as ThreeDChannelEffectsBase } from '../../base/libraries/effects/ThreeDChannelEffects';

/**
 * The abstract stateless osbClient `ThreeDChannelEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class ThreeDChannelEffects extends ThreeDChannelEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `ThreeDChannelEffects` API client bound to the stateless native bridge. */
    protected static get api(): ThreeDChannelEffectsAPI {
        return new ThreeDChannelEffectsAPI(this.configuration);
    }
}
