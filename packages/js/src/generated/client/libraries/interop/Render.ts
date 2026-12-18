import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { RenderAPI } from '../../../api/interop/RenderAPI';
import { Render as RenderBase } from '../../base/libraries/interop/Render';

/**
 * The abstract stateless osbClient `Render` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Render extends RenderBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Render` API client bound to the stateless native bridge. */
    protected static get api(): RenderAPI {
        return new RenderAPI(this.configuration);
    }
}
