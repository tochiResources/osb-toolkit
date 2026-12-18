import type { Configuration } from '../../runtime';
import { statelessConfiguration } from '../../bridge';
import { QuaternionAPI } from '../../api/core/QuaternionAPI';
import { Quaternion as QuaternionBase } from '../base/core/Quaternion';

/**
 * The abstract stateless osbClient `Quaternion` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Quaternion extends QuaternionBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Quaternion` API client bound to the stateless native bridge. */
    protected static get api(): QuaternionAPI {
        return new QuaternionAPI(this.configuration);
    }

    /**
     * Return the length of a quaternion.
     *
     * @returns Return the length of a quaternion.
     */
    static readonly length: typeof QuaternionBase.length = QuaternionBase.length;
}
