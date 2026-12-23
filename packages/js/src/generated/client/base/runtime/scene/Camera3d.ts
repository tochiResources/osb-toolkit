import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Camera3dAPI } from '../../../../api/scene/Camera3dAPI';
import { Node3d as Node3dBase } from '../storyboard/Node3d';
import type { Camera3d as Camera3dModel } from '../../../../models/scene/Camera3d';
import type { Camera3dInfo } from '../../../../models/scene/Camera3dInfo';
import type { Camera3dState } from '../../../../models/scene/Camera3dState';
import type { Color4 } from '../../../../models/color/Color4';
import type { LodSampleResult } from '../../../../models/api/media/LodSampleResult';
import type { Matrix4 } from '../../../../models/core/Matrix4';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { Object3d } from '../../../../models/storyboard/Object3d';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Vector4 } from '../../../../models/core/Vector4';
import type { WorldDofResult } from '../../../../models/api/scene/WorldDofResult';
import type { Camera3dConfigureOptions, Camera3dDistanceOptions, Camera3dLinearizeZOptions, Camera3dStateOptions, Camera3dTimeOptions, Camera3dToScreenSpaceOptions } from '../../../options';
import { isCamera3dDistanceOptions, isCamera3dLinearizeZOptions, isCamera3dStateOptions, isCamera3dTimeOptions, isCamera3dToScreenSpaceOptions } from '../../../options';

/**
 * The abstract osbClient `Camera3d` base client.
 */
export abstract class Camera3d extends Node3dBase implements Disposable {
    /** Creates a new `Camera3d` base client. */
    constructor(
        configuration: Configuration,
        value: Camera3dModel
    ) {
        super(configuration, value as never);
    }

