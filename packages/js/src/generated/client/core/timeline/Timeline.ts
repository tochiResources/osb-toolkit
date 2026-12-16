import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { TimelineAPI } from '../../../api/timeline/TimelineAPI';
import { Timeline as TimelineBase } from '../../base/core/timeline/Timeline';

/**
 * The abstract stateless osbClient `Timeline` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Timeline extends TimelineBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Timeline` API client bound to the stateless native bridge. */
    protected static get api(): TimelineAPI {
        return new TimelineAPI(this.configuration);
    }
}
