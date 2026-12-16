import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { ColorAPI } from '../../../api/color/ColorAPI';
import { Color as ColorBase } from '../../base/core/color/Color';

/**
 * The abstract stateless osbClient `Color` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Color extends ColorBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Color` API client bound to the stateless native bridge. */
    protected static get api(): ColorAPI {
        return new ColorAPI(this.configuration);
    }
}
