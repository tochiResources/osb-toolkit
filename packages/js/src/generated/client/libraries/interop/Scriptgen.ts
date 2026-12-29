import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { ScriptgenAPI } from '../../../api/interop/ScriptgenAPI';
import { Scriptgen as ScriptgenBase } from '../../base/libraries/interop/Scriptgen';

/**
 * The abstract stateless osbClient `Scriptgen` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Scriptgen extends ScriptgenBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Scriptgen` API client bound to the stateless native bridge. */
    protected static get api(): ScriptgenAPI {
        return new ScriptgenAPI(this.configuration);
    }
}
