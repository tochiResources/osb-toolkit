import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { ProceduralAPI } from '../../../api/procedural/ProceduralAPI';
import { Procedural as ProceduralBase } from '../../base/libraries/procedural/Procedural';

/**
 * The abstract stateless osbClient `Procedural` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Procedural extends ProceduralBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Procedural` API client bound to the stateless native bridge. */
    protected static get api(): ProceduralAPI {
        return new ProceduralAPI(this.configuration);
    }
}
