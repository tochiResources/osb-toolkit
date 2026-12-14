import { Camera3dAPI } from '../../api/Camera3dAPI';
import type { Camera3dInput } from '../../models/Camera3dInput';
import type { Camera3dKind } from '../../models/Camera3dKind';
import type { Camera3dState } from '../../models/Camera3dState';
import type { Camera3dCreateOptions, Camera3dStateOptions } from '../options';
import { isCamera3dCreateOptions, isCamera3dStateOptions } from '../options';

/**
 * The clean `Camera3d` client.
 */
export class Camera3d {
    constructor(private readonly api: Camera3dAPI) {}

    static instanceOf(value: unknown): value is Camera3d {
        return value instanceof Camera3d;
    }

    /**
     * A `Camera3d.create` request.
     *
     * @returns A new 3D camera value
     */
    async create(): Promise<Camera3dInput>;
    /**
     * A `Camera3d.create` request.
     *
     * @param kind The camera projection (default perspective).
     *
     * @returns A new 3D camera value
     */
    async create(kind: Camera3dKind | null): Promise<Camera3dInput>;
    /**
     * A `Camera3d.create` request.
     *
     * @param options A `Camera3d.create` request.
     *
     * @returns A new 3D camera value
     */
    async create(options: Camera3dCreateOptions): Promise<Camera3dInput>;
    async create(optionsOrKind?: Camera3dCreateOptions | Camera3dKind | null): Promise<Camera3dInput> {
        const options: Camera3dCreateOptions = isCamera3dCreateOptions(optionsOrKind)
            ? optionsOrKind
            : ({ kind: optionsOrKind } as Camera3dCreateOptions);
        return this.api.create(options);
    }

    /**
     * A request to sample a 3D camera.
     *
     * @param camera The camera to sample.
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 3D camera
     */
    async stateAt(camera: Camera3dInput, time: number): Promise<Camera3dState>;
    /**
     * A request to sample a 3D camera.
     *
     * @param options A request to sample a 3D camera.
     *
     * @returns The sampled 3D camera
     */
    async stateAt(options: Camera3dStateOptions): Promise<Camera3dState>;
    async stateAt(optionsOrCamera?: Camera3dStateOptions | Camera3dInput, time?: number): Promise<Camera3dState> {
        const options: Camera3dStateOptions = isCamera3dStateOptions(optionsOrCamera)
            ? optionsOrCamera
            : ({ camera: optionsOrCamera, time: time } as Camera3dStateOptions);
        return this.api.stateAt(options);
    }
}
