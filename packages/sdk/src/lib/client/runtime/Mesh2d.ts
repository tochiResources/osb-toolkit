import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { Mesh2dAPI } from '../../api/Mesh2dAPI';
import { Mesh2d as Mesh2dBase } from '../base/runtime/Mesh2d';

/**
 * The osbClient `Mesh2d` client.
 */
export class Mesh2d extends Mesh2dBase implements Disposable {
    /**
     * Creates a new `Mesh2d` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new Mesh2dAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Mesh2d` instance.
     */
    static instanceOf(value: unknown): value is Mesh2d {
        return value instanceof Mesh2d;
    }
}
