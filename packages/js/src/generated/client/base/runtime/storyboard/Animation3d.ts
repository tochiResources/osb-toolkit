import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
import { Animation3dAPI } from '../../../../api/storyboard/Animation3dAPI';
import { Sprite3d as Sprite3dBase } from './Sprite3d';
import type { Animation3dInfo } from '../../../../models/storyboard/Animation3dInfo';
import type { Animation3dState } from '../../../../models/storyboard/Animation3dState';
import type { IntResult } from '../../../../models/api/core/IntResult';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { Object3d } from '../../../../models/storyboard/Object3d';
import type { OptionalStringResult } from '../../../../models/api/core/OptionalStringResult';
import { Animation3dConfigureRequestToJSON } from '../../../../models/api/storyboard/Animation3dConfigureRequest';
import { Animation3dInfoFromJSON } from '../../../../models/storyboard/Animation3dInfo';
import { Animation3dStateFromJSON } from '../../../../models/storyboard/Animation3dState';
import { IntResultFromJSON } from '../../../../models/api/core/IntResult';
import { Object3dRequestToJSON } from '../../../../models/api/storyboard/Object3dRequest';
import { Object3dStateRequestToJSON } from '../../../../models/api/storyboard/Object3dStateRequest';
import { Object3dTimeRequestToJSON } from '../../../../models/api/storyboard/Object3dTimeRequest';
import { OptionalStringResultFromJSON } from '../../../../models/api/core/OptionalStringResult';
import { ScalarResultFromJSON } from '../../../../models/api/core/ScalarResult';
import type { Animation3dConfigureOptions, Object3dStateOptions, Object3dTimeOptions } from '../../../options';
import { isObject3dStateOptions, isObject3dTimeOptions } from '../../../options';

/**
 * The abstract osbClient `Animation3d` base client.
 */
