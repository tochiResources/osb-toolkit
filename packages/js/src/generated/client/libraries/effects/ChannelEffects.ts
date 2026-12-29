import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { ChannelEffectsAPI } from '../../../api/effects/ChannelEffectsAPI';
import { ChannelEffects as ChannelEffectsBase } from '../../base/libraries/effects/ChannelEffects';

/**
 * The abstract stateless osbClient `ChannelEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class ChannelEffects extends ChannelEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `ChannelEffects` API client bound to the stateless native bridge. */
    protected static get api(): ChannelEffectsAPI {
        return new ChannelEffectsAPI(this.configuration);
    }
}
