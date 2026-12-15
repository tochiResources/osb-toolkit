import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { ProceduralAPI } from '../../api/ProceduralAPI';
import { Procedural as ProceduralBase } from '../base/libraries/Procedural';

/**
 * The osbClient `Procedural` client.
 */
export class Procedural extends ProceduralBase implements Disposable {
    /**
     * Creates a new `Procedural` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new ProceduralAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Procedural` instance.
     */
    static instanceOf(value: unknown): value is Procedural {
        return value instanceof Procedural;
    }
}
