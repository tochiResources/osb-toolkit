import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Animation3dAPI } from '../../../../api/storyboard/Animation3dAPI';
import { Sprite3d as Sprite3dBase } from './Sprite3d';
import type { Animation3dInfo } from '../../../../models/storyboard/Animation3dInfo';
import type { Animation3dState } from '../../../../models/storyboard/Animation3dState';
import type { IntResult } from '../../../../models/api/core/IntResult';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { Object3d } from '../../../../models/storyboard/Object3d';
import type { OptionalStringResult } from '../../../../models/api/core/OptionalStringResult';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { SorterType } from '../../../../models/storyboard/SorterType';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Animation3dConfigureOptions, Object3dStateOptions, Object3dTimeOptions } from '../../../options';
import { isAnimation3dConfigureOptions, isObject3dStateOptions, isObject3dTimeOptions } from '../../../options';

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
    protected createValueClient(tag: string, value: unknown): unknown {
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
     * Set the 3d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 3d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    async configure(options: Animation3dConfigureOptions): Promise<Animation3dInfo> {
        return new Animation3dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Animation3dAPI['configure']>[0]);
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
     * Return the 3d animation sprite's identity, animation and frame information.
     *
     * @returns Return the 3d animation sprite's identity, animation and frame information.
     */
    async info(): Promise<Animation3dInfo> {
        return new Animation3dAPI(this.configuration).info({ object: this.value } as Parameters<Animation3dAPI['info']>[0]);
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
}
