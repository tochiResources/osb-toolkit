import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { PaintEffectsAPI } from '../../../api/effects/PaintEffectsAPI';
import { PaintEffects as PaintEffectsBase } from '../../base/libraries/effects/PaintEffects';

/**
 * The abstract stateless osbClient `PaintEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class PaintEffects extends PaintEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `PaintEffects` API client bound to the stateless native bridge. */
    protected static get api(): PaintEffectsAPI {
        return new PaintEffectsAPI(this.configuration);
    }
}
