import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Line2dAPI } from '../../../../api/storyboard/Line2dAPI';
import { Sprite2d as Sprite2dBase } from './Sprite2d';
import type { Line2dInfo } from '../../../../models/storyboard/Line2dInfo';
import type { Line2dState } from '../../../../models/storyboard/Line2dState';
import type { Node2d } from '../../../../models/storyboard/Node2d';
import type { Object2d } from '../../../../models/storyboard/Object2d';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Line2dConfigureOptions, Object2dStateOptions, Object2dTimeOptions } from '../../../options';
import { isObject2dStateOptions, isObject2dTimeOptions } from '../../../options';

/**
 * The abstract osbClient `Line2d` base client.
 */
export abstract class Line2d extends Sprite2dBase implements Disposable {
    /** Creates a new `Line2d` base client. */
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
     * Set the 2d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 2d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configure(options: Line2dConfigureOptions): Line2dInfo {
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Line2dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Line2dAPI['configure']>[0]));
    }

    /**
     * Sample the 2d line's end point at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d line's end point at a time.
     */
    endAt(time: number): Vector2;
    /**
     * Sample the 2d line's end point at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d line's end point at a time.
     */
    endAt(options: Object2dTimeOptions): Vector2;
    /**
     * Sample the 2d line's end point at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d line's end point at a time.
     */
    endAt(...args: unknown[]): Vector2 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`endAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Line2dAPI(this.configuration).endAt({ ...options, object: this.value } as Parameters<Line2dAPI['endAt']>[0])).value;
    }

    /**
     * Return the 2d line's identity, sprite, endpoint and thickness information.
     *
     * @returns Return the 2d line's identity, sprite, endpoint and thickness information.
     */
    info(): Line2dInfo {
        return new Line2dAPI(this.configuration).info({ object: this.value } as Parameters<Line2dAPI['info']>[0]);
    }

    /**
     * Sample the 2d line's start point at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d line's start point at a time.
     */
    startAt(time: number): Vector2;
    /**
     * Sample the 2d line's start point at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d line's start point at a time.
     */
    startAt(options: Object2dTimeOptions): Vector2;
    /**
     * Sample the 2d line's start point at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d line's start point at a time.
     */
    startAt(...args: unknown[]): Vector2 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`startAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Line2dAPI(this.configuration).startAt({ ...options, object: this.value } as Parameters<Line2dAPI['startAt']>[0])).value;
    }

    /**
     * Sample the 2d line's full sprite and line state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d line's full sprite and line state at a time.
     */
    stateAt(time: number): Line2dState;
    /**
     * Sample the 2d line's full sprite and line state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d line's full sprite and line state at a time.
     */
    stateAt(options: Object2dStateOptions): Line2dState;
    /**
     * Sample the 2d line's full sprite and line state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d line's full sprite and line state at a time.
     */
    stateAt(...args: unknown[]): Line2dState {
        const options: Object2dStateOptions =
            args.length === 1 && isObject2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Line2dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Line2dAPI['stateAt']>[0]));
    }

    /**
     * Sample the 2d line's thickness at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d line's thickness at a time.
     */
    thicknessAt(time: number): number;
    /**
     * Sample the 2d line's thickness at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d line's thickness at a time.
     */
    thicknessAt(options: Object2dTimeOptions): number;
    /**
     * Sample the 2d line's thickness at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d line's thickness at a time.
     */
    thicknessAt(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`thicknessAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Line2dAPI(this.configuration).thicknessAt({ ...options, object: this.value } as Parameters<Line2dAPI['thicknessAt']>[0])).value;
    }
}
