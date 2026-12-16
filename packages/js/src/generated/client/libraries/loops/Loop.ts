import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { LoopAPI } from '../../../api/loops/LoopAPI';
import { Loop as LoopBase } from '../../base/libraries/loops/Loop';

/**
 * The abstract stateless osbClient `Loop` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Loop extends LoopBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Loop` API client bound to the stateless native bridge. */
    protected static get api(): LoopAPI {
        return new LoopAPI(this.configuration);
    }
}
