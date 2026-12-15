import { Camera3dAPI } from '../../api/Camera3dAPI';
import type { Camera3dInput } from '../../models/Camera3dInput';
import type { Camera3dKind } from '../../models/Camera3dKind';
import type { Camera3dState } from '../../models/Camera3dState';
import type { Matrix4 } from '../../models/Matrix4';
import type { Vector3 } from '../../models/Vector3';
import type { Vector4 } from '../../models/Vector4';
import type { Camera3dCreateOptions, Camera3dLinearizeZOptions, Camera3dOpacityAtOptions, Camera3dStateOptions, Camera3dToScreenSpaceOptions } from '../options';
import { isCamera3dCreateOptions, isCamera3dLinearizeZOptions, isCamera3dOpacityAtOptions, isCamera3dStateOptions, isCamera3dToScreenSpaceOptions } from '../options';

/**
 * The osbClient `Camera3d` client.
 */
export class Camera3d {
    /**
     * Creates a new `Camera3d` client.
     */
    constructor(private readonly api: Camera3dAPI) {}

    /**
     * Returns whether `value` is a `Camera3d` instance.
     */
    static instanceOf(value: unknown): value is Camera3d {
        return value instanceof Camera3d;
    }

    /**
     * A new 3D camera value
     *
     * @returns A new 3D camera value
     */
    async create(): Promise<Camera3dInput>;
    /**
     * A new 3D camera value
     *
     * @param kind The `kind` value.
     *
     * @returns A new 3D camera value
     */
    async create(kind: Camera3dKind | null): Promise<Camera3dInput>;
    /**
     * A new 3D camera value
     *
     * @param options A `Camera3d.create` request.
     *
     * @returns A new 3D camera value
     */
    async create(options: Camera3dCreateOptions): Promise<Camera3dInput>;
    /**
     * A new 3D camera value
     *
     * @param options A `Camera3d.create` request.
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
     * The linearized depth
     *
     * @param camera The sampled camera state.
     * @param z The normalized device depth.
     *
     * @returns The linearized depth
     */
    async linearizeZ(camera: Camera3dState, z: number): Promise<number>;
    /**
     * The linearized depth
     *
     * @param options A `Camera3d.linearizeZ` request.
     *
     * @returns The linearized depth
     */
    async linearizeZ(options: Camera3dLinearizeZOptions): Promise<number>;
    /**
     * The linearized depth
     *
     * @param options A `Camera3d.linearizeZ` request.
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
     * The distance fade opacity
     *
     * @param camera The sampled camera state.
     * @param distance The projected `w` distance.
     *
     * @returns The distance fade opacity
     */
    async opacityAt(camera: Camera3dState, distance: number): Promise<number>;
    /**
     * The distance fade opacity
     *
     * @param options A `Camera3d.opacityAt` request.
     *
     * @returns The distance fade opacity
     */
    async opacityAt(options: Camera3dOpacityAtOptions): Promise<number>;
    /**
     * The distance fade opacity
     *
     * @param options A `Camera3d.opacityAt` request.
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
     * The sampled 3D camera
     *
     * @param camera The camera to sample.
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 3D camera
     */
    async stateAt(camera: Camera3dInput, time: number): Promise<Camera3dState>;
    /**
     * The sampled 3D camera
     *
     * @param options A request to sample a 3D camera.
     *
     * @returns The sampled 3D camera
     */
    async stateAt(options: Camera3dStateOptions): Promise<Camera3dState>;
    /**
     * The sampled 3D camera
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
     * The projected screen-space point `(x, y, depth, w)`
     *
     * @param camera The sampled camera state.
     * @param point The world-space point to project.
     * @param transform The world-view-projection transform.
     *
     * @returns The projected screen-space point `(x, y, depth, w)`
     */
    async toScreenSpace(camera: Camera3dState, point: Vector3, transform: Matrix4): Promise<Vector4>;
    /**
     * The projected screen-space point `(x, y, depth, w)`
     *
     * @param options A `Camera3d.toScreenSpace` request.
     *
     * @returns The projected screen-space point `(x, y, depth, w)`
     */
    async toScreenSpace(options: Camera3dToScreenSpaceOptions): Promise<Vector4>;
    /**
     * The projected screen-space point `(x, y, depth, w)`
     *
     * @param options A `Camera3d.toScreenSpace` request.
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
