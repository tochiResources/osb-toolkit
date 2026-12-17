import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Camera2dAPI } from '../../../../api/scene/Camera2dAPI';
import { Node2d as Node2dBase } from '../storyboard/Node2d';
import type { Camera2d as Camera2dModel } from '../../../../models/scene/Camera2d';
import type { Camera2dInfo } from '../../../../models/scene/Camera2dInfo';
import type { Camera2dState } from '../../../../models/scene/Camera2dState';
import type { Color4 } from '../../../../models/color/Color4';
import type { LodSampleResult } from '../../../../models/api/media/LodSampleResult';
import type { Node2d } from '../../../../models/storyboard/Node2d';
import type { Object2d } from '../../../../models/storyboard/Object2d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { OsbOrigin } from '../../../../models/core/OsbOrigin';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { WorldDofResult } from '../../../../models/api/scene/WorldDofResult';
import type { Camera2dConfigureOptions, Camera2dDistanceOptions, Camera2dStateOptions, Camera2dTimeOptions } from '../../../options';
import { isCamera2dConfigureOptions, isCamera2dDistanceOptions, isCamera2dStateOptions, isCamera2dTimeOptions } from '../../../options';

/**
 * The abstract osbClient `Camera2d` base client.
 */
export abstract class Camera2d extends Node2dBase implements Disposable {
    /** Creates a new `Camera2d` base client. */
    constructor(
        configuration: Configuration,
        value: Camera2dModel
    ) {
        super(configuration, value as never);
    }

