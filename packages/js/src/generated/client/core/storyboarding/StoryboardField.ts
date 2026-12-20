import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { StoryboardFieldAPI } from '../../../api/storyboarding/StoryboardFieldAPI';
import { StoryboardField as StoryboardFieldBase } from '../../base/core/storyboarding/StoryboardField';

/**
 * The abstract stateless osbClient `StoryboardField` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class StoryboardField extends StoryboardFieldBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `StoryboardField` API client bound to the stateless native bridge. */
    protected static get api(): StoryboardFieldAPI {
        return new StoryboardFieldAPI(this.configuration);
    }
}
