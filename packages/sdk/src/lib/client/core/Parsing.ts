import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { ParsingAPI } from '../../api/ParsingAPI';
import { Parsing as ParsingBase } from '../base/core/Parsing';

/**
 * The osbClient `Parsing` client.
 */
export class Parsing extends ParsingBase implements Disposable {
    /**
     * Creates a new `Parsing` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new ParsingAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Parsing` instance.
     */
    static instanceOf(value: unknown): value is Parsing {
        return value instanceof Parsing;
    }
}
