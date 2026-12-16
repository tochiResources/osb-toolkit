import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { Node2dAPI } from '../../../api/scene/Node2dAPI';
import { Node2d as Node2dBase } from '../../base/libraries/scene/Node2d';

/**
 * The abstract stateless osbClient `Node2d` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Node2d extends Node2dBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Node2d` API client bound to the stateless native bridge. */
    protected static get api(): Node2dAPI {
        return new Node2dAPI(this.configuration);
    }
}
