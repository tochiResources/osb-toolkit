import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
import { Mesh2dAPI } from '../../../../api/storyboard/Mesh2dAPI';
import { Sprite2d as Sprite2dBase } from './Sprite2d';
import type { Mesh2dInfo } from '../../../../models/storyboard/Mesh2dInfo';
import type { Mesh2dState } from '../../../../models/storyboard/Mesh2dState';
import type { MeshFacesResult } from '../../../../models/api/storyboard/MeshFacesResult';
import type { MeshMaterialsResult } from '../../../../models/api/storyboard/MeshMaterialsResult';
import type { Node2d } from '../../../../models/storyboard/Node2d';
import type { Object2d } from '../../../../models/storyboard/Object2d';
import type { Object2dState } from '../../../../models/storyboard/Object2dState';
import type { PointListResult } from '../../../../models/api/curve/PointListResult';
import { Mesh2dConfigureRequestToJSON } from '../../../../models/api/storyboard/Mesh2dConfigureRequest';
import { Mesh2dInfoFromJSON } from '../../../../models/storyboard/Mesh2dInfo';
import { Mesh2dRotationFlipRequestToJSON } from '../../../../models/api/storyboard/Mesh2dRotationFlipRequest';
import { Mesh2dStateFromJSON } from '../../../../models/storyboard/Mesh2dState';
import { MeshFacesResultFromJSON } from '../../../../models/api/storyboard/MeshFacesResult';
import { MeshMaterialsResultFromJSON } from '../../../../models/api/storyboard/MeshMaterialsResult';
import { Object2dRequestToJSON } from '../../../../models/api/storyboard/Object2dRequest';
import { Object2dStateFromJSON } from '../../../../models/storyboard/Object2dState';
import { Object2dStateRequestToJSON } from '../../../../models/api/storyboard/Object2dStateRequest';
import { Object2dTimeRequestToJSON } from '../../../../models/api/storyboard/Object2dTimeRequest';
import { PointListResultFromJSON } from '../../../../models/api/curve/PointListResult';
import type { Mesh2dConfigureOptions, Mesh2dRotationFlipOptions, Object2dStateOptions, Object2dTimeOptions } from '../../../options';
import { isMesh2dRotationFlipOptions, isObject2dStateOptions, isObject2dTimeOptions } from '../../../options';

/**
 * The abstract osbClient `Mesh2d` base client.
 */
