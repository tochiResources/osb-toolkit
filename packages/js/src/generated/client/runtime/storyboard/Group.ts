import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    type Disposable,
} from '../../../bridge';
import { GroupAPI } from '../../../api/storyboard/GroupAPI';
import { Group as GroupBase } from '../../base/runtime/storyboard/Group';
import { Animation, AnimationImpl } from './Animation';
import { Sample, SampleImpl } from './Sample';
import { Sprite, SpriteImpl } from './Sprite';

/**
 * The abstract osbClient `Group` client.
 *
 * Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
export abstract class Group extends GroupBase implements Disposable {
    protected constructor(configuration: Configuration, api: GroupAPI, handle: number) {
        super(configuration, api, handle);
        registerClientLifecycle(this, () => {});
    }

    /**
     * Returns whether `value` is a `Group` instance.
     */
    static instanceOf(value: unknown): value is Group {
        return value instanceof Group;
    }

    protected createSpriteClient(layer: number, sprite: number): Sprite {
        return new SpriteImpl(this.configuration, layer, sprite);
    }

    protected createAnimationClient(layer: number, sprite: number): Animation {
        return new AnimationImpl(this.configuration, layer, sprite);
    }

    protected createSampleClient(layer: number, sample: number): Sample {
        return new SampleImpl(this.configuration, layer, sample);
    }

    protected createGroupClient(handle: number): Group {
        return new GroupImpl(this.configuration, handle);
    }
}

/** Internal concrete `Group` implementation returned by the superset factories. */
export class GroupImpl extends Group {
    /** Creates the concrete `Group` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, handle: number) {
        super(configuration, new GroupAPI(configuration), handle);
    }
}
