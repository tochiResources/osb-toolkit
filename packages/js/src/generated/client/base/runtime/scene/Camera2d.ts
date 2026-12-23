import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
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
import type { Vector2 } from '../../../../models/core/Vector2';
import type { WorldDofResult } from '../../../../models/api/scene/WorldDofResult';
import type { Camera2dConfigureOptions, Camera2dDistanceOptions, Camera2dStateOptions, Camera2dTimeOptions } from '../../../options';
import { isCamera2dDistanceOptions, isCamera2dStateOptions, isCamera2dTimeOptions } from '../../../options';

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
    protected createValueClient(tag: string, _value: unknown): unknown {
        throw new Error(`Unsupported runtime value client: ${tag}`);
    }

    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 2D camera
     */
    stateAt(time: number): Camera2dState;
    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * @param options A request to sample a 2D camera.
     *
     * @returns The sampled 2D camera
     */
    stateAt(options: Camera2dStateOptions): Camera2dState;
    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * @param options A request to sample a 2D camera.
     *
     * @returns The sampled 2D camera
     */
    stateAt(...args: unknown[]): Camera2dState {
        const options: Camera2dStateOptions =
            args.length === 1 && isCamera2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera2dAPI(this.configuration).stateAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['stateAt']>[0]));
    }

    /**
     * Sample the 2d camera's anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's anchor at a time.
     */
    anchorAt(time: number): Vector2;
    /**
     * Sample the 2d camera's anchor at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's anchor at a time.
     */
    anchorAt(options: Camera2dTimeOptions): Vector2;
    /**
     * Sample the 2d camera's anchor at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's anchor at a time.
     */
    anchorAt(...args: unknown[]): Vector2 {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera2dAPI(this.configuration).anchorAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['anchorAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's color at a time.
     */
    colorAt(time: number): Color4;
    /**
     * Sample the 2d camera's color at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's color at a time.
     */
    colorAt(options: Camera2dTimeOptions): Color4;
    /**
     * Sample the 2d camera's color at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's color at a time.
     */
    colorAt(...args: unknown[]): Color4 {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`colorAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera2dAPI(this.configuration).colorAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['colorAt']>[0])).value;
    }

    /**
     * Set the 2d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 2d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configure(options: Camera2dConfigureOptions): Camera2dInfo {
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera2dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Camera2dAPI['configure']>[0]));
    }

    /**
     * Sample depth-of-field opacity and blur for a 2d camera distance.
     *
     * @param distance The distance in world units.
     *
     * @returns Sample depth-of-field opacity and blur for a 2d camera distance.
     */
    dofAt(distance: number): WorldDofResult;
    /**
     * Sample depth-of-field opacity and blur for a 2d camera distance.
     *
     * @param options A 2D camera distance query for DOF/LOD sampling.
     *
     * @returns Sample depth-of-field opacity and blur for a 2d camera distance.
     */
    dofAt(options: Camera2dDistanceOptions): WorldDofResult;
    /**
     * Sample depth-of-field opacity and blur for a 2d camera distance.
     *
     * @param options A 2D camera distance query for DOF/LOD sampling.
     *
     * @returns Sample depth-of-field opacity and blur for a 2d camera distance.
     */
    dofAt(...args: unknown[]): WorldDofResult {
        const options: Camera2dDistanceOptions =
            args.length === 1 && isCamera2dDistanceOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ distance: args[0] } as Camera2dDistanceOptions)
            : (() => {
                  throw new TypeError(`dofAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera2dAPI(this.configuration).dofAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['dofAt']>[0]));
    }

    /**
     * Return the 2d camera's identity, transform and projection information.
     *
     * @returns Return the 2d camera's identity, transform and projection information.
     */
    info(): Camera2dInfo {
        return new Camera2dAPI(this.configuration).info({ camera: this.value } as Parameters<Camera2dAPI['info']>[0]);
    }

    /**
     * Select the 2d camera LOD level for a distance.
     *
     * @param distance The distance in world units.
     *
     * @returns Select the 2d camera LOD level for a distance.
     */
    lodAt(distance: number): LodSampleResult;
    /**
     * Select the 2d camera LOD level for a distance.
     *
     * @param options A 2D camera distance query for DOF/LOD sampling.
     *
     * @returns Select the 2d camera LOD level for a distance.
     */
    lodAt(options: Camera2dDistanceOptions): LodSampleResult;
    /**
     * Select the 2d camera LOD level for a distance.
     *
     * @param options A 2D camera distance query for DOF/LOD sampling.
     *
     * @returns Select the 2d camera LOD level for a distance.
     */
    lodAt(...args: unknown[]): LodSampleResult {
        const options: Camera2dDistanceOptions =
            args.length === 1 && isCamera2dDistanceOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ distance: args[0] } as Camera2dDistanceOptions)
            : (() => {
                  throw new TypeError(`lodAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera2dAPI(this.configuration).lodAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['lodAt']>[0]));
    }

    /**
     * Sample the 2d camera's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's opacity at a time.
     */
    opacityAt(time: number): number;
    /**
     * Sample the 2d camera's opacity at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's opacity at a time.
     */
    opacityAt(options: Camera2dTimeOptions): number;
    /**
     * Sample the 2d camera's opacity at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's opacity at a time.
     */
    opacityAt(...args: unknown[]): number {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`opacityAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera2dAPI(this.configuration).opacityAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['opacityAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's position at a time.
     */
    positionAt(time: number): Vector2;
    /**
     * Sample the 2d camera's position at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's position at a time.
     */
    positionAt(options: Camera2dTimeOptions): Vector2;
    /**
     * Sample the 2d camera's position at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's position at a time.
     */
    positionAt(...args: unknown[]): Vector2 {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`positionAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera2dAPI(this.configuration).positionAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['positionAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's rotation at a time.
     */
    rotationAt(time: number): number;
    /**
     * Sample the 2d camera's rotation at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's rotation at a time.
     */
    rotationAt(options: Camera2dTimeOptions): number;
    /**
     * Sample the 2d camera's rotation at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's rotation at a time.
     */
    rotationAt(...args: unknown[]): number {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera2dAPI(this.configuration).rotationAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['rotationAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's world position at a time.
     */
    worldPositionAt(time: number): Vector2;
    /**
     * Sample the 2d camera's world position at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's world position at a time.
     */
    worldPositionAt(options: Camera2dTimeOptions): Vector2;
    /**
     * Sample the 2d camera's world position at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's world position at a time.
     */
    worldPositionAt(...args: unknown[]): Vector2 {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldPositionAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera2dAPI(this.configuration).worldPositionAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['worldPositionAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's world rotation at a time.
     */
    worldRotationAt(time: number): number;
    /**
     * Sample the 2d camera's world rotation at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's world rotation at a time.
     */
    worldRotationAt(options: Camera2dTimeOptions): number;
    /**
     * Sample the 2d camera's world rotation at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's world rotation at a time.
     */
    worldRotationAt(...args: unknown[]): number {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldRotationAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera2dAPI(this.configuration).worldRotationAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['worldRotationAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's zoom at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's zoom at a time.
     */
    zoomAt(time: number): Vector2;
    /**
     * Sample the 2d camera's zoom at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's zoom at a time.
     */
    zoomAt(options: Camera2dTimeOptions): Vector2;
    /**
     * Sample the 2d camera's zoom at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's zoom at a time.
     */
    zoomAt(...args: unknown[]): Vector2 {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`zoomAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera2dAPI(this.configuration).zoomAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['zoomAt']>[0])).value;
    }
}
