import type { Configuration } from '../../../../runtime';
import { Object2d as Object2dBase } from './Object2d';

/**
 * The stateless osbClient `Sprite2d` base client.
 */
export abstract class Sprite2d extends Object2dBase {
    /** The stateless native bridge configuration resolved by the `Sprite2d` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Sprite2d` must be bound to a stateless native bridge.');
    }

    /** The generated `Object2d` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Sprite2d` must be bound to a stateless native bridge.');
    }


}
