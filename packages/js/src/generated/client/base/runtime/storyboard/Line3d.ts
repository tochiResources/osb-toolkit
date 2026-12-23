import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Line3dAPI } from '../../../../api/storyboard/Line3dAPI';
import { Sprite3d as Sprite3dBase } from './Sprite3d';
import type { Line3dInfo } from '../../../../models/storyboard/Line3dInfo';
import type { Line3dState } from '../../../../models/storyboard/Line3dState';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { Object3d } from '../../../../models/storyboard/Object3d';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Line3dConfigureOptions, Object3dStateOptions, Object3dTimeOptions } from '../../../options';
import { isObject3dStateOptions, isObject3dTimeOptions } from '../../../options';

/**
 * The abstract osbClient `Line3d` base client.
 */
export abstract class Line3d extends Sprite3dBase implements Disposable {
    /** Creates a new `Line3d` base client. */
    constructor(
        configuration: Configuration,
        value: Node3d
    ) {
        super(configuration, value as never);
    }

    declare readonly value: Node3d & Object3d;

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
     * Set the 3d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 3d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configure(options: Line3dConfigureOptions): Line3dInfo {
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Line3dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Line3dAPI['configure']>[0]));
    }

    /**
     * Sample the 3d line's end point at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d line's end point at a time.
     */
    endAt(time: number): Vector3;
    /**
     * Sample the 3d line's end point at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's end point at a time.
     */
    endAt(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 3d line's end point at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's end point at a time.
     */
    endAt(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`endAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Line3dAPI(this.configuration).endAt({ ...options, object: this.value } as Parameters<Line3dAPI['endAt']>[0])).value;
    }

    /**
     * Return the 3d line's identity, sprite, endpoint and thickness information.
     *
     * @returns Return the 3d line's identity, sprite, endpoint and thickness information.
     */
    info(): Line3dInfo {
        return new Line3dAPI(this.configuration).info({ object: this.value } as Parameters<Line3dAPI['info']>[0]);
    }

    /**
     * Sample the 3d line's start point at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d line's start point at a time.
     */
    startAt(time: number): Vector3;
    /**
     * Sample the 3d line's start point at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's start point at a time.
     */
    startAt(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 3d line's start point at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's start point at a time.
     */
    startAt(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`startAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Line3dAPI(this.configuration).startAt({ ...options, object: this.value } as Parameters<Line3dAPI['startAt']>[0])).value;
    }

    /**
     * Sample the 3d line's full sprite and line state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d line's full sprite and line state at a time.
     */
    stateAt(time: number): Line3dState;
    /**
     * Sample the 3d line's full sprite and line state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d line's full sprite and line state at a time.
     */
    stateAt(options: Object3dStateOptions): Line3dState;
    /**
     * Sample the 3d line's full sprite and line state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d line's full sprite and line state at a time.
     */
    stateAt(...args: unknown[]): Line3dState {
        const options: Object3dStateOptions =
            args.length === 1 && isObject3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Line3dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Line3dAPI['stateAt']>[0]));
    }

    /**
     * Sample the 3d line's thickness at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d line's thickness at a time.
     */
    thicknessAt(time: number): number;
    /**
     * Sample the 3d line's thickness at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's thickness at a time.
     */
    thicknessAt(options: Object3dTimeOptions): number;
    /**
     * Sample the 3d line's thickness at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's thickness at a time.
     */
    thicknessAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`thicknessAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Line3dAPI(this.configuration).thicknessAt({ ...options, object: this.value } as Parameters<Line3dAPI['thicknessAt']>[0])).value;
    }
}
