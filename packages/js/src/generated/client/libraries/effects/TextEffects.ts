import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { TextEffectsAPI } from '../../../api/effects/TextEffectsAPI';
import { TextEffects as TextEffectsBase } from '../../base/libraries/effects/TextEffects';

/**
 * The abstract stateless osbClient `TextEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class TextEffects extends TextEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `TextEffects` API client bound to the stateless native bridge. */
    protected static get api(): TextEffectsAPI {
        return new TextEffectsAPI(this.configuration);
    }
}
