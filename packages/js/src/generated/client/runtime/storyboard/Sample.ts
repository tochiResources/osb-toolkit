import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    type Disposable,
} from '../../../bridge';
import { SampleAPI } from '../../../api/storyboard/SampleAPI';
import { Sample as SampleBase } from '../../base/runtime/storyboard/Sample';

/**
 * The abstract osbClient `Sample` client.
 *
 * Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
export abstract class Sample extends SampleBase implements Disposable {
    protected constructor(configuration: Configuration, api: SampleAPI, layer: number, sample: number) {
        super(configuration, api, layer, sample);
        registerClientLifecycle(this, () => {});
    }

    /**
     * Returns whether `value` is a `Sample` instance.
     */
    static instanceOf(value: unknown): value is Sample {
        return value instanceof Sample;
    }

    protected createSampleClient(layer: number, sample: number): Sample {
        return new SampleImpl(this.configuration, layer, sample);
    }
}

/** Internal concrete `Sample` implementation returned by the superset factories. */
export class SampleImpl extends Sample {
    /** Creates the concrete `Sample` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, layer: number, sample: number) {
        super(configuration, new SampleAPI(configuration), layer, sample);
    }
}
