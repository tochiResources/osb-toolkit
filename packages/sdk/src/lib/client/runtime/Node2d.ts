import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { Node2dAPI } from '../../api/Node2dAPI';
import { Node2d as Node2dBase } from '../base/runtime/Node2d';

/**
 * The osbClient `Node2d` client.
 */
export class Node2d extends Node2dBase implements Disposable {
    /**
     * Creates a new `Node2d` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new Node2dAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Node2d` instance.
     */
    static instanceOf(value: unknown): value is Node2d {
        return value instanceof Node2d;
    }
}
