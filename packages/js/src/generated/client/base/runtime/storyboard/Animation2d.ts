import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
import { Animation2dAPI } from '../../../../api/storyboard/Animation2dAPI';
import { Sprite2d as Sprite2dBase } from './Sprite2d';
import type { Animation2dInfo } from '../../../../models/storyboard/Animation2dInfo';
import type { Animation2dState } from '../../../../models/storyboard/Animation2dState';
import type { IntResult } from '../../../../models/api/core/IntResult';
import type { Node2d } from '../../../../models/storyboard/Node2d';
import type { Object2d } from '../../../../models/storyboard/Object2d';
import type { OptionalStringResult } from '../../../../models/api/core/OptionalStringResult';
import { Animation2dConfigureRequestToJSON } from '../../../../models/api/storyboard/Animation2dConfigureRequest';
import { Animation2dInfoFromJSON } from '../../../../models/storyboard/Animation2dInfo';
import { Animation2dStateFromJSON } from '../../../../models/storyboard/Animation2dState';
import { IntResultFromJSON } from '../../../../models/api/core/IntResult';
import { Object2dRequestToJSON } from '../../../../models/api/storyboard/Object2dRequest';
import { Object2dStateRequestToJSON } from '../../../../models/api/storyboard/Object2dStateRequest';
import { Object2dTimeRequestToJSON } from '../../../../models/api/storyboard/Object2dTimeRequest';
import { OptionalStringResultFromJSON } from '../../../../models/api/core/OptionalStringResult';
import { ScalarResultFromJSON } from '../../../../models/api/core/ScalarResult';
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
    async animationFrameAt(time: number): Promise<IntResult>;
    /**
     * Return the 2d animation's active frame index at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation's active frame index at a time.
     */
    async animationFrameAt(options: Object2dTimeOptions): Promise<IntResult>;
    /**
     * Return the 2d animation's active frame index at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation's active frame index at a time.
     */
    async animationFrameAt(...args: unknown[]): Promise<IntResult> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`animationFrameAt: unsupported arguments`);
              })();
        return new Animation2dAPI(this.configuration).animationFrameAt({ ...options, object: this.value } as Parameters<Animation2dAPI['animationFrameAt']>[0]);
    }

    /**
     * Return the 2d animation's active frame index at a time.
     *
     * Synchronous variant of `animationFrameAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d animation's active frame index at a time.
     */
    animationFrameAtSync(time: number): IntResult;
    /**
     * Return the 2d animation's active frame index at a time.
     *
     * Synchronous variant of `animationFrameAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation's active frame index at a time.
     */
    animationFrameAtSync(options: Object2dTimeOptions): IntResult;
    /**
     * Return the 2d animation's active frame index at a time.
     *
     * Synchronous variant of `animationFrameAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation's active frame index at a time.
     */
    animationFrameAtSync(...args: unknown[]): IntResult {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`animationFrameAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Animation2d.animationFrameAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Animation2dAPI['animationFrameAt']>[0]), IntResultFromJSON);
    }

    /**
     * Return the 2d animation's active frame texture path at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d animation's active frame texture path at a time.
     */
    async animationFrameTexturePathAt(time: number): Promise<OptionalStringResult>;
    /**
     * Return the 2d animation's active frame texture path at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation's active frame texture path at a time.
     */
    async animationFrameTexturePathAt(options: Object2dTimeOptions): Promise<OptionalStringResult>;
    /**
     * Return the 2d animation's active frame texture path at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation's active frame texture path at a time.
     */
    async animationFrameTexturePathAt(...args: unknown[]): Promise<OptionalStringResult> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`animationFrameTexturePathAt: unsupported arguments`);
              })();
        return new Animation2dAPI(this.configuration).animationFrameTexturePathAt({ ...options, object: this.value } as Parameters<Animation2dAPI['animationFrameTexturePathAt']>[0]);
    }

    /**
     * Return the 2d animation's active frame texture path at a time.
     *
     * Synchronous variant of `animationFrameTexturePathAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d animation's active frame texture path at a time.
     */
    animationFrameTexturePathAtSync(time: number): OptionalStringResult;
    /**
     * Return the 2d animation's active frame texture path at a time.
     *
     * Synchronous variant of `animationFrameTexturePathAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation's active frame texture path at a time.
     */
    animationFrameTexturePathAtSync(options: Object2dTimeOptions): OptionalStringResult;
    /**
     * Return the 2d animation's active frame texture path at a time.
     *
     * Synchronous variant of `animationFrameTexturePathAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation's active frame texture path at a time.
     */
    animationFrameTexturePathAtSync(...args: unknown[]): OptionalStringResult {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`animationFrameTexturePathAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Animation2d.animationFrameTexturePathAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Animation2dAPI['animationFrameTexturePathAt']>[0]), OptionalStringResultFromJSON);
    }

    /**
     * Set the 2d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 2d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    async configure(options: Animation2dConfigureOptions): Promise<Animation2dInfo> {
        return new Animation2dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Animation2dAPI['configure']>[0]);
    }

    /**
     * Set the 2d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * Synchronous variant of `configure`.
     *
     * @returns Set the 2d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configureSync(options: Animation2dConfigureOptions): Animation2dInfo {
        return syncBridgeCall(this.configuration, 'Animation2d.configure', Animation2dConfigureRequestToJSON({ ...options, object: this.value } as Parameters<Animation2dAPI['configure']>[0]), Animation2dInfoFromJSON);
    }

    /**
     * Return the effective end time of the 2d animation sprite.
     *
     * @returns Return the effective end time of the 2d animation sprite.
     */
    async endTime(): Promise<number> {
        return (await new Animation2dAPI(this.configuration).endTime({ object: this.value } as Parameters<Animation2dAPI['endTime']>[0])).value;
    }

    /**
     * Return the effective end time of the 2d animation sprite.
     *
     * Synchronous variant of `endTime`.
     *
     * @returns Return the effective end time of the 2d animation sprite.
     */
    endTimeSync(): number {
        return (syncBridgeCall(this.configuration, 'Animation2d.endTime', Object2dRequestToJSON({ object: this.value } as Parameters<Animation2dAPI['endTime']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Return the 2d animation frame active at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d animation frame active at a time.
     */
    async frameAt(time: number): Promise<IntResult>;
    /**
     * Return the 2d animation frame active at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation frame active at a time.
     */
    async frameAt(options: Object2dTimeOptions): Promise<IntResult>;
    /**
     * Return the 2d animation frame active at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation frame active at a time.
     */
    async frameAt(...args: unknown[]): Promise<IntResult> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`frameAt: unsupported arguments`);
              })();
        return new Animation2dAPI(this.configuration).frameAt({ ...options, object: this.value } as Parameters<Animation2dAPI['frameAt']>[0]);
    }

    /**
     * Return the 2d animation frame active at a time.
     *
     * Synchronous variant of `frameAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d animation frame active at a time.
     */
    frameAtSync(time: number): IntResult;
    /**
     * Return the 2d animation frame active at a time.
     *
     * Synchronous variant of `frameAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation frame active at a time.
     */
    frameAtSync(options: Object2dTimeOptions): IntResult;
    /**
     * Return the 2d animation frame active at a time.
     *
     * Synchronous variant of `frameAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation frame active at a time.
     */
    frameAtSync(...args: unknown[]): IntResult {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`frameAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Animation2d.frameAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Animation2dAPI['frameAt']>[0]), IntResultFromJSON);
    }

    /**
     * Return the 2d animation sprite's identity, animation and frame information.
     *
     * @returns Return the 2d animation sprite's identity, animation and frame information.
     */
    async info(): Promise<Animation2dInfo> {
        return new Animation2dAPI(this.configuration).info({ object: this.value } as Parameters<Animation2dAPI['info']>[0]);
    }

    /**
     * Return the 2d animation sprite's identity, animation and frame information.
     *
     * Synchronous variant of `info`.
     *
     * @returns Return the 2d animation sprite's identity, animation and frame information.
     */
    infoSync(): Animation2dInfo {
        return syncBridgeCall(this.configuration, 'Animation2d.info', Object2dRequestToJSON({ object: this.value } as Parameters<Animation2dAPI['info']>[0]), Animation2dInfoFromJSON);
    }

    /**
     * Return one 2d animation loop duration in milliseconds.
     *
     * @returns Return one 2d animation loop duration in milliseconds.
     */
    async loopDuration(): Promise<number> {
        return (await new Animation2dAPI(this.configuration).loopDuration({ object: this.value } as Parameters<Animation2dAPI['loopDuration']>[0])).value;
    }

    /**
     * Return one 2d animation loop duration in milliseconds.
     *
     * Synchronous variant of `loopDuration`.
     *
     * @returns Return one 2d animation loop duration in milliseconds.
     */
    loopDurationSync(): number {
        return (syncBridgeCall(this.configuration, 'Animation2d.loopDuration', Object2dRequestToJSON({ object: this.value } as Parameters<Animation2dAPI['loopDuration']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 2d animation sprite's state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d animation sprite's state at a time.
     */
    async stateAt(time: number): Promise<Animation2dState>;
    /**
     * Sample the 2d animation sprite's state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d animation sprite's state at a time.
     */
    async stateAt(options: Object2dStateOptions): Promise<Animation2dState>;
    /**
     * Sample the 2d animation sprite's state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d animation sprite's state at a time.
     */
    async stateAt(...args: unknown[]): Promise<Animation2dState> {
        const options: Object2dStateOptions =
            args.length === 1 && isObject2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return new Animation2dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Animation2dAPI['stateAt']>[0]);
    }

    /**
     * Sample the 2d animation sprite's state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d animation sprite's state at a time.
     */
    stateAtSync(time: number): Animation2dState;
    /**
     * Sample the 2d animation sprite's state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d animation sprite's state at a time.
     */
    stateAtSync(options: Object2dStateOptions): Animation2dState;
    /**
     * Sample the 2d animation sprite's state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d animation sprite's state at a time.
     */
    stateAtSync(...args: unknown[]): Animation2dState {
        const options: Object2dStateOptions =
            args.length === 1 && isObject2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Animation2d.stateAt', Object2dStateRequestToJSON({ ...options, node: this.value } as Parameters<Animation2dAPI['stateAt']>[0]), Animation2dStateFromJSON);
    }
}
