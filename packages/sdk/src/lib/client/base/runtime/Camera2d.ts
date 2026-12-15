import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { Camera2dAPI } from '../../../api/Camera2dAPI';
import type { Camera2dInput } from '../../../models/Camera2dInput';
import type { Camera2dState } from '../../../models/Camera2dState';
import type { Camera2dStateOptions } from '../../options';
import { isCamera2dStateOptions } from '../../options';

/**
 * The abstract osbClient `Camera2d` base client.
 */
export abstract class Camera2d implements Disposable {
    /** Creates a new `Camera2d` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: Camera2dAPI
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
