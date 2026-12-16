import type { Configuration } from '../../../../runtime';
import { Camera3dAPI } from '../../../../api/scene/Camera3dAPI';
import type { Camera3d as Camera3dModel } from '../../../../models/scene/Camera3d';
import type { Camera3dKind } from '../../../../models/scene/Camera3dKind';
import type { Camera3dState } from '../../../../models/scene/Camera3dState';
import type { Matrix4 } from '../../../../models/core/Matrix4';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Vector4 } from '../../../../models/core/Vector4';
import type { Camera3dCreateOptions, Camera3dLinearizeZOptions, Camera3dOpacityAtOptions, Camera3dStateOptions, Camera3dToScreenSpaceOptions } from '../../../options';
import { isCamera3dCreateOptions, isCamera3dLinearizeZOptions, isCamera3dOpacityAtOptions, isCamera3dStateOptions, isCamera3dToScreenSpaceOptions } from '../../../options';

/**
 * The stateless osbClient `Camera3d` base client.
 */
export abstract class Camera3d {
    /** The stateless native bridge configuration resolved by the `Camera3d` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Camera3d` must be bound to a stateless native bridge.');
    }

    /** The generated `Camera3d` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Camera3d` must be bound to a stateless native bridge.');
    }

    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @returns A new 3D camera value
     */
    static async create(): Promise<Camera3dModel>;
    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @param kind The camera projection (default perspective).
     *
     * @returns A new 3D camera value
     */
    static async create(kind: Camera3dKind | null): Promise<Camera3dModel>;
    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @param options Create an empty 3D camera value of the requested kind.
     *
     * @returns A new 3D camera value
     */
    static async create(options: Camera3dCreateOptions): Promise<Camera3dModel>;
    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @param options Create an empty 3D camera value of the requested kind.
     *
     * @returns A new 3D camera value
     */
    static async create(optionsOrKind?: Camera3dCreateOptions | Camera3dKind | null): Promise<Camera3dModel> {
        const options: Camera3dCreateOptions = isCamera3dCreateOptions(optionsOrKind)
            ? optionsOrKind
            : ({ kind: optionsOrKind } as Camera3dCreateOptions);
        return new Camera3dAPI(this.configuration).create(options);
    }

    /**
     * Linearize a normalized device depth value through the camera's clip planes.
     *
     * @param camera The sampled camera state.
     * @param z The normalized device depth.
     *
     * @returns The linearized depth
     */
    static async linearizeZ(camera: Camera3dState, z: number): Promise<number>;
    /**
     * Linearize a normalized device depth value through the camera's clip planes.
     *
     * @param options Linearize a normalized device depth value through the camera's clip planes.
     *
     * @returns The linearized depth
     */
    static async linearizeZ(options: Camera3dLinearizeZOptions): Promise<number>;
    /**
     * Linearize a normalized device depth value through the camera's clip planes.
     *
     * @param options Linearize a normalized device depth value through the camera's clip planes.
     *
     * @returns The linearized depth
     */
    static async linearizeZ(optionsOrCamera?: Camera3dLinearizeZOptions | Camera3dState, z?: number): Promise<number> {
        const options: Camera3dLinearizeZOptions = isCamera3dLinearizeZOptions(optionsOrCamera)
            ? optionsOrCamera
            : ({ camera: optionsOrCamera, z: z } as Camera3dLinearizeZOptions);
        return (await new Camera3dAPI(this.configuration).linearizeZ(options)).value;
    }

    /**
     * Evaluate the camera's near/far distance fade opacity at a depth.
     *
     * @param camera The sampled camera state.
     * @param distance The projected `w` distance.
     *
     * @returns The distance fade opacity
     */
    static async opacityAt(camera: Camera3dState, distance: number): Promise<number>;
    /**
     * Evaluate the camera's near/far distance fade opacity at a depth.
     *
     * @param options Evaluate the camera's near/far distance fade opacity at a depth.
     *
     * @returns The distance fade opacity
     */
    static async opacityAt(options: Camera3dOpacityAtOptions): Promise<number>;
    /**
     * Evaluate the camera's near/far distance fade opacity at a depth.
     *
     * @param options Evaluate the camera's near/far distance fade opacity at a depth.
     *
     * @returns The distance fade opacity
     */
    static async opacityAt(optionsOrCamera?: Camera3dOpacityAtOptions | Camera3dState, distance?: number): Promise<number> {
        const options: Camera3dOpacityAtOptions = isCamera3dOpacityAtOptions(optionsOrCamera)
            ? optionsOrCamera
            : ({ camera: optionsOrCamera, distance: distance } as Camera3dOpacityAtOptions);
        return (await new Camera3dAPI(this.configuration).opacityAt(options)).value;
    }

    /**
     * Sample a 3D camera's projection and view state at a time.
     *
     * @param camera The camera to sample.
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 3D camera
     */
    static async stateAt(camera: Camera3dModel, time: number): Promise<Camera3dState>;
    /**
     * Sample a 3D camera's projection and view state at a time.
     *
     * @param options A request to sample a 3D camera.
     *
     * @returns The sampled 3D camera
     */
    static async stateAt(options: Camera3dStateOptions): Promise<Camera3dState>;
    /**
     * Sample a 3D camera's projection and view state at a time.
     *
     * @param options A request to sample a 3D camera.
     *
     * @returns The sampled 3D camera
     */
    static async stateAt(optionsOrCamera?: Camera3dStateOptions | Camera3dModel, time?: number): Promise<Camera3dState> {
        const options: Camera3dStateOptions = isCamera3dStateOptions(optionsOrCamera)
            ? optionsOrCamera
            : ({ camera: optionsOrCamera, time: time } as Camera3dStateOptions);
        return new Camera3dAPI(this.configuration).stateAt(options);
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
    static async toScreenSpace(camera: Camera3dState, point: Vector3, transform: Matrix4): Promise<Vector4>;
    /**
     * Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @param options Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @returns The projected screen-space point `(x, y, depth, w)`
     */
    static async toScreenSpace(options: Camera3dToScreenSpaceOptions): Promise<Vector4>;
    /**
     * Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @param options Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @returns The projected screen-space point `(x, y, depth, w)`
     */
    static async toScreenSpace(optionsOrCamera?: Camera3dToScreenSpaceOptions | Camera3dState, point?: Vector3, transform?: Matrix4): Promise<Vector4> {
        const options: Camera3dToScreenSpaceOptions = isCamera3dToScreenSpaceOptions(optionsOrCamera)
            ? optionsOrCamera
            : ({ camera: optionsOrCamera, point: point, transform: transform } as Camera3dToScreenSpaceOptions);
        return new Camera3dAPI(this.configuration).toScreenSpace(options);
    }
}
