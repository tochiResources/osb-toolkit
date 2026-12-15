import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { TimelineAPI } from '../../api/TimelineAPI';
import { Timeline as TimelineBase } from '../base/core/Timeline';

/**
 * The osbClient `Timeline` client.
 */
export class Timeline extends TimelineBase implements Disposable {
    /**
     * Creates a new `Timeline` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new TimelineAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Timeline` instance.
     */
    static instanceOf(value: unknown): value is Timeline {
        return value instanceof Timeline;
    }
}
