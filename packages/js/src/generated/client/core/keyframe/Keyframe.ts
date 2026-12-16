import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { KeyframeAPI } from '../../../api/keyframe/KeyframeAPI';
import { Keyframe as KeyframeBase } from '../../base/core/keyframe/Keyframe';

/**
 * The abstract stateless osbClient `Keyframe` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Keyframe extends KeyframeBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Keyframe` API client bound to the stateless native bridge. */
    protected static get api(): KeyframeAPI {
        return new KeyframeAPI(this.configuration);
    }
}
