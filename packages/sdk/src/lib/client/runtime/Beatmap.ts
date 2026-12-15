import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { BeatmapAPI } from '../../api/BeatmapAPI';
import { Beatmap as BeatmapBase } from '../base/runtime/Beatmap';

/**
 * The osbClient `Beatmap` client.
 */
export class Beatmap extends BeatmapBase implements Disposable {
    /**
     * Creates a new `Beatmap` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new BeatmapAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Beatmap` instance.
     */
    static instanceOf(value: unknown): value is Beatmap {
        return value instanceof Beatmap;
    }
}
