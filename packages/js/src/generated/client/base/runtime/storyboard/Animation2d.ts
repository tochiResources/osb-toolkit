import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Animation2dAPI } from '../../../../api/storyboard/Animation2dAPI';
import { Sprite2d as Sprite2dBase } from './Sprite2d';
import type { Animation2dInfo } from '../../../../models/storyboard/Animation2dInfo';
import type { Animation2dState } from '../../../../models/storyboard/Animation2dState';
import type { IntResult } from '../../../../models/api/core/IntResult';
import type { Node2d } from '../../../../models/storyboard/Node2d';
import type { Object2d } from '../../../../models/storyboard/Object2d';
import type { OptionalStringResult } from '../../../../models/api/core/OptionalStringResult';
import type { Animation2dConfigureOptions, Object2dStateOptions, Object2dTimeOptions } from '../../../options';
import { isObject2dStateOptions, isObject2dTimeOptions } from '../../../options';

/**
 * The abstract osbClient `Animation2d` base client.
 */
export abstract class Animation2d extends Sprite2dBase implements Disposable {
    /** Creates a new `Animation2d` base client. */
    constructor(
        configuration: Configuration,
        value: Object2d
    ) {
        super(configuration, value as never);
    }

    declare readonly value: Object2d & Node2d;

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /** Creates a public runtime value client from an operation result. */
    protected createValueClient(tag: string, _value: unknown): unknown {
        throw new Error(`Unsupported runtime value client: ${tag}`);
    }

    /**
     * Return the 2d animation's active frame index at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d animation's active frame index at a time.
     */
    animationFrameAt(time: number): IntResult;
    /**
     * Return the 2d animation's active frame index at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation's active frame index at a time.
     */
    animationFrameAt(options: Object2dTimeOptions): IntResult;
    /**
     * Return the 2d animation's active frame index at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation's active frame index at a time.
     */
    animationFrameAt(...args: unknown[]): IntResult {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`animationFrameAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Animation2dAPI(this.configuration).animationFrameAt({ ...options, object: this.value } as Parameters<Animation2dAPI['animationFrameAt']>[0]));
    }

    /**
     * Return the 2d animation's active frame texture path at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d animation's active frame texture path at a time.
     */
    animationFrameTexturePathAt(time: number): OptionalStringResult;
    /**
     * Return the 2d animation's active frame texture path at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation's active frame texture path at a time.
     */
    animationFrameTexturePathAt(options: Object2dTimeOptions): OptionalStringResult;
    /**
     * Return the 2d animation's active frame texture path at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation's active frame texture path at a time.
     */
    animationFrameTexturePathAt(...args: unknown[]): OptionalStringResult {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`animationFrameTexturePathAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Animation2dAPI(this.configuration).animationFrameTexturePathAt({ ...options, object: this.value } as Parameters<Animation2dAPI['animationFrameTexturePathAt']>[0]));
    }

    /**
     * Set the 2d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 2d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configure(options: Animation2dConfigureOptions): Animation2dInfo {
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Animation2dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Animation2dAPI['configure']>[0]));
    }

    /**
     * Return the effective end time of the 2d animation sprite.
     *
     * @returns Return the effective end time of the 2d animation sprite.
     */
    endTime(): number {
        return new Animation2dAPI(this.configuration).endTime({ object: this.value } as Parameters<Animation2dAPI['endTime']>[0]).value;
    }

    /**
     * Return the 2d animation frame active at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d animation frame active at a time.
     */
    frameAt(time: number): IntResult;
    /**
     * Return the 2d animation frame active at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation frame active at a time.
     */
    frameAt(options: Object2dTimeOptions): IntResult;
    /**
     * Return the 2d animation frame active at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation frame active at a time.
     */
    frameAt(...args: unknown[]): IntResult {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`frameAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Animation2dAPI(this.configuration).frameAt({ ...options, object: this.value } as Parameters<Animation2dAPI['frameAt']>[0]));
    }

    /**
     * Return the 2d animation sprite's identity, animation and frame information.
     *
     * @returns Return the 2d animation sprite's identity, animation and frame information.
     */
    info(): Animation2dInfo {
        return new Animation2dAPI(this.configuration).info({ object: this.value } as Parameters<Animation2dAPI['info']>[0]);
    }

    /**
     * Return one 2d animation loop duration in milliseconds.
     *
     * @returns Return one 2d animation loop duration in milliseconds.
     */
    loopDuration(): number {
        return new Animation2dAPI(this.configuration).loopDuration({ object: this.value } as Parameters<Animation2dAPI['loopDuration']>[0]).value;
    }

    /**
     * Sample the 2d animation sprite's state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d animation sprite's state at a time.
     */
    stateAt(time: number): Animation2dState;
    /**
     * Sample the 2d animation sprite's state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d animation sprite's state at a time.
     */
    stateAt(options: Object2dStateOptions): Animation2dState;
    /**
     * Sample the 2d animation sprite's state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d animation sprite's state at a time.
     */
    stateAt(...args: unknown[]): Animation2dState {
        const options: Object2dStateOptions =
            args.length === 1 && isObject2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Animation2dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Animation2dAPI['stateAt']>[0]));
    }
}
