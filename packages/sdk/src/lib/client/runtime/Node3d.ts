import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { Node3dAPI } from '../../api/Node3dAPI';
import { Node3d as Node3dBase } from '../base/runtime/Node3d';

/**
 * The osbClient `Node3d` client.
 */
export class Node3d extends Node3dBase implements Disposable {
    /**
     * Creates a new `Node3d` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new Node3dAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Node3d` instance.
     */
    static instanceOf(value: unknown): value is Node3d {
        return value instanceof Node3d;
    }
}