export abstract class Animation3d extends Sprite3dBase implements Disposable {
    /** Creates a new `Animation3d` base client. */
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
     * Return the 3d animation's active frame index at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 3d animation's active frame index at a time.
     */
    async animationFrameAt(time: number): Promise<IntResult>;
    /**
     * Return the 3d animation's active frame index at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d animation's active frame index at a time.
     */
    async animationFrameAt(options: Object3dTimeOptions): Promise<IntResult>;
    /**
     * Return the 3d animation's active frame index at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d animation's active frame index at a time.
     */
    async animationFrameAt(...args: unknown[]): Promise<IntResult> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`animationFrameAt: unsupported arguments`);
              })();
        return new Animation3dAPI(this.configuration).animationFrameAt({ ...options, object: this.value } as Parameters<Animation3dAPI['animationFrameAt']>[0]);
    }

    /**
     * Return the 3d animation's active frame index at a time.
     *
     * Synchronous variant of `animationFrameAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 3d animation's active frame index at a time.
     */
    animationFrameAtSync(time: number): IntResult;
    /**
     * Return the 3d animation's active frame index at a time.
     *
     * Synchronous variant of `animationFrameAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d animation's active frame index at a time.
     */
    animationFrameAtSync(options: Object3dTimeOptions): IntResult;
    /**
     * Return the 3d animation's active frame index at a time.
     *
     * Synchronous variant of `animationFrameAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d animation's active frame index at a time.
     */
    animationFrameAtSync(...args: unknown[]): IntResult {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`animationFrameAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Animation3d.animationFrameAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Animation3dAPI['animationFrameAt']>[0]), IntResultFromJSON);
    }

    /**
     * Return the 3d animation's active frame texture path at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 3d animation's active frame texture path at a time.
     */
    async animationFrameTexturePathAt(time: number): Promise<OptionalStringResult>;
    /**
     * Return the 3d animation's active frame texture path at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d animation's active frame texture path at a time.
     */
    async animationFrameTexturePathAt(options: Object3dTimeOptions): Promise<OptionalStringResult>;
    /**
     * Return the 3d animation's active frame texture path at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d animation's active frame texture path at a time.
     */
    async animationFrameTexturePathAt(...args: unknown[]): Promise<OptionalStringResult> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`animationFrameTexturePathAt: unsupported arguments`);
              })();
        return new Animation3dAPI(this.configuration).animationFrameTexturePathAt({ ...options, object: this.value } as Parameters<Animation3dAPI['animationFrameTexturePathAt']>[0]);
    }

    /**
     * Return the 3d animation's active frame texture path at a time.
     *
     * Synchronous variant of `animationFrameTexturePathAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 3d animation's active frame texture path at a time.
     */
    animationFrameTexturePathAtSync(time: number): OptionalStringResult;
    /**
     * Return the 3d animation's active frame texture path at a time.
     *
     * Synchronous variant of `animationFrameTexturePathAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d animation's active frame texture path at a time.
     */
    animationFrameTexturePathAtSync(options: Object3dTimeOptions): OptionalStringResult;
    /**
     * Return the 3d animation's active frame texture path at a time.
     *
     * Synchronous variant of `animationFrameTexturePathAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d animation's active frame texture path at a time.
     */
    animationFrameTexturePathAtSync(...args: unknown[]): OptionalStringResult {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`animationFrameTexturePathAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Animation3d.animationFrameTexturePathAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Animation3dAPI['animationFrameTexturePathAt']>[0]), OptionalStringResultFromJSON);
    }

    /**
     * Set the 3d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 3d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    async configure(options: Animation3dConfigureOptions): Promise<Animation3dInfo> {
        return new Animation3dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Animation3dAPI['configure']>[0]);
    }

    /**
     * Set the 3d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * Synchronous variant of `configure`.
     *
     * @returns Set the 3d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configureSync(options: Animation3dConfigureOptions): Animation3dInfo {
        return syncBridgeCall(this.configuration, 'Animation3d.configure', Animation3dConfigureRequestToJSON({ ...options, object: this.value } as Parameters<Animation3dAPI['configure']>[0]), Animation3dInfoFromJSON);
    }

    /**
     * Return the effective end time of the 3d animation sprite.
     *
     * @returns Return the effective end time of the 3d animation sprite.
     */
    async endTime(): Promise<number> {
        return (await new Animation3dAPI(this.configuration).endTime({ object: this.value } as Parameters<Animation3dAPI['endTime']>[0])).value;
    }

    /**
     * Return the effective end time of the 3d animation sprite.
     *
     * Synchronous variant of `endTime`.
     *
     * @returns Return the effective end time of the 3d animation sprite.
     */
    endTimeSync(): number {
        return (syncBridgeCall(this.configuration, 'Animation3d.endTime', Object3dRequestToJSON({ object: this.value } as Parameters<Animation3dAPI['endTime']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Return the 3d animation frame active at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 3d animation frame active at a time.
     */
    async frameAt(time: number): Promise<IntResult>;
    /**
     * Return the 3d animation frame active at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d animation frame active at a time.
     */
    async frameAt(options: Object3dTimeOptions): Promise<IntResult>;
    /**
     * Return the 3d animation frame active at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d animation frame active at a time.
     */
    async frameAt(...args: unknown[]): Promise<IntResult> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`frameAt: unsupported arguments`);
              })();
        return new Animation3dAPI(this.configuration).frameAt({ ...options, object: this.value } as Parameters<Animation3dAPI['frameAt']>[0]);
    }

    /**
     * Return the 3d animation frame active at a time.
     *
     * Synchronous variant of `frameAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 3d animation frame active at a time.
     */
    frameAtSync(time: number): IntResult;
    /**
     * Return the 3d animation frame active at a time.
     *
     * Synchronous variant of `frameAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d animation frame active at a time.
     */
    frameAtSync(options: Object3dTimeOptions): IntResult;
    /**
     * Return the 3d animation frame active at a time.
     *
     * Synchronous variant of `frameAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d animation frame active at a time.
     */
    frameAtSync(...args: unknown[]): IntResult {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`frameAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Animation3d.frameAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Animation3dAPI['frameAt']>[0]), IntResultFromJSON);
    }

    /**
     * Return the 3d animation sprite's identity, animation and frame information.
     *
     * @returns Return the 3d animation sprite's identity, animation and frame information.
     */
    async info(): Promise<Animation3dInfo> {
        return new Animation3dAPI(this.configuration).info({ object: this.value } as Parameters<Animation3dAPI['info']>[0]);
    }

    /**
     * Return the 3d animation sprite's identity, animation and frame information.
     *
     * Synchronous variant of `info`.
     *
     * @returns Return the 3d animation sprite's identity, animation and frame information.
     */
    infoSync(): Animation3dInfo {
        return syncBridgeCall(this.configuration, 'Animation3d.info', Object3dRequestToJSON({ object: this.value } as Parameters<Animation3dAPI['info']>[0]), Animation3dInfoFromJSON);
    }

    /**
     * Return one 3d animation loop duration in milliseconds.
     *
     * @returns Return one 3d animation loop duration in milliseconds.
     */
    async loopDuration(): Promise<number> {
        return (await new Animation3dAPI(this.configuration).loopDuration({ object: this.value } as Parameters<Animation3dAPI['loopDuration']>[0])).value;
    }

    /**
     * Return one 3d animation loop duration in milliseconds.
     *
     * Synchronous variant of `loopDuration`.
     *
     * @returns Return one 3d animation loop duration in milliseconds.
     */
    loopDurationSync(): number {
        return (syncBridgeCall(this.configuration, 'Animation3d.loopDuration', Object3dRequestToJSON({ object: this.value } as Parameters<Animation3dAPI['loopDuration']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 3d animation sprite's state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d animation sprite's state at a time.
     */
    async stateAt(time: number): Promise<Animation3dState>;
    /**
     * Sample the 3d animation sprite's state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d animation sprite's state at a time.
     */
    async stateAt(options: Object3dStateOptions): Promise<Animation3dState>;
    /**
     * Sample the 3d animation sprite's state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d animation sprite's state at a time.
     */
    async stateAt(...args: unknown[]): Promise<Animation3dState> {
        const options: Object3dStateOptions =
            args.length === 1 && isObject3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return new Animation3dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Animation3dAPI['stateAt']>[0]);
    }

    /**
     * Sample the 3d animation sprite's state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d animation sprite's state at a time.
     */
    stateAtSync(time: number): Animation3dState;
    /**
     * Sample the 3d animation sprite's state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d animation sprite's state at a time.
     */
    stateAtSync(options: Object3dStateOptions): Animation3dState;
    /**
     * Sample the 3d animation sprite's state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d animation sprite's state at a time.
     */
    stateAtSync(...args: unknown[]): Animation3dState {
        const options: Object3dStateOptions =
            args.length === 1 && isObject3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Animation3d.stateAt', Object3dStateRequestToJSON({ ...options, node: this.value } as Parameters<Animation3dAPI['stateAt']>[0]), Animation3dStateFromJSON);
    }
}
