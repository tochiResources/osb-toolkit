import type { Configuration } from '../../../../runtime';
import { Object3d as Object3dBase } from './Object3d';

/**
 * The stateless osbClient `Sprite3d` base client.
 */
export abstract class Sprite3d extends Object3dBase {
    /** The stateless native bridge configuration resolved by the `Sprite3d` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Sprite3d` must be bound to a stateless native bridge.');
    }

    /** The generated `Object3d` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Sprite3d` must be bound to a stateless native bridge.');
    }


}
