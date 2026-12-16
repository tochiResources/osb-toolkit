import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { ControlPointAPI } from '../../../api/beatmap/ControlPointAPI';
import { ControlPoint as ControlPointBase } from '../../base/libraries/beatmap/ControlPoint';

/**
 * The abstract stateless osbClient `ControlPoint` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class ControlPoint extends ControlPointBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `ControlPoint` API client bound to the stateless native bridge. */
    protected static get api(): ControlPointAPI {
        return new ControlPointAPI(this.configuration);
    }
}
