import { Camera2dAPI } from '../../api/Camera2dAPI';
import type { Camera2dInput } from '../../models/Camera2dInput';
import type { Camera2dState } from '../../models/Camera2dState';
import type { Camera2dStateOptions } from '../options';
import { isCamera2dStateOptions } from '../options';

/**
 * The osbClient `Camera2d` client.
 */
export class Camera2d {
    /**
     * Creates a new `Camera2d` client.
     */
    constructor(private readonly api: Camera2dAPI) {}

    /**
     * Returns whether `value` is a `Camera2d` instance.
     */
    static instanceOf(value: unknown): value is Camera2d {
        return value instanceof Camera2d;
    }

    /**
     * Create an empty 2D camera value to keyframe in a scene.
     *
     * @returns A new 2D camera value
     */
    async create(): Promise<Camera2dInput> {
        return this.api.create();
    }

    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * @param camera The camera to sample.
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 2D camera
     */
    async stateAt(camera: Camera2dInput, time: number): Promise<Camera2dState>;
    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * @param options A request to sample a 2D camera.
     *
     * @returns The sampled 2D camera
     */
    async stateAt(options: Camera2dStateOptions): Promise<Camera2dState>;
    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * @param options A request to sample a 2D camera.
     *
     * @returns The sampled 2D camera
     */
    async stateAt(optionsOrCamera?: Camera2dStateOptions | Camera2dInput, time?: number): Promise<Camera2dState> {
        const options: Camera2dStateOptions = isCamera2dStateOptions(optionsOrCamera)
            ? optionsOrCamera
            : ({ camera: optionsOrCamera, time: time } as Camera2dStateOptions);
        return this.api.stateAt(options);
    }
}
