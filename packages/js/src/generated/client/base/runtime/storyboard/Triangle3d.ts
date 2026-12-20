import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
import { Triangle3dAPI } from '../../../../api/storyboard/Triangle3dAPI';
import { Sprite3d as Sprite3dBase } from './Sprite3d';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { Object3d } from '../../../../models/storyboard/Object3d';
import type { PointListResult } from '../../../../models/api/curve/PointListResult';
import type { Triangle3dInfo } from '../../../../models/storyboard/Triangle3dInfo';
import type { Triangle3dState } from '../../../../models/storyboard/Triangle3dState';
import { Object3dRequestToJSON } from '../../../../models/api/storyboard/Object3dRequest';
import { Object3dStateRequestToJSON } from '../../../../models/api/storyboard/Object3dStateRequest';
import { Object3dTimeRequestToJSON } from '../../../../models/api/storyboard/Object3dTimeRequest';
import { PointListResultFromJSON } from '../../../../models/api/curve/PointListResult';
import { Triangle3dConfigureRequestToJSON } from '../../../../models/api/storyboard/Triangle3dConfigureRequest';
import { Triangle3dInfoFromJSON } from '../../../../models/storyboard/Triangle3dInfo';
import { Triangle3dStateFromJSON } from '../../../../models/storyboard/Triangle3dState';
import type { Object3dStateOptions, Object3dTimeOptions, Triangle3dConfigureOptions } from '../../../options';
import { isObject3dStateOptions, isObject3dTimeOptions } from '../../../options';

/**
 * The abstract osbClient `Triangle3d` base client.
 */
export abstract class Triangle3d extends Sprite3dBase implements Disposable {
    /** Creates a new `Triangle3d` base client. */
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
     * Set the 3d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 3d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    async configure(options: Triangle3dConfigureOptions): Promise<Triangle3dInfo> {
        return new Triangle3dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Triangle3dAPI['configure']>[0]);
    }

    /**
     * Set the 3d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * Synchronous variant of `configure`.
     *
     * @returns Set the 3d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configureSync(options: Triangle3dConfigureOptions): Triangle3dInfo {
        return syncBridgeCall(this.configuration, 'Triangle3d.configure', Triangle3dConfigureRequestToJSON({ ...options, object: this.value } as Parameters<Triangle3dAPI['configure']>[0]), Triangle3dInfoFromJSON);
    }

    /**
     * Return the 3d triangle's identity, sprite, points and bitmap-size information.
     *
     * @returns Return the 3d triangle's identity, sprite, points and bitmap-size information.
     */
    async info(): Promise<Triangle3dInfo> {
        return new Triangle3dAPI(this.configuration).info({ object: this.value } as Parameters<Triangle3dAPI['info']>[0]);
    }

    /**
     * Return the 3d triangle's identity, sprite, points and bitmap-size information.
     *
     * Synchronous variant of `info`.
     *
     * @returns Return the 3d triangle's identity, sprite, points and bitmap-size information.
     */
    infoSync(): Triangle3dInfo {
        return syncBridgeCall(this.configuration, 'Triangle3d.info', Object3dRequestToJSON({ object: this.value } as Parameters<Triangle3dAPI['info']>[0]), Triangle3dInfoFromJSON);
    }

    /**
     * Sample the 3d triangle's points at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d triangle's points at a time.
     */
    async pointsAt(time: number): Promise<PointListResult>;
    /**
     * Sample the 3d triangle's points at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d triangle's points at a time.
     */
    async pointsAt(options: Object3dTimeOptions): Promise<PointListResult>;
    /**
     * Sample the 3d triangle's points at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d triangle's points at a time.
     */
    async pointsAt(...args: unknown[]): Promise<PointListResult> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`pointsAt: unsupported arguments`);
              })();
        return new Triangle3dAPI(this.configuration).pointsAt({ ...options, object: this.value } as Parameters<Triangle3dAPI['pointsAt']>[0]);
    }

    /**
     * Sample the 3d triangle's points at a time.
     *
     * Synchronous variant of `pointsAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d triangle's points at a time.
     */
    pointsAtSync(time: number): PointListResult;
    /**
     * Sample the 3d triangle's points at a time.
     *
     * Synchronous variant of `pointsAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d triangle's points at a time.
     */
    pointsAtSync(options: Object3dTimeOptions): PointListResult;
    /**
     * Sample the 3d triangle's points at a time.
     *
     * Synchronous variant of `pointsAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d triangle's points at a time.
     */
    pointsAtSync(...args: unknown[]): PointListResult {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`pointsAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Triangle3d.pointsAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Triangle3dAPI['pointsAt']>[0]), PointListResultFromJSON);
    }

    /**
     * Sample the 3d triangle's full sprite and triangle state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d triangle's full sprite and triangle state at a time.
     */
    async stateAt(time: number): Promise<Triangle3dState>;
    /**
     * Sample the 3d triangle's full sprite and triangle state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d triangle's full sprite and triangle state at a time.
     */
    async stateAt(options: Object3dStateOptions): Promise<Triangle3dState>;
    /**
     * Sample the 3d triangle's full sprite and triangle state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d triangle's full sprite and triangle state at a time.
     */
    async stateAt(...args: unknown[]): Promise<Triangle3dState> {
        const options: Object3dStateOptions =
            args.length === 1 && isObject3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return new Triangle3dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Triangle3dAPI['stateAt']>[0]);
    }

    /**
     * Sample the 3d triangle's full sprite and triangle state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d triangle's full sprite and triangle state at a time.
     */
    stateAtSync(time: number): Triangle3dState;
    /**
     * Sample the 3d triangle's full sprite and triangle state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d triangle's full sprite and triangle state at a time.
     */
    stateAtSync(options: Object3dStateOptions): Triangle3dState;
    /**
     * Sample the 3d triangle's full sprite and triangle state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d triangle's full sprite and triangle state at a time.
     */
    stateAtSync(...args: unknown[]): Triangle3dState {
        const options: Object3dStateOptions =
            args.length === 1 && isObject3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Triangle3d.stateAt', Object3dStateRequestToJSON({ ...options, node: this.value } as Parameters<Triangle3dAPI['stateAt']>[0]), Triangle3dStateFromJSON);
    }
}