    declare readonly value: Camera3dModel & Node3d & Object3d;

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
     * Linearize a normalized device depth value through the camera's clip planes.
     *
     * @param camera The sampled camera state.
     * @param z The normalized device depth.
     *
     * @returns The linearized depth
     */
    linearizeZ(camera: Camera3dState, z: number): number;
    /**
     * Linearize a normalized device depth value through the camera's clip planes.
     *
     * @param options Linearize a normalized device depth value through the camera's clip planes.
     *
     * @returns The linearized depth
     */
    linearizeZ(options: Camera3dLinearizeZOptions): number;
    /**
     * Linearize a normalized device depth value through the camera's clip planes.
     *
     * @param options Linearize a normalized device depth value through the camera's clip planes.
     *
     * @returns The linearized depth
     */
    linearizeZ(...args: unknown[]): number {
        const options: Camera3dLinearizeZOptions =
            args.length === 1 && isCamera3dLinearizeZOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ camera: args[0], z: args[1] } as Camera3dLinearizeZOptions)
            : (() => {
                  throw new TypeError(`linearizeZ: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera3dAPI(this.configuration).linearizeZ(options)).value;
    }

    /**
     * Sample a 3D camera's projection and view state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 3D camera
     */
    stateAt(time: number): Camera3dState;
    /**
     * Sample a 3D camera's projection and view state at a time.
     *
     * @param options A request to sample a 3D camera.
     *
     * @returns The sampled 3D camera
     */
    stateAt(options: Camera3dStateOptions): Camera3dState;
    /**
     * Sample a 3D camera's projection and view state at a time.
     *
     * @param options A request to sample a 3D camera.
     *
     * @returns The sampled 3D camera
     */
    stateAt(...args: unknown[]): Camera3dState {
        const options: Camera3dStateOptions =
            args.length === 1 && isCamera3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera3dAPI(this.configuration).stateAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['stateAt']>[0]));
    }

    /**
     * Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @param camera The sampled camera state.
     * @param transform The world-view-projection transform.
     * @param point The world-space point to project.
     *
     * @returns The projected screen-space point `(x, y, depth, w)`
     */
    toScreenSpace(camera: Camera3dState, transform: Matrix4, point: Vector3): Vector4;
    /**
     * Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @param options Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @returns The projected screen-space point `(x, y, depth, w)`
     */
    toScreenSpace(options: Camera3dToScreenSpaceOptions): Vector4;
    /**
     * Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @param options Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @returns The projected screen-space point `(x, y, depth, w)`
     */
    toScreenSpace(...args: unknown[]): Vector4 {
        const options: Camera3dToScreenSpaceOptions =
            args.length === 1 && isCamera3dToScreenSpaceOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ camera: args[0], transform: args[1], point: args[2] } as Camera3dToScreenSpaceOptions)
            : (() => {
                  throw new TypeError(`toScreenSpace: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera3dAPI(this.configuration).toScreenSpace(options));
    }

    /**
     * Sample the 3d camera's anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's anchor at a time.
     */
    anchorAt(time: number): Vector3;
    /**
     * Sample the 3d camera's anchor at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's anchor at a time.
     */
    anchorAt(options: Camera3dTimeOptions): Vector3;
    /**
     * Sample the 3d camera's anchor at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's anchor at a time.
     */
    anchorAt(...args: unknown[]): Vector3 {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera3dAPI(this.configuration).anchorAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['anchorAt']>[0])).value;
    }

    /**
     * Sample the 3d camera's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's color at a time.
     */
    colorAt(time: number): Color4;
    /**
     * Sample the 3d camera's color at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's color at a time.
     */
    colorAt(options: Camera3dTimeOptions): Color4;
    /**
     * Sample the 3d camera's color at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's color at a time.
     */
    colorAt(...args: unknown[]): Color4 {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`colorAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera3dAPI(this.configuration).colorAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['colorAt']>[0])).value;
    }

    /**
     * Set the 3d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 3d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configure(options: Camera3dConfigureOptions): Camera3dInfo {
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera3dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Camera3dAPI['configure']>[0]));
    }

    /**
     * Sample depth-of-field opacity and blur for a 3d camera distance.
     *
     * @param distance The distance in world units.
     *
     * @returns Sample depth-of-field opacity and blur for a 3d camera distance.
     */
    dofAt(distance: number): WorldDofResult;
    /**
     * Sample depth-of-field opacity and blur for a 3d camera distance.
     *
     * @param options A 3D camera distance query for DOF/LOD sampling.
     *
     * @returns Sample depth-of-field opacity and blur for a 3d camera distance.
     */
    dofAt(options: Camera3dDistanceOptions): WorldDofResult;
    /**
     * Sample depth-of-field opacity and blur for a 3d camera distance.
     *
     * @param options A 3D camera distance query for DOF/LOD sampling.
     *
     * @returns Sample depth-of-field opacity and blur for a 3d camera distance.
     */
    dofAt(...args: unknown[]): WorldDofResult {
        const options: Camera3dDistanceOptions =
            args.length === 1 && isCamera3dDistanceOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ distance: args[0] } as Camera3dDistanceOptions)
            : (() => {
                  throw new TypeError(`dofAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera3dAPI(this.configuration).dofAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['dofAt']>[0]));
    }

    /**
     * Return the 3d camera's identity, transform and projection information.
     *
     * @returns Return the 3d camera's identity, transform and projection information.
     */
    info(): Camera3dInfo {
        return new Camera3dAPI(this.configuration).info({ camera: this.value } as Parameters<Camera3dAPI['info']>[0]);
    }

    /**
     * Select the 3d camera LOD level for a distance.
     *
     * @param distance The distance in world units.
     *
     * @returns Select the 3d camera LOD level for a distance.
     */
    lodAt(distance: number): LodSampleResult;
    /**
     * Select the 3d camera LOD level for a distance.
     *
     * @param options A 3D camera distance query for DOF/LOD sampling.
     *
     * @returns Select the 3d camera LOD level for a distance.
     */
    lodAt(options: Camera3dDistanceOptions): LodSampleResult;
    /**
     * Select the 3d camera LOD level for a distance.
     *
     * @param options A 3D camera distance query for DOF/LOD sampling.
     *
     * @returns Select the 3d camera LOD level for a distance.
     */
    lodAt(...args: unknown[]): LodSampleResult {
        const options: Camera3dDistanceOptions =
            args.length === 1 && isCamera3dDistanceOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ distance: args[0] } as Camera3dDistanceOptions)
            : (() => {
                  throw new TypeError(`lodAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera3dAPI(this.configuration).lodAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['lodAt']>[0]));
    }

    /**
     * Sample the 3d camera's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's opacity at a time.
     */
    opacityAt(time: number): number;
    /**
     * Sample the 3d camera's opacity at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's opacity at a time.
     */
    opacityAt(options: Camera3dTimeOptions): number;
    /**
     * Sample the 3d camera's opacity at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's opacity at a time.
     */
    opacityAt(...args: unknown[]): number {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`opacityAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera3dAPI(this.configuration).opacityAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['opacityAt']>[0])).value;
    }

    /**
     * Sample the 3d camera's position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's position at a time.
     */
    positionAt(time: number): Vector3;
    /**
     * Sample the 3d camera's position at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's position at a time.
     */
    positionAt(options: Camera3dTimeOptions): Vector3;
    /**
     * Sample the 3d camera's position at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's position at a time.
     */
    positionAt(...args: unknown[]): Vector3 {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`positionAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera3dAPI(this.configuration).positionAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['positionAt']>[0])).value;
    }

    /**
     * Sample the 3d camera's rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's rotation at a time.
     */
    rotationAt(time: number): Vector3;
    /**
     * Sample the 3d camera's rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's rotation at a time.
     */
    rotationAt(options: Camera3dTimeOptions): Vector3;
    /**
     * Sample the 3d camera's rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's rotation at a time.
     */
    rotationAt(...args: unknown[]): Vector3 {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera3dAPI(this.configuration).rotationAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['rotationAt']>[0])).value;
    }

    /**
     * Sample the 3d camera's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's world position at a time.
     */
    worldPositionAt(time: number): Vector3;
    /**
     * Sample the 3d camera's world position at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's world position at a time.
     */
    worldPositionAt(options: Camera3dTimeOptions): Vector3;
    /**
     * Sample the 3d camera's world position at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's world position at a time.
     */
    worldPositionAt(...args: unknown[]): Vector3 {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldPositionAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera3dAPI(this.configuration).worldPositionAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['worldPositionAt']>[0])).value;
    }

    /**
     * Sample the 3d camera's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's world rotation at a time.
     */
    worldRotationAt(time: number): Vector3;
    /**
     * Sample the 3d camera's world rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's world rotation at a time.
     */
    worldRotationAt(options: Camera3dTimeOptions): Vector3;
    /**
     * Sample the 3d camera's world rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's world rotation at a time.
     */
    worldRotationAt(...args: unknown[]): Vector3 {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldRotationAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera3dAPI(this.configuration).worldRotationAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['worldRotationAt']>[0])).value;
    }

    /**
     * Sample the 3d camera's depth at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's depth at a time.
     */
    zDepthAt(time: number): number;
    /**
     * Sample the 3d camera's depth at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's depth at a time.
     */
    zDepthAt(options: Camera3dTimeOptions): number;
    /**
     * Sample the 3d camera's depth at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's depth at a time.
     */
    zDepthAt(...args: unknown[]): number {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`zDepthAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Camera3dAPI(this.configuration).zDepthAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['zDepthAt']>[0])).value;
    }
}
