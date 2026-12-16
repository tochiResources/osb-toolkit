import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { TextAPI } from '../../../api/text/TextAPI';
import { Text as TextBase } from '../../base/libraries/text/Text';

/**
 * The abstract stateless osbClient `Text` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Text extends TextBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Text` API client bound to the stateless native bridge. */
    protected static get api(): TextAPI {
        return new TextAPI(this.configuration);
    }
}
