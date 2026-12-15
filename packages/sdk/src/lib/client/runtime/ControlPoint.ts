import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { ControlPointAPI } from '../../api/ControlPointAPI';
import { ControlPoint as ControlPointBase } from '../base/runtime/ControlPoint';

/**
 * The osbClient `ControlPoint` client.
 */
export class ControlPoint extends ControlPointBase implements Disposable {
    /**
     * Creates a new `ControlPoint` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new ControlPointAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `ControlPoint` instance.
     */
    static instanceOf(value: unknown): value is ControlPoint {
        return value instanceof ControlPoint;
    }
}
