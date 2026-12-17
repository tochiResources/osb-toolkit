import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { EngineAPI } from '../../../api/core/EngineAPI';
import { Engine as EngineBase } from '../../base/core/core/Engine';

/**
 * The abstract stateless osbClient `Engine` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Engine extends EngineBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Engine` API client bound to the stateless native bridge. */
    protected static get api(): EngineAPI {
        return new EngineAPI(this.configuration);
    }
}
