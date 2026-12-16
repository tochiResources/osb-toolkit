import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { TimelineContextAPI } from '../../../api/timeline/TimelineContextAPI';
import { TimelineContext as TimelineContextBase } from '../../base/libraries/timeline/TimelineContext';

/**
 * The abstract stateless osbClient `TimelineContext` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class TimelineContext extends TimelineContextBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `TimelineContext` API client bound to the stateless native bridge. */
    protected static get api(): TimelineContextAPI {
        return new TimelineContextAPI(this.configuration);
    }
}
