import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { CurveAPI } from '../../api/CurveAPI';
import { Curve as CurveBase } from '../base/core/Curve';

/**
 * The osbClient `Curve` client.
 */
export class Curve extends CurveBase implements Disposable {
    /**
     * Creates a new `Curve` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new CurveAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Curve` instance.
     */
    static instanceOf(value: unknown): value is Curve {
        return value instanceof Curve;
    }
}
