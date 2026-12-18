import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Line3dAPI } from '../../../../api/storyboard/Line3dAPI';
import { Sprite3d as Sprite3dBase } from './Sprite3d';
import type { Keyframe1 } from '../../../../models/keyframe/Keyframe1';
import type { Keyframe3 } from '../../../../models/keyframe/Keyframe3';
import type { Line3dInfo } from '../../../../models/storyboard/Line3dInfo';
import type { Line3dState } from '../../../../models/storyboard/Line3dState';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { Object3d } from '../../../../models/storyboard/Object3d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { SorterType } from '../../../../models/storyboard/SorterType';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Line3dConfigureOptions, Object3dStateOptions, Object3dTimeOptions } from '../../../options';
import { isLine3dConfigureOptions, isObject3dStateOptions, isObject3dTimeOptions } from '../../../options';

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
    protected createValueClient(tag: string, value: unknown): unknown {
        throw new Error(`Unsupported runtime value client: ${tag}`);
    }

    /**
     * Set the 3d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 3d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    async configure(options: Line3dConfigureOptions): Promise<Line3dInfo> {
        return new Line3dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Line3dAPI['configure']>[0]);
    }

    /**
     * Sample the 3d line's end point at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d line's end point at a time.
     */
    async endAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d line's end point at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's end point at a time.
     */
    async endAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 3d line's end point at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's end point at a time.
     */
    async endAt(...args: unknown[]): Promise<Vector3> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`endAt: unsupported arguments`);
              })();
        return (await new Line3dAPI(this.configuration).endAt({ ...options, object: this.value } as Parameters<Line3dAPI['endAt']>[0])).value;
    }

    /**
     * Return the 3d line's identity, sprite, endpoint and thickness information.
     *
     * @returns Return the 3d line's identity, sprite, endpoint and thickness information.
     */
    async info(): Promise<Line3dInfo> {
        return new Line3dAPI(this.configuration).info({ object: this.value } as Parameters<Line3dAPI['info']>[0]);
    }

    /**
     * Sample the 3d line's start point at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d line's start point at a time.
     */
    async startAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d line's start point at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's start point at a time.
     */
    async startAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 3d line's start point at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's start point at a time.
     */
    async startAt(...args: unknown[]): Promise<Vector3> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`startAt: unsupported arguments`);
              })();
        return (await new Line3dAPI(this.configuration).startAt({ ...options, object: this.value } as Parameters<Line3dAPI['startAt']>[0])).value;
    }

    /**
     * Sample the 3d line's full sprite and line state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d line's full sprite and line state at a time.
     */
    async stateAt(time: number): Promise<Line3dState>;
    /**
     * Sample the 3d line's full sprite and line state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d line's full sprite and line state at a time.
     */
    async stateAt(options: Object3dStateOptions): Promise<Line3dState>;
    /**
     * Sample the 3d line's full sprite and line state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d line's full sprite and line state at a time.
     */
    async stateAt(...args: unknown[]): Promise<Line3dState> {
        const options: Object3dStateOptions =
            args.length === 1 && isObject3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return new Line3dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Line3dAPI['stateAt']>[0]);
    }

    /**
     * Sample the 3d line's thickness at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d line's thickness at a time.
     */
    async thicknessAt(time: number): Promise<number>;
    /**
     * Sample the 3d line's thickness at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's thickness at a time.
     */
    async thicknessAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3d line's thickness at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's thickness at a time.
     */
    async thicknessAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`thicknessAt: unsupported arguments`);
              })();
        return (await new Line3dAPI(this.configuration).thicknessAt({ ...options, object: this.value } as Parameters<Line3dAPI['thicknessAt']>[0])).value;
    }
}
