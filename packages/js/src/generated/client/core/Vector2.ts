import type { Configuration } from '../../runtime';
import { statelessConfiguration } from '../../bridge';
import { Vector2API } from '../../api/core/Vector2API';
import { Vector2 as Vector2Base } from '../base/core/Vector2';

/**
 * The abstract stateless osbClient `Vector2` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Vector2 extends Vector2Base {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Vector2` API client bound to the stateless native bridge. */
    protected static get api(): Vector2API {
        return new Vector2API(this.configuration);
    }

    /**
     * Return the length of a 2D vector.
     *
     * @returns Return the length of a 2D vector.
     */
    static readonly length: typeof Vector2Base.length = Vector2Base.length;
}
