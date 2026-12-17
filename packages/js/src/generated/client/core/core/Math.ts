import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { MathAPI } from '../../../api/core/MathAPI';
import { Math as MathBase } from '../../base/core/core/Math';

/**
 * The abstract stateless osbClient `Math` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Math extends MathBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Math` API client bound to the stateless native bridge. */
    protected static get api(): MathAPI {
        return new MathAPI(this.configuration);
    }
}
