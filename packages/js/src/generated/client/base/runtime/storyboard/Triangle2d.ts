import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
import { Triangle2dAPI } from '../../../../api/storyboard/Triangle2dAPI';
import { Sprite2d as Sprite2dBase } from './Sprite2d';
import type { Node2d } from '../../../../models/storyboard/Node2d';
import type { Object2d } from '../../../../models/storyboard/Object2d';
import type { PointListResult } from '../../../../models/api/curve/PointListResult';
import type { Triangle2dInfo } from '../../../../models/storyboard/Triangle2dInfo';
import type { Triangle2dState } from '../../../../models/storyboard/Triangle2dState';
import { Object2dRequestToJSON } from '../../../../models/api/storyboard/Object2dRequest';
import { Object2dStateRequestToJSON } from '../../../../models/api/storyboard/Object2dStateRequest';
import { Object2dTimeRequestToJSON } from '../../../../models/api/storyboard/Object2dTimeRequest';
import { PointListResultFromJSON } from '../../../../models/api/curve/PointListResult';
import { Triangle2dConfigureRequestToJSON } from '../../../../models/api/storyboard/Triangle2dConfigureRequest';
import { Triangle2dInfoFromJSON } from '../../../../models/storyboard/Triangle2dInfo';
import { Triangle2dStateFromJSON } from '../../../../models/storyboard/Triangle2dState';
import type { Object2dStateOptions, Object2dTimeOptions, Triangle2dConfigureOptions } from '../../../options';
import { isObject2dStateOptions, isObject2dTimeOptions } from '../../../options';

/**
 * The abstract osbClient `Triangle2d` base client.
 */
export abstract class Triangle2d extends Sprite2dBase implements Disposable {
    /** Creates a new `Triangle2d` base client. */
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
     * Set the 2d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 2d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    async configure(options: Triangle2dConfigureOptions): Promise<Triangle2dInfo> {
        return new Triangle2dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Triangle2dAPI['configure']>[0]);
    }

    /**
     * Set the 2d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * Synchronous variant of `configure`.
     *
     * @returns Set the 2d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configureSync(options: Triangle2dConfigureOptions): Triangle2dInfo {
        return syncBridgeCall(this.configuration, 'Triangle2d.configure', Triangle2dConfigureRequestToJSON({ ...options, object: this.value } as Parameters<Triangle2dAPI['configure']>[0]), Triangle2dInfoFromJSON);
    }

    /**
     * Return the 2d triangle's identity, sprite, points and bitmap-size information.
     *
     * @returns Return the 2d triangle's identity, sprite, points and bitmap-size information.
     */
    async info(): Promise<Triangle2dInfo> {
        return new Triangle2dAPI(this.configuration).info({ object: this.value } as Parameters<Triangle2dAPI['info']>[0]);
    }

    /**
     * Return the 2d triangle's identity, sprite, points and bitmap-size information.
     *
     * Synchronous variant of `info`.
     *
     * @returns Return the 2d triangle's identity, sprite, points and bitmap-size information.
     */
    infoSync(): Triangle2dInfo {
        return syncBridgeCall(this.configuration, 'Triangle2d.info', Object2dRequestToJSON({ object: this.value } as Parameters<Triangle2dAPI['info']>[0]), Triangle2dInfoFromJSON);
    }

    /**
     * Sample the 2d triangle's points at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d triangle's points at a time.
     */
    async pointsAt(time: number): Promise<PointListResult>;
    /**
     * Sample the 2d triangle's points at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d triangle's points at a time.
     */
    async pointsAt(options: Object2dTimeOptions): Promise<PointListResult>;
    /**
     * Sample the 2d triangle's points at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d triangle's points at a time.
     */
    async pointsAt(...args: unknown[]): Promise<PointListResult> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`pointsAt: unsupported arguments`);
              })();
        return new Triangle2dAPI(this.configuration).pointsAt({ ...options, object: this.value } as Parameters<Triangle2dAPI['pointsAt']>[0]);
    }

    /**
     * Sample the 2d triangle's points at a time.
     *
     * Synchronous variant of `pointsAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d triangle's points at a time.
     */
    pointsAtSync(time: number): PointListResult;
    /**
     * Sample the 2d triangle's points at a time.
     *
     * Synchronous variant of `pointsAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d triangle's points at a time.
     */
    pointsAtSync(options: Object2dTimeOptions): PointListResult;
    /**
     * Sample the 2d triangle's points at a time.
     *
     * Synchronous variant of `pointsAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d triangle's points at a time.
     */
    pointsAtSync(...args: unknown[]): PointListResult {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`pointsAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Triangle2d.pointsAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Triangle2dAPI['pointsAt']>[0]), PointListResultFromJSON);
    }

    /**
     * Sample the 2d triangle's full sprite and triangle state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d triangle's full sprite and triangle state at a time.
     */
    async stateAt(time: number): Promise<Triangle2dState>;
    /**
     * Sample the 2d triangle's full sprite and triangle state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d triangle's full sprite and triangle state at a time.
     */
    async stateAt(options: Object2dStateOptions): Promise<Triangle2dState>;
    /**
     * Sample the 2d triangle's full sprite and triangle state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d triangle's full sprite and triangle state at a time.
     */
    async stateAt(...args: unknown[]): Promise<Triangle2dState> {
        const options: Object2dStateOptions =
            args.length === 1 && isObject2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return new Triangle2dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Triangle2dAPI['stateAt']>[0]);
    }

    /**
     * Sample the 2d triangle's full sprite and triangle state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d triangle's full sprite and triangle state at a time.
     */
    stateAtSync(time: number): Triangle2dState;
    /**
     * Sample the 2d triangle's full sprite and triangle state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d triangle's full sprite and triangle state at a time.
     */
    stateAtSync(options: Object2dStateOptions): Triangle2dState;
    /**
     * Sample the 2d triangle's full sprite and triangle state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d triangle's full sprite and triangle state at a time.
     */
    stateAtSync(...args: unknown[]): Triangle2dState {
        const options: Object2dStateOptions =
            args.length === 1 && isObject2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Triangle2d.stateAt', Object2dStateRequestToJSON({ ...options, node: this.value } as Parameters<Triangle2dAPI['stateAt']>[0]), Triangle2dStateFromJSON);
    }
}
