import type { Configuration } from '../../runtime';
import { statelessConfiguration } from '../../bridge';
import { Vector3API } from '../../api/core/Vector3API';
import { Vector3 as Vector3Base } from '../base/core/Vector3';

/**
 * The abstract stateless osbClient `Vector3` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Vector3 extends Vector3Base {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Vector3` API client bound to the stateless native bridge. */
    protected static get api(): Vector3API {
        return new Vector3API(this.configuration);
    }

    /**
     * Return the length of a 3D vector.
     *
     * @returns Return the length of a 3D vector.
     */
    static readonly length: typeof Vector3Base.length = Vector3Base.length;
}
