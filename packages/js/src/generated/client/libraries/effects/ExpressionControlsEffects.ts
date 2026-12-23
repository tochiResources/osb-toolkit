import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { ExpressionControlsEffectsAPI } from '../../../api/effects/ExpressionControlsEffectsAPI';
import { ExpressionControlsEffects as ExpressionControlsEffectsBase } from '../../base/libraries/effects/ExpressionControlsEffects';

/**
 * The abstract stateless osbClient `ExpressionControlsEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class ExpressionControlsEffects extends ExpressionControlsEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `ExpressionControlsEffects` API client bound to the stateless native bridge. */
    protected static get api(): ExpressionControlsEffectsAPI {
        return new ExpressionControlsEffectsAPI(this.configuration);
    }
}
