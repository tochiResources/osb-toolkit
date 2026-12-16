import type { Configuration } from '../../../../runtime';
import { Camera2dAPI } from '../../../../api/scene/Camera2dAPI';
import type { Camera2d as Camera2dModel } from '../../../../models/scene/Camera2d';
import type { Camera2dState } from '../../../../models/scene/Camera2dState';
import type { Camera2dStateOptions } from '../../../options';
import { isCamera2dStateOptions } from '../../../options';

/**
 * The stateless osbClient `Camera2d` base client.
 */
export abstract class Camera2d {
    /** The stateless native bridge configuration resolved by the `Camera2d` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Camera2d` must be bound to a stateless native bridge.');
    }

    /** The generated `Camera2d` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Camera2d` must be bound to a stateless native bridge.');
    }

    /**
     * Create an empty 2D camera value to add to a world.
     *
     * @returns A new 2D camera value
     */
    static async create(): Promise<Camera2dModel> {
        return new Camera2dAPI(this.configuration).create();
    }

    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * @param camera The camera to sample.
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 2D camera
     */
    static async stateAt(camera: Camera2dModel, time: number): Promise<Camera2dState>;
    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * @param options A request to sample a 2D camera.
     *
     * @returns The sampled 2D camera
     */
    static async stateAt(options: Camera2dStateOptions): Promise<Camera2dState>;
    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * @param options A request to sample a 2D camera.
     *
     * @returns The sampled 2D camera
     */
    static async stateAt(optionsOrCamera?: Camera2dStateOptions | Camera2dModel, time?: number): Promise<Camera2dState> {
        const options: Camera2dStateOptions = isCamera2dStateOptions(optionsOrCamera)
            ? optionsOrCamera
            : ({ camera: optionsOrCamera, time: time } as Camera2dStateOptions);
        return new Camera2dAPI(this.configuration).stateAt(options);
    }
}
