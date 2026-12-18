import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Mesh3dAPI } from '../../../../api/storyboard/Mesh3dAPI';
import { Sprite3d as Sprite3dBase } from './Sprite3d';
import type { Keyframe3 } from '../../../../models/keyframe/Keyframe3';
import type { Mesh3dInfo } from '../../../../models/storyboard/Mesh3dInfo';
import type { Mesh3dState } from '../../../../models/storyboard/Mesh3dState';
import type { MeshFace } from '../../../../models/storyboard/MeshFace';
import type { MeshFacesResult } from '../../../../models/api/storyboard/MeshFacesResult';
import type { MeshMaterialsResult } from '../../../../models/api/storyboard/MeshMaterialsResult';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { Object3d } from '../../../../models/storyboard/Object3d';
import type { Object3dState } from '../../../../models/storyboard/Object3dState';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { PointListResult } from '../../../../models/api/curve/PointListResult';
import type { SorterType } from '../../../../models/storyboard/SorterType';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Mesh3dConfigureOptions, Mesh3dRotationFlipOptions, Object3dStateOptions, Object3dTimeOptions } from '../../../options';
import { isMesh3dConfigureOptions, isMesh3dRotationFlipOptions, isObject3dStateOptions, isObject3dTimeOptions } from '../../../options';

/**
 * The abstract osbClient `Mesh3d` base client.
 */
export abstract class Mesh3d extends Sprite3dBase implements Disposable {
    /** Creates a new `Mesh3d` base client. */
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
     * Set the 3d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 3d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    async configure(options: Mesh3dConfigureOptions): Promise<Mesh3dInfo> {
        return new Mesh3dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Mesh3dAPI['configure']>[0]);
    }

    /**
     * Return the 3d mesh's faces at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 3d mesh's faces at a time.
     */
    async facesAt(time: number): Promise<MeshFacesResult>;
    /**
     * Return the 3d mesh's faces at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d mesh's faces at a time.
     */
    async facesAt(options: Object3dTimeOptions): Promise<MeshFacesResult>;
    /**
     * Return the 3d mesh's faces at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d mesh's faces at a time.
     */
    async facesAt(...args: unknown[]): Promise<MeshFacesResult> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`facesAt: unsupported arguments`);
              })();
        return new Mesh3dAPI(this.configuration).facesAt({ ...options, object: this.value } as Parameters<Mesh3dAPI['facesAt']>[0]);
    }

    /**
     * Return the 3d mesh's identity, transform and geometry information.
     *
     * @returns Return the 3d mesh's identity, transform and geometry information.
     */
    async info(): Promise<Mesh3dInfo> {
        return new Mesh3dAPI(this.configuration).info({ object: this.value } as Parameters<Mesh3dAPI['info']>[0]);
    }

    /**
     * Return the 3d mesh's material map at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 3d mesh's material map at a time.
     */
    async materialsAt(time: number): Promise<MeshMaterialsResult>;
    /**
     * Return the 3d mesh's material map at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d mesh's material map at a time.
     */
    async materialsAt(options: Object3dTimeOptions): Promise<MeshMaterialsResult>;
    /**
     * Return the 3d mesh's material map at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return the 3d mesh's material map at a time.
     */
    async materialsAt(...args: unknown[]): Promise<MeshMaterialsResult> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`materialsAt: unsupported arguments`);
              })();
        return new Mesh3dAPI(this.configuration).materialsAt({ ...options, object: this.value } as Parameters<Mesh3dAPI['materialsAt']>[0]);
    }

    /**
     * Sample the 3d mesh's points at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d mesh's points at a time.
     */
    async pointsAt(time: number): Promise<PointListResult>;
    /**
     * Sample the 3d mesh's points at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d mesh's points at a time.
     */
    async pointsAt(options: Object3dTimeOptions): Promise<PointListResult>;
    /**
     * Sample the 3d mesh's points at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d mesh's points at a time.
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
        return new Mesh3dAPI(this.configuration).pointsAt({ ...options, object: this.value } as Parameters<Mesh3dAPI['pointsAt']>[0]);
    }

    /**
     * Flip the rotation of a 3d mesh state.
     *
     * @param state The state to update.
     *
     * @returns Flip the rotation of a 3d mesh state.
     */
    async rotationFlip(state: Object3dState): Promise<Object3dState>;
    /**
     * Flip the rotation of a 3d mesh state.
     *
     * @param state The state to update.
     * @param options The remaining options (`flip`).
     *
     * @returns Flip the rotation of a 3d mesh state.
     */
    async rotationFlip(state: Object3dState, options?: Omit<Mesh3dRotationFlipOptions, 'state'>): Promise<Object3dState>;
    /**
     * Flip the rotation of a 3d mesh state.
     *
     * @param options A request to reflect a 3D mesh state across its local axes.
     *
     * @returns Flip the rotation of a 3d mesh state.
     */
    async rotationFlip(options: Mesh3dRotationFlipOptions): Promise<Object3dState>;
    /**
     * Flip the rotation of a 3d mesh state.
     *
     * @param options A request to reflect a 3D mesh state across its local axes.
     *
     * @returns Flip the rotation of a 3d mesh state.
     */
    async rotationFlip(...args: unknown[]): Promise<Object3dState> {
        const options: Mesh3dRotationFlipOptions =
            args.length === 1 && isMesh3dRotationFlipOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ state: args[0] } as Mesh3dRotationFlipOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), state: args[0] } as Mesh3dRotationFlipOptions)
            : (() => {
                  throw new TypeError(`rotationFlip: unsupported arguments`);
              })();
        return new Mesh3dAPI(this.configuration).rotationFlip(options);
    }

    /**
     * Sample the 3d mesh's full sprite and mesh state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d mesh's full sprite and mesh state at a time.
     */
    async stateAt(time: number): Promise<Mesh3dState>;
    /**
     * Sample the 3d mesh's full sprite and mesh state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d mesh's full sprite and mesh state at a time.
     */
    async stateAt(options: Object3dStateOptions): Promise<Mesh3dState>;
    /**
     * Sample the 3d mesh's full sprite and mesh state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d mesh's full sprite and mesh state at a time.
     */
    async stateAt(...args: unknown[]): Promise<Mesh3dState> {
        const options: Object3dStateOptions =
            args.length === 1 && isObject3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return new Mesh3dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Mesh3dAPI['stateAt']>[0]);
    }

    /**
     * Sample the 3d mesh's vertices at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d mesh's vertices at a time.
     */
    async verticesAt(time: number): Promise<Vector3[]>;
    /**
     * Sample the 3d mesh's vertices at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d mesh's vertices at a time.
     */
    async verticesAt(options: Object3dTimeOptions): Promise<Vector3[]>;
    /**
     * Sample the 3d mesh's vertices at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d mesh's vertices at a time.
     */
    async verticesAt(...args: unknown[]): Promise<Vector3[]> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`verticesAt: unsupported arguments`);
              })();
        return (await new Mesh3dAPI(this.configuration).verticesAt({ ...options, object: this.value } as Parameters<Mesh3dAPI['verticesAt']>[0])).value;
    }
}
