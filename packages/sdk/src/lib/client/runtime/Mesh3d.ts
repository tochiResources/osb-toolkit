import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { Mesh3dAPI } from '../../api/Mesh3dAPI';
import { Mesh3d as Mesh3dBase } from '../base/runtime/Mesh3d';

/**
 * The osbClient `Mesh3d` client.
 */
export class Mesh3d extends Mesh3dBase implements Disposable {
    /**
     * Creates a new `Mesh3d` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new Mesh3dAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Mesh3d` instance.
     */
    static instanceOf(value: unknown): value is Mesh3d {
        return value instanceof Mesh3d;
    }
}
