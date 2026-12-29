import type { Configuration } from '../../runtime';
import { statelessConfiguration } from '../../bridge';
import { Vector4API } from '../../api/core/Vector4API';
import { Vector4 as Vector4Base } from '../base/core/Vector4';

/**
 * The abstract stateless osbClient `Vector4` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Vector4 extends Vector4Base {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Vector4` API client bound to the stateless native bridge. */
    protected static get api(): Vector4API {
        return new Vector4API(this.configuration);
    }

    /**
     * Return the length of a 4D vector.
     *
     * @returns Return the length of a 4D vector.
     */
    static readonly length: typeof Vector4Base.length = Vector4Base.length;
}
