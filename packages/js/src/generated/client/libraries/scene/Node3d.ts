import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { Node3dAPI } from '../../../api/scene/Node3dAPI';
import { Node3d as Node3dBase } from '../../base/libraries/scene/Node3d';

/**
 * The abstract stateless osbClient `Node3d` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Node3d extends Node3dBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Node3d` API client bound to the stateless native bridge. */
    protected static get api(): Node3dAPI {
        return new Node3dAPI(this.configuration);
    }
}
