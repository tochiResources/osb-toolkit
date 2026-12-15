import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { TimelineContextAPI } from '../../api/TimelineContextAPI';
import { TimelineContext as TimelineContextBase } from '../base/runtime/TimelineContext';

/**
 * The osbClient `TimelineContext` client.
 */
export class TimelineContext extends TimelineContextBase implements Disposable {
    /**
     * Creates a new `TimelineContext` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new TimelineContextAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `TimelineContext` instance.
     */
    static instanceOf(value: unknown): value is TimelineContext {
        return value instanceof TimelineContext;
    }
}