export abstract class Mesh2d extends Sprite2dBase implements Disposable {
    /** Creates a new `Mesh2d` base client. */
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
     * Set the 2d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 2d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    async configure(options: Mesh2dConfigureOptions): Promise<Mesh2dInfo> {
        return new Mesh2dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Mesh2dAPI['configure']>[0]);
    }

    /**
     * Set the 2d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * Synchronous variant of `configure`.
     *
     * @returns Set the 2d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configureSync(options: Mesh2dConfigureOptions): Mesh2dInfo {
        return syncBridgeCall(this.configuration, 'Mesh2d.configure', Mesh2dConfigureRequestToJSON({ ...options, object: this.value } as Parameters<Mesh2dAPI['configure']>[0]), Mesh2dInfoFromJSON);
    }

    /**
     * Return the 2d mesh's faces at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d mesh's faces at a time.
     */
    async facesAt(time: number): Promise<MeshFacesResult>;
    /**
     * Return the 2d mesh's faces at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d mesh's faces at a time.
     */
    async facesAt(options: Object2dTimeOptions): Promise<MeshFacesResult>;
    /**
     * Return the 2d mesh's faces at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d mesh's faces at a time.
     */
    async facesAt(...args: unknown[]): Promise<MeshFacesResult> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`facesAt: unsupported arguments`);
              })();
        return new Mesh2dAPI(this.configuration).facesAt({ ...options, object: this.value } as Parameters<Mesh2dAPI['facesAt']>[0]);
    }

    /**
     * Return the 2d mesh's faces at a time.
     *
     * Synchronous variant of `facesAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d mesh's faces at a time.
     */
    facesAtSync(time: number): MeshFacesResult;
    /**
     * Return the 2d mesh's faces at a time.
     *
     * Synchronous variant of `facesAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d mesh's faces at a time.
     */
    facesAtSync(options: Object2dTimeOptions): MeshFacesResult;
    /**
     * Return the 2d mesh's faces at a time.
     *
     * Synchronous variant of `facesAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d mesh's faces at a time.
     */
    facesAtSync(...args: unknown[]): MeshFacesResult {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`facesAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Mesh2d.facesAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Mesh2dAPI['facesAt']>[0]), MeshFacesResultFromJSON);
    }

    /**
     * Return the 2d mesh's identity, transform and geometry information.
     *
     * @returns Return the 2d mesh's identity, transform and geometry information.
     */
    async info(): Promise<Mesh2dInfo> {
        return new Mesh2dAPI(this.configuration).info({ object: this.value } as Parameters<Mesh2dAPI['info']>[0]);
    }

    /**
     * Return the 2d mesh's identity, transform and geometry information.
     *
     * Synchronous variant of `info`.
     *
     * @returns Return the 2d mesh's identity, transform and geometry information.
     */
    infoSync(): Mesh2dInfo {
        return syncBridgeCall(this.configuration, 'Mesh2d.info', Object2dRequestToJSON({ object: this.value } as Parameters<Mesh2dAPI['info']>[0]), Mesh2dInfoFromJSON);
    }

    /**
     * Return the 2d mesh's material map at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d mesh's material map at a time.
     */
    async materialsAt(time: number): Promise<MeshMaterialsResult>;
    /**
     * Return the 2d mesh's material map at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d mesh's material map at a time.
     */
    async materialsAt(options: Object2dTimeOptions): Promise<MeshMaterialsResult>;
    /**
     * Return the 2d mesh's material map at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d mesh's material map at a time.
     */
    async materialsAt(...args: unknown[]): Promise<MeshMaterialsResult> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`materialsAt: unsupported arguments`);
              })();
        return new Mesh2dAPI(this.configuration).materialsAt({ ...options, object: this.value } as Parameters<Mesh2dAPI['materialsAt']>[0]);
    }

    /**
     * Return the 2d mesh's material map at a time.
     *
     * Synchronous variant of `materialsAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d mesh's material map at a time.
     */
    materialsAtSync(time: number): MeshMaterialsResult;
    /**
     * Return the 2d mesh's material map at a time.
     *
     * Synchronous variant of `materialsAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d mesh's material map at a time.
     */
    materialsAtSync(options: Object2dTimeOptions): MeshMaterialsResult;
    /**
     * Return the 2d mesh's material map at a time.
     *
     * Synchronous variant of `materialsAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d mesh's material map at a time.
     */
    materialsAtSync(...args: unknown[]): MeshMaterialsResult {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`materialsAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Mesh2d.materialsAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Mesh2dAPI['materialsAt']>[0]), MeshMaterialsResultFromJSON);
    }

    /**
     * Sample the 2d mesh's points at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d mesh's points at a time.
     */
    async pointsAt(time: number): Promise<PointListResult>;
    /**
     * Sample the 2d mesh's points at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d mesh's points at a time.
     */
    async pointsAt(options: Object2dTimeOptions): Promise<PointListResult>;
    /**
     * Sample the 2d mesh's points at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d mesh's points at a time.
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
        return new Mesh2dAPI(this.configuration).pointsAt({ ...options, object: this.value } as Parameters<Mesh2dAPI['pointsAt']>[0]);
    }

    /**
     * Sample the 2d mesh's points at a time.
     *
     * Synchronous variant of `pointsAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d mesh's points at a time.
     */
    pointsAtSync(time: number): PointListResult;
    /**
     * Sample the 2d mesh's points at a time.
     *
     * Synchronous variant of `pointsAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d mesh's points at a time.
     */
    pointsAtSync(options: Object2dTimeOptions): PointListResult;
    /**
     * Sample the 2d mesh's points at a time.
     *
     * Synchronous variant of `pointsAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d mesh's points at a time.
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
        return syncBridgeCall(this.configuration, 'Mesh2d.pointsAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Mesh2dAPI['pointsAt']>[0]), PointListResultFromJSON);
    }

    /**
     * Flip the rotation of a 2d mesh state.
     *
     * @param state The state to update.
     *
     * @returns Flip the rotation of a 2d mesh state.
     */
    async rotationFlip(state: Object2dState): Promise<Object2dState>;
    /**
     * Flip the rotation of a 2d mesh state.
     *
     * @param state The state to update.
     * @param options The remaining options (`flip`).
     *
     * @returns Flip the rotation of a 2d mesh state.
     */
    async rotationFlip(state: Object2dState, options?: Omit<Mesh2dRotationFlipOptions, 'state'>): Promise<Object2dState>;
    /**
     * Flip the rotation of a 2d mesh state.
     *
     * @param options A request to reflect a 2D mesh state across its local axes.
     *
     * @returns Flip the rotation of a 2d mesh state.
     */
    async rotationFlip(options: Mesh2dRotationFlipOptions): Promise<Object2dState>;
    /**
     * Flip the rotation of a 2d mesh state.
     *
     * @param options A request to reflect a 2D mesh state across its local axes.
     *
     * @returns Flip the rotation of a 2d mesh state.
     */
    async rotationFlip(...args: unknown[]): Promise<Object2dState> {
        const options: Mesh2dRotationFlipOptions =
            args.length === 1 && isMesh2dRotationFlipOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ state: args[0] } as Mesh2dRotationFlipOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), state: args[0] } as Mesh2dRotationFlipOptions)
            : (() => {
                  throw new TypeError(`rotationFlip: unsupported arguments`);
              })();
        return new Mesh2dAPI(this.configuration).rotationFlip(options);
    }

    /**
     * Flip the rotation of a 2d mesh state.
     *
     * Synchronous variant of `rotationFlip`.
     *
     * @param state The state to update.
     *
     * @returns Flip the rotation of a 2d mesh state.
     */
    rotationFlipSync(state: Object2dState): Object2dState;
    /**
     * Flip the rotation of a 2d mesh state.
     *
     * Synchronous variant of `rotationFlip`.
     *
     * @param state The state to update.
     * @param options The remaining options (`flip`).
     *
     * @returns Flip the rotation of a 2d mesh state.
     */
    rotationFlipSync(state: Object2dState, options?: Omit<Mesh2dRotationFlipOptions, 'state'>): Object2dState;
    /**
     * Flip the rotation of a 2d mesh state.
     *
     * Synchronous variant of `rotationFlip`.
     *
     * @param options A request to reflect a 2D mesh state across its local axes.
     *
     * @returns Flip the rotation of a 2d mesh state.
     */
    rotationFlipSync(options: Mesh2dRotationFlipOptions): Object2dState;
    /**
     * Flip the rotation of a 2d mesh state.
     *
     * Synchronous variant of `rotationFlip`.
     *
     * @param options A request to reflect a 2D mesh state across its local axes.
     *
     * @returns Flip the rotation of a 2d mesh state.
     */
    rotationFlipSync(...args: unknown[]): Object2dState {
        const options: Mesh2dRotationFlipOptions =
            args.length === 1 && isMesh2dRotationFlipOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ state: args[0] } as Mesh2dRotationFlipOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), state: args[0] } as Mesh2dRotationFlipOptions)
            : (() => {
                  throw new TypeError(`rotationFlip: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Mesh2d.rotationFlip', Mesh2dRotationFlipRequestToJSON(options), Object2dStateFromJSON);
    }

    /**
     * Sample the 2d mesh's full sprite and mesh state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d mesh's full sprite and mesh state at a time.
     */
    async stateAt(time: number): Promise<Mesh2dState>;
    /**
     * Sample the 2d mesh's full sprite and mesh state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d mesh's full sprite and mesh state at a time.
     */
    async stateAt(options: Object2dStateOptions): Promise<Mesh2dState>;
    /**
     * Sample the 2d mesh's full sprite and mesh state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d mesh's full sprite and mesh state at a time.
     */
    async stateAt(...args: unknown[]): Promise<Mesh2dState> {
        const options: Object2dStateOptions =
            args.length === 1 && isObject2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return new Mesh2dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Mesh2dAPI['stateAt']>[0]);
    }

    /**
     * Sample the 2d mesh's full sprite and mesh state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d mesh's full sprite and mesh state at a time.
     */
    stateAtSync(time: number): Mesh2dState;
    /**
     * Sample the 2d mesh's full sprite and mesh state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d mesh's full sprite and mesh state at a time.
     */
    stateAtSync(options: Object2dStateOptions): Mesh2dState;
    /**
     * Sample the 2d mesh's full sprite and mesh state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d mesh's full sprite and mesh state at a time.
     */
    stateAtSync(...args: unknown[]): Mesh2dState {
        const options: Object2dStateOptions =
            args.length === 1 && isObject2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Mesh2d.stateAt', Object2dStateRequestToJSON({ ...options, node: this.value } as Parameters<Mesh2dAPI['stateAt']>[0]), Mesh2dStateFromJSON);
    }

    /**
     * Sample the 2d mesh's vertices at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d mesh's vertices at a time.
     */
    async verticesAt(time: number): Promise<PointListResult>;
    /**
     * Sample the 2d mesh's vertices at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d mesh's vertices at a time.
     */
    async verticesAt(options: Object2dTimeOptions): Promise<PointListResult>;
    /**
     * Sample the 2d mesh's vertices at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d mesh's vertices at a time.
     */
    async verticesAt(...args: unknown[]): Promise<PointListResult> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`verticesAt: unsupported arguments`);
              })();
        return new Mesh2dAPI(this.configuration).verticesAt({ ...options, object: this.value } as Parameters<Mesh2dAPI['verticesAt']>[0]);
    }

    /**
     * Sample the 2d mesh's vertices at a time.
     *
     * Synchronous variant of `verticesAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d mesh's vertices at a time.
     */
    verticesAtSync(time: number): PointListResult;
    /**
     * Sample the 2d mesh's vertices at a time.
     *
     * Synchronous variant of `verticesAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d mesh's vertices at a time.
     */
    verticesAtSync(options: Object2dTimeOptions): PointListResult;
    /**
     * Sample the 2d mesh's vertices at a time.
     *
     * Synchronous variant of `verticesAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d mesh's vertices at a time.
     */
    verticesAtSync(...args: unknown[]): PointListResult {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`verticesAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Mesh2d.verticesAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Mesh2dAPI['verticesAt']>[0]), PointListResultFromJSON);
    }
}
