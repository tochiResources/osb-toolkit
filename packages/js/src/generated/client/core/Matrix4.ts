import type { Configuration } from '../../runtime';
import { statelessConfiguration } from '../../bridge';
import { Matrix4API } from '../../api/core/Matrix4API';
import { Matrix4 as Matrix4Base } from '../base/core/Matrix4';

/**
 * The abstract stateless osbClient `Matrix4` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Matrix4 extends Matrix4Base {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Matrix4` API client bound to the stateless native bridge. */
    protected static get api(): Matrix4API {
        return new Matrix4API(this.configuration);
    }
}