    declare readonly value: Camera2dModel & Node2d & Object2d;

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
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 2D camera
     */
    async stateAt(time: number): Promise<Camera2dState>;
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
    async stateAt(optionsOrTime?: Camera2dStateOptions | number): Promise<Camera2dState> {
        const options: Camera2dStateOptions = isCamera2dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera2dStateOptions);
        return new Camera2dAPI(this.configuration).stateAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['stateAt']>[0]);
    }

    /**
     * Sample the 2d camera's anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's anchor at a time.
     */
    async anchorAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2d camera's anchor at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's anchor at a time.
     */
    async anchorAt(options: Camera2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2d camera's anchor at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's anchor at a time.
     */
    async anchorAt(optionsOrTime?: Camera2dTimeOptions | number): Promise<Vector2> {
        const options: Camera2dTimeOptions = isCamera2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera2dTimeOptions);
        return (await new Camera2dAPI(this.configuration).anchorAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['anchorAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's color at a time.
     */
    async colorAt(time: number): Promise<Color4>;
    /**
     * Sample the 2d camera's color at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's color at a time.
     */
    async colorAt(options: Camera2dTimeOptions): Promise<Color4>;
    /**
     * Sample the 2d camera's color at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's color at a time.
     */
    async colorAt(optionsOrTime?: Camera2dTimeOptions | number): Promise<Color4> {
        const options: Camera2dTimeOptions = isCamera2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera2dTimeOptions);
        return (await new Camera2dAPI(this.configuration).colorAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['colorAt']>[0])).value;
    }

    /**
     * Configure the 2d camera's state and return its information.
     *
     * @returns Configure the 2d camera's state and return its information.
     */
    async configure(options: Camera2dConfigureOptions): Promise<Camera2dInfo> {
        return new Camera2dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Camera2dAPI['configure']>[0]);
    }

    /**
     * Sample depth-of-field opacity and blur for a 2d camera distance.
     *
     * @param distance The distance in world units.
     *
     * @returns Sample depth-of-field opacity and blur for a 2d camera distance.
     */
    async dofAt(distance: number): Promise<WorldDofResult>;
    /**
     * Sample depth-of-field opacity and blur for a 2d camera distance.
     *
     * @param options A 2D camera distance query for DOF/LOD sampling.
     *
     * @returns Sample depth-of-field opacity and blur for a 2d camera distance.
     */
    async dofAt(options: Camera2dDistanceOptions): Promise<WorldDofResult>;
    /**
     * Sample depth-of-field opacity and blur for a 2d camera distance.
     *
     * @param options A 2D camera distance query for DOF/LOD sampling.
     *
     * @returns Sample depth-of-field opacity and blur for a 2d camera distance.
     */
    async dofAt(optionsOrDistance?: Camera2dDistanceOptions | number): Promise<WorldDofResult> {
        const options: Camera2dDistanceOptions = isCamera2dDistanceOptions(optionsOrDistance)
            ? optionsOrDistance
            : ({ distance: optionsOrDistance } as Camera2dDistanceOptions);
        return new Camera2dAPI(this.configuration).dofAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['dofAt']>[0]);
    }

    /**
     * Return the 2d camera's identity, transform and projection information.
     *
     * @returns Return the 2d camera's identity, transform and projection information.
     */
    async info(): Promise<Camera2dInfo> {
        return new Camera2dAPI(this.configuration).info({ camera: this.value } as Parameters<Camera2dAPI['info']>[0]);
    }

    /**
     * Select the 2d camera LOD level for a distance.
     *
     * @param distance The distance in world units.
     *
     * @returns Select the 2d camera LOD level for a distance.
     */
    async lodAt(distance: number): Promise<LodSampleResult>;
    /**
     * Select the 2d camera LOD level for a distance.
     *
     * @param options A 2D camera distance query for DOF/LOD sampling.
     *
     * @returns Select the 2d camera LOD level for a distance.
     */
    async lodAt(options: Camera2dDistanceOptions): Promise<LodSampleResult>;
    /**
     * Select the 2d camera LOD level for a distance.
     *
     * @param options A 2D camera distance query for DOF/LOD sampling.
     *
     * @returns Select the 2d camera LOD level for a distance.
     */
    async lodAt(optionsOrDistance?: Camera2dDistanceOptions | number): Promise<LodSampleResult> {
        const options: Camera2dDistanceOptions = isCamera2dDistanceOptions(optionsOrDistance)
            ? optionsOrDistance
            : ({ distance: optionsOrDistance } as Camera2dDistanceOptions);
        return new Camera2dAPI(this.configuration).lodAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['lodAt']>[0]);
    }

    /**
     * Sample the 2d camera's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's opacity at a time.
     */
    async opacityAt(time: number): Promise<number>;
    /**
     * Sample the 2d camera's opacity at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's opacity at a time.
     */
    async opacityAt(options: Camera2dTimeOptions): Promise<number>;
    /**
     * Sample the 2d camera's opacity at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's opacity at a time.
     */
    async opacityAt(optionsOrTime?: Camera2dTimeOptions | number): Promise<number> {
        const options: Camera2dTimeOptions = isCamera2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera2dTimeOptions);
        return (await new Camera2dAPI(this.configuration).opacityAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['opacityAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's position at a time.
     */
    async positionAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2d camera's position at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's position at a time.
     */
    async positionAt(options: Camera2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2d camera's position at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's position at a time.
     */
    async positionAt(optionsOrTime?: Camera2dTimeOptions | number): Promise<Vector2> {
        const options: Camera2dTimeOptions = isCamera2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera2dTimeOptions);
        return (await new Camera2dAPI(this.configuration).positionAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['positionAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's rotation at a time.
     */
    async rotationAt(time: number): Promise<number>;
    /**
     * Sample the 2d camera's rotation at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's rotation at a time.
     */
    async rotationAt(options: Camera2dTimeOptions): Promise<number>;
    /**
     * Sample the 2d camera's rotation at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's rotation at a time.
     */
    async rotationAt(optionsOrTime?: Camera2dTimeOptions | number): Promise<number> {
        const options: Camera2dTimeOptions = isCamera2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera2dTimeOptions);
        return (await new Camera2dAPI(this.configuration).rotationAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['rotationAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's world position at a time.
     */
    async worldPositionAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2d camera's world position at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's world position at a time.
     */
    async worldPositionAt(options: Camera2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2d camera's world position at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's world position at a time.
     */
    async worldPositionAt(optionsOrTime?: Camera2dTimeOptions | number): Promise<Vector2> {
        const options: Camera2dTimeOptions = isCamera2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera2dTimeOptions);
        return (await new Camera2dAPI(this.configuration).worldPositionAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['worldPositionAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's world rotation at a time.
     */
    async worldRotationAt(time: number): Promise<number>;
    /**
     * Sample the 2d camera's world rotation at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's world rotation at a time.
     */
    async worldRotationAt(options: Camera2dTimeOptions): Promise<number>;
    /**
     * Sample the 2d camera's world rotation at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's world rotation at a time.
     */
    async worldRotationAt(optionsOrTime?: Camera2dTimeOptions | number): Promise<number> {
        const options: Camera2dTimeOptions = isCamera2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera2dTimeOptions);
        return (await new Camera2dAPI(this.configuration).worldRotationAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['worldRotationAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's zoom at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's zoom at a time.
     */
    async zoomAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2d camera's zoom at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's zoom at a time.
     */
    async zoomAt(options: Camera2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2d camera's zoom at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's zoom at a time.
     */
    async zoomAt(optionsOrTime?: Camera2dTimeOptions | number): Promise<Vector2> {
        const options: Camera2dTimeOptions = isCamera2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera2dTimeOptions);
        return (await new Camera2dAPI(this.configuration).zoomAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['zoomAt']>[0])).value;
    }
}
