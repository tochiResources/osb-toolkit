import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { TextAPI } from '../../api/TextAPI';
import { Text as TextBase } from '../base/libraries/Text';

/**
 * The osbClient `Text` client.
 */
export class Text extends TextBase implements Disposable {
    /**
     * Creates a new `Text` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new TextAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Text` instance.
     */
    static instanceOf(value: unknown): value is Text {
        return value instanceof Text;
    }
}
