import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { Camera3dAPI } from '../../../api/Camera3dAPI';
import type { Camera3dInput } from '../../../models/Camera3dInput';
import type { Camera3dKind } from '../../../models/Camera3dKind';
import type { Camera3dState } from '../../../models/Camera3dState';
import type { Matrix4 } from '../../../models/Matrix4';
import type { Vector3 } from '../../../models/Vector3';
import type { Vector4 } from '../../../models/Vector4';
import type { Camera3dCreateOptions, Camera3dLinearizeZOptions, Camera3dOpacityAtOptions, Camera3dStateOptions, Camera3dToScreenSpaceOptions } from '../../options';
import { isCamera3dCreateOptions, isCamera3dLinearizeZOptions, isCamera3dOpacityAtOptions, isCamera3dStateOptions, isCamera3dToScreenSpaceOptions } from '../../options';

/**
 * The abstract osbClient `Camera3d` base client.
 */
export abstract class Camera3d implements Disposable {
    /** Creates a new `Camera3d` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: Camera3dAPI
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @returns A new 3D camera value
     */
    async create(): Promise<Camera3dInput>;
    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @param kind The camera projection (default perspective).
     *
     * @returns A new 3D camera value
     */
    async create(kind: Camera3dKind | null): Promise<Camera3dInput>;
    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @param options Create an empty 3D camera value of the requested kind.
     *
     * @returns A new 3D camera value
     */
    async create(options: Camera3dCreateOptions): Promise<Camera3dInput>;
    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @param options Create an empty 3D camera value of the requested kind.
     *
     * @returns A new 3D camera value
     */
    async create(optionsOrKind?: Camera3dCreateOptions | Camera3dKind | null): Promise<Camera3dInput> {
        const options: Camera3dCreateOptions = isCamera3dCreateOptions(optionsOrKind)
            ? optionsOrKind
            : ({ kind: optionsOrKind } as Camera3dCreateOptions);
        return this.api.create(options);
    }

    /**
     * Linearize a normalized device depth value through the camera's clip planes.
     *
     * @param camera The sampled camera state.
     * @param z The normalized device depth.
     *
     * @returns The linearized depth
     */
    async linearizeZ(camera: Camera3dState, z: number): Promise<number>;
    /**
     * Linearize a normalized device depth value through the camera's clip planes.
     *
     * @param options Linearize a normalized device depth value through the camera's clip planes.
     *
     * @returns The linearized depth
     */
    async linearizeZ(options: Camera3dLinearizeZOptions): Promise<number>;
    /**
     * Linearize a normalized device depth value through the camera's clip planes.
     *
     * @param options Linearize a normalized device depth value through the camera's clip planes.
     *
     * @returns The linearized depth
     */
    async linearizeZ(optionsOrCamera?: Camera3dLinearizeZOptions | Camera3dState, z?: number): Promise<number> {
        const options: Camera3dLinearizeZOptions = isCamera3dLinearizeZOptions(optionsOrCamera)
            ? optionsOrCamera
            : ({ camera: optionsOrCamera, z: z } as Camera3dLinearizeZOptions);
        return (await this.api.linearizeZ(options)).value;
    }

    /**
     * Evaluate the camera's near/far distance fade opacity at a depth.
     *
     * @param camera The sampled camera state.
     * @param distance The projected `w` distance.
     *
     * @returns The distance fade opacity
     */
    async opacityAt(camera: Camera3dState, distance: number): Promise<number>;
    /**
     * Evaluate the camera's near/far distance fade opacity at a depth.
     *
     * @param options Evaluate the camera's near/far distance fade opacity at a depth.
     *
     * @returns The distance fade opacity
     */
    async opacityAt(options: Camera3dOpacityAtOptions): Promise<number>;
    /**
     * Evaluate the camera's near/far distance fade opacity at a depth.
     *
     * @param options Evaluate the camera's near/far distance fade opacity at a depth.
     *
     * @returns The distance fade opacity
     */
    async opacityAt(optionsOrCamera?: Camera3dOpacityAtOptions | Camera3dState, distance?: number): Promise<number> {
        const options: Camera3dOpacityAtOptions = isCamera3dOpacityAtOptions(optionsOrCamera)
            ? optionsOrCamera
            : ({ camera: optionsOrCamera, distance: distance } as Camera3dOpacityAtOptions);
        return (await this.api.opacityAt(options)).value;
    }

    /**
     * Sample a 3D camera's projection and view state at a time.
     *
     * @param camera The camera to sample.
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 3D camera
     */
    async stateAt(camera: Camera3dInput, time: number): Promise<Camera3dState>;
    /**
     * Sample a 3D camera's projection and view state at a time.
     *
     * @param options A request to sample a 3D camera.
     *
     * @returns The sampled 3D camera
     */
    async stateAt(options: Camera3dStateOptions): Promise<Camera3dState>;
    /**
     * Sample a 3D camera's projection and view state at a time.
     *
     * @param options A request to sample a 3D camera.
     *
     * @returns The sampled 3D camera
     */
    async stateAt(optionsOrCamera?: Camera3dStateOptions | Camera3dInput, time?: number): Promise<Camera3dState> {
        const options: Camera3dStateOptions = isCamera3dStateOptions(optionsOrCamera)
            ? optionsOrCamera
            : ({ camera: optionsOrCamera, time: time } as Camera3dStateOptions);
        return this.api.stateAt(options);
    }

    /**
     * Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @param camera The sampled camera state.
     * @param point The world-space point to project.
     * @param transform The world-view-projection transform.
     *
     * @returns The projected screen-space point `(x, y, depth, w)`
     */
    async toScreenSpace(camera: Camera3dState, point: Vector3, transform: Matrix4): Promise<Vector4>;
    /**
     * Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @param options Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @returns The projected screen-space point `(x, y, depth, w)`
     */
    async toScreenSpace(options: Camera3dToScreenSpaceOptions): Promise<Vector4>;
    /**
     * Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @param options Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @returns The projected screen-space point `(x, y, depth, w)`
     */
    async toScreenSpace(optionsOrCamera?: Camera3dToScreenSpaceOptions | Camera3dState, point?: Vector3, transform?: Matrix4): Promise<Vector4> {
        const options: Camera3dToScreenSpaceOptions = isCamera3dToScreenSpaceOptions(optionsOrCamera)
            ? optionsOrCamera
            : ({ camera: optionsOrCamera, point: point, transform: transform } as Camera3dToScreenSpaceOptions);
        return this.api.toScreenSpace(options);
    }
}
