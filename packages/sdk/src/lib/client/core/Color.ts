import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { ColorAPI } from '../../api/ColorAPI';
import { Color as ColorBase } from '../base/core/Color';

/**
 * The osbClient `Color` client.
 */
export class Color extends ColorBase implements Disposable {
    /**
     * Creates a new `Color` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new ColorAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Color` instance.
     */
    static instanceOf(value: unknown): value is Color {
        return value instanceof Color;
    }
}
