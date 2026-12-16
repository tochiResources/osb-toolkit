import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { BeatmapAPI } from '../../../api/beatmap/BeatmapAPI';
import { Beatmap as BeatmapBase } from '../../base/libraries/beatmap/Beatmap';

/**
 * The abstract stateless osbClient `Beatmap` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Beatmap extends BeatmapBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Beatmap` API client bound to the stateless native bridge. */
    protected static get api(): BeatmapAPI {
        return new BeatmapAPI(this.configuration);
    }
}
