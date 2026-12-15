import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../bridge';
import { GroupAPI } from '../../api/GroupAPI';
import { Group as GroupBase } from '../base/runtime/Group';
import { Animation } from './Animation';
import { Sample } from './Sample';
import { Sprite } from './Sprite';

/**
 * The osbClient `Group` client.
 */
export class Group extends GroupBase implements Disposable {
    /**
     * Creates a new `Group` client.
     */
    constructor(configuration?: Configuration, handle = 0) {
        const resolved = resolveRuntimeConfiguration(configuration);
        super(resolved.configuration, new GroupAPI(resolved.configuration), handle);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Group` instance.
     */
    static instanceOf(value: unknown): value is Group {
        return value instanceof Group;
    }

    protected createSpriteClient(layer: number, sprite: number): Sprite {
        return new Sprite(this.configuration, layer, sprite);
    }

    protected createAnimationClient(layer: number, sprite: number): Animation {
        return new Animation(this.configuration, layer, sprite);
    }

    protected createSampleClient(layer: number, sample: number): Sample {
        return new Sample(this.configuration, layer, sample);
    }

    protected createGroupClient(handle: number): Group {
        return new Group(this.configuration, handle);
    }
}
