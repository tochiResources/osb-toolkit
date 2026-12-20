import type { Configuration } from '../../../runtime';
import { ioConfiguration } from '../../../bridge';
import { IOAPI } from '../../../api/io/IOAPI';
import { IO as IOBase } from '../../base/libraries/io/IO';

/**
 * The abstract stateless osbClient `IO` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class IO extends IOBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return ioConfiguration();
    }

    /** The generated `IO` API client bound to the stateless native bridge. */
    protected static get api(): IOAPI {
        return new IOAPI(this.configuration);
    }
}
