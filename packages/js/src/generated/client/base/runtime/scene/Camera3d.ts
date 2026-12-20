import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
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
import { Camera3dConfigureRequestToJSON } from '../../../../models/api/scene/Camera3dConfigureRequest';
import { Camera3dDistanceRequestToJSON } from '../../../../models/api/scene/Camera3dDistanceRequest';
import { Camera3dInfoFromJSON } from '../../../../models/scene/Camera3dInfo';
import { Camera3dLinearizeZRequestToJSON } from '../../../../models/api/scene/Camera3dLinearizeZRequest';
import { Camera3dRequestToJSON } from '../../../../models/api/scene/Camera3dRequest';
import { Camera3dStateFromJSON } from '../../../../models/scene/Camera3dState';
import { Camera3dStateRequestToJSON } from '../../../../models/api/scene/Camera3dStateRequest';
import { Camera3dTimeRequestToJSON } from '../../../../models/api/scene/Camera3dTimeRequest';
import { Camera3dToScreenSpaceRequestToJSON } from '../../../../models/api/scene/Camera3dToScreenSpaceRequest';
import { ColorResultFromJSON } from '../../../../models/api/color/ColorResult';
import { LodSampleResultFromJSON } from '../../../../models/api/media/LodSampleResult';
import { ScalarResultFromJSON } from '../../../../models/api/core/ScalarResult';
import { Vector3ResultFromJSON } from '../../../../models/api/core/Vector3Result';
import { Vector4FromJSON } from '../../../../models/core/Vector4';
import { WorldDofResultFromJSON } from '../../../../models/api/scene/WorldDofResult';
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
    async linearizeZ(...args: unknown[]): Promise<number> {
        const options: Camera3dLinearizeZOptions =
            args.length === 1 && isCamera3dLinearizeZOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ camera: args[0], z: args[1] } as Camera3dLinearizeZOptions)
            : (() => {
                  throw new TypeError(`linearizeZ: unsupported arguments`);
              })();
        return (await new Camera3dAPI(this.configuration).linearizeZ(options)).value;
    }

    /**
     * Linearize a normalized device depth value through the camera's clip planes.
     *
     * Synchronous variant of `linearizeZ`.
     *
     * @param camera The sampled camera state.
     * @param z The normalized device depth.
     *
     * @returns The linearized depth
     */
    linearizeZSync(camera: Camera3dState, z: number): number;
    /**
     * Linearize a normalized device depth value through the camera's clip planes.
     *
     * Synchronous variant of `linearizeZ`.
     *
     * @param options Linearize a normalized device depth value through the camera's clip planes.
     *
     * @returns The linearized depth
     */
    linearizeZSync(options: Camera3dLinearizeZOptions): number;
    /**
     * Linearize a normalized device depth value through the camera's clip planes.
     *
     * Synchronous variant of `linearizeZ`.
     *
     * @param options Linearize a normalized device depth value through the camera's clip planes.
     *
     * @returns The linearized depth
     */
    linearizeZSync(...args: unknown[]): number {
        const options: Camera3dLinearizeZOptions =
            args.length === 1 && isCamera3dLinearizeZOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ camera: args[0], z: args[1] } as Camera3dLinearizeZOptions)
            : (() => {
                  throw new TypeError(`linearizeZ: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Camera3d.linearizeZ', Camera3dLinearizeZRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Sample a 3D camera's projection and view state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 3D camera
     */
    async stateAt(time: number): Promise<Camera3dState>;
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
    async stateAt(...args: unknown[]): Promise<Camera3dState> {
        const options: Camera3dStateOptions =
            args.length === 1 && isCamera3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return new Camera3dAPI(this.configuration).stateAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['stateAt']>[0]);
    }

    /**
     * Sample a 3D camera's projection and view state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 3D camera
     */
    stateAtSync(time: number): Camera3dState;
    /**
     * Sample a 3D camera's projection and view state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 3D camera.
     *
     * @returns The sampled 3D camera
     */
    stateAtSync(options: Camera3dStateOptions): Camera3dState;
    /**
     * Sample a 3D camera's projection and view state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 3D camera.
     *
     * @returns The sampled 3D camera
     */
    stateAtSync(...args: unknown[]): Camera3dState {
        const options: Camera3dStateOptions =
            args.length === 1 && isCamera3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Camera3d.stateAt', Camera3dStateRequestToJSON({ ...options, camera: this.value } as Parameters<Camera3dAPI['stateAt']>[0]), Camera3dStateFromJSON);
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
    async toScreenSpace(camera: Camera3dState, transform: Matrix4, point: Vector3): Promise<Vector4>;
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
    async toScreenSpace(...args: unknown[]): Promise<Vector4> {
        const options: Camera3dToScreenSpaceOptions =
            args.length === 1 && isCamera3dToScreenSpaceOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ camera: args[0], transform: args[1], point: args[2] } as Camera3dToScreenSpaceOptions)
            : (() => {
                  throw new TypeError(`toScreenSpace: unsupported arguments`);
              })();
        return new Camera3dAPI(this.configuration).toScreenSpace(options);
    }

    /**
     * Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * Synchronous variant of `toScreenSpace`.
     *
     * @param camera The sampled camera state.
     * @param transform The world-view-projection transform.
     * @param point The world-space point to project.
     *
     * @returns The projected screen-space point `(x, y, depth, w)`
     */
    toScreenSpaceSync(camera: Camera3dState, transform: Matrix4, point: Vector3): Vector4;
    /**
     * Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * Synchronous variant of `toScreenSpace`.
     *
     * @param options Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @returns The projected screen-space point `(x, y, depth, w)`
     */
    toScreenSpaceSync(options: Camera3dToScreenSpaceOptions): Vector4;
    /**
     * Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * Synchronous variant of `toScreenSpace`.
     *
     * @param options Project a 3D point through the camera into screen-space x, y, depth and w.
     *
     * @returns The projected screen-space point `(x, y, depth, w)`
     */
    toScreenSpaceSync(...args: unknown[]): Vector4 {
        const options: Camera3dToScreenSpaceOptions =
            args.length === 1 && isCamera3dToScreenSpaceOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ camera: args[0], transform: args[1], point: args[2] } as Camera3dToScreenSpaceOptions)
            : (() => {
                  throw new TypeError(`toScreenSpace: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Camera3d.toScreenSpace', Camera3dToScreenSpaceRequestToJSON(options), Vector4FromJSON);
    }

    /**
     * Sample the 3d camera's anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's anchor at a time.
     */
    async anchorAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d camera's anchor at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's anchor at a time.
     */
    async anchorAt(options: Camera3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 3d camera's anchor at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's anchor at a time.
     */
    async anchorAt(...args: unknown[]): Promise<Vector3> {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorAt: unsupported arguments`);
              })();
        return (await new Camera3dAPI(this.configuration).anchorAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['anchorAt']>[0])).value;
    }

    /**
     * Sample the 3d camera's anchor at a time.
     *
     * Synchronous variant of `anchorAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's anchor at a time.
     */
    anchorAtSync(time: number): Vector3;
    /**
     * Sample the 3d camera's anchor at a time.
     *
     * Synchronous variant of `anchorAt`.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's anchor at a time.
     */
    anchorAtSync(options: Camera3dTimeOptions): Vector3;
    /**
     * Sample the 3d camera's anchor at a time.
     *
     * Synchronous variant of `anchorAt`.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's anchor at a time.
     */
    anchorAtSync(...args: unknown[]): Vector3 {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Camera3d.anchorAt', Camera3dTimeRequestToJSON({ ...options, camera: this.value } as Parameters<Camera3dAPI['anchorAt']>[0]), Vector3ResultFromJSON)).value;
    }

    /**
     * Sample the 3d camera's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's color at a time.
     */
    async colorAt(time: number): Promise<Color4>;
    /**
     * Sample the 3d camera's color at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's color at a time.
     */
    async colorAt(options: Camera3dTimeOptions): Promise<Color4>;
    /**
     * Sample the 3d camera's color at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's color at a time.
     */
    async colorAt(...args: unknown[]): Promise<Color4> {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`colorAt: unsupported arguments`);
              })();
        return (await new Camera3dAPI(this.configuration).colorAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['colorAt']>[0])).value;
    }

    /**
     * Sample the 3d camera's color at a time.
     *
     * Synchronous variant of `colorAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's color at a time.
     */
    colorAtSync(time: number): Color4;
    /**
     * Sample the 3d camera's color at a time.
     *
     * Synchronous variant of `colorAt`.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's color at a time.
     */
    colorAtSync(options: Camera3dTimeOptions): Color4;
    /**
     * Sample the 3d camera's color at a time.
     *
     * Synchronous variant of `colorAt`.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's color at a time.
     */
    colorAtSync(...args: unknown[]): Color4 {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`colorAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Camera3d.colorAt', Camera3dTimeRequestToJSON({ ...options, camera: this.value } as Parameters<Camera3dAPI['colorAt']>[0]), ColorResultFromJSON)).value;
    }

    /**
     * Set the 3d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 3d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    async configure(options: Camera3dConfigureOptions): Promise<Camera3dInfo> {
        return new Camera3dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Camera3dAPI['configure']>[0]);
    }

    /**
     * Set the 3d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * Synchronous variant of `configure`.
     *
     * @returns Set the 3d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configureSync(options: Camera3dConfigureOptions): Camera3dInfo {
        return syncBridgeCall(this.configuration, 'Camera3d.configure', Camera3dConfigureRequestToJSON({ ...options, object: this.value } as Parameters<Camera3dAPI['configure']>[0]), Camera3dInfoFromJSON);
    }

    /**
     * Sample depth-of-field opacity and blur for a 3d camera distance.
     *
     * @param distance The distance in world units.
     *
     * @returns Sample depth-of-field opacity and blur for a 3d camera distance.
     */
    async dofAt(distance: number): Promise<WorldDofResult>;
    /**
     * Sample depth-of-field opacity and blur for a 3d camera distance.
     *
     * @param options A 3D camera distance query for DOF/LOD sampling.
     *
     * @returns Sample depth-of-field opacity and blur for a 3d camera distance.
     */
    async dofAt(options: Camera3dDistanceOptions): Promise<WorldDofResult>;
    /**
     * Sample depth-of-field opacity and blur for a 3d camera distance.
     *
     * @param options A 3D camera distance query for DOF/LOD sampling.
     *
     * @returns Sample depth-of-field opacity and blur for a 3d camera distance.
     */
    async dofAt(...args: unknown[]): Promise<WorldDofResult> {
        const options: Camera3dDistanceOptions =
            args.length === 1 && isCamera3dDistanceOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ distance: args[0] } as Camera3dDistanceOptions)
            : (() => {
                  throw new TypeError(`dofAt: unsupported arguments`);
              })();
        return new Camera3dAPI(this.configuration).dofAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['dofAt']>[0]);
    }

    /**
     * Sample depth-of-field opacity and blur for a 3d camera distance.
     *
     * Synchronous variant of `dofAt`.
     *
     * @param distance The distance in world units.
     *
     * @returns Sample depth-of-field opacity and blur for a 3d camera distance.
     */
    dofAtSync(distance: number): WorldDofResult;
    /**
     * Sample depth-of-field opacity and blur for a 3d camera distance.
     *
     * Synchronous variant of `dofAt`.
     *
     * @param options A 3D camera distance query for DOF/LOD sampling.
     *
     * @returns Sample depth-of-field opacity and blur for a 3d camera distance.
     */
    dofAtSync(options: Camera3dDistanceOptions): WorldDofResult;
    /**
     * Sample depth-of-field opacity and blur for a 3d camera distance.
     *
     * Synchronous variant of `dofAt`.
     *
     * @param options A 3D camera distance query for DOF/LOD sampling.
     *
     * @returns Sample depth-of-field opacity and blur for a 3d camera distance.
     */
    dofAtSync(...args: unknown[]): WorldDofResult {
        const options: Camera3dDistanceOptions =
            args.length === 1 && isCamera3dDistanceOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ distance: args[0] } as Camera3dDistanceOptions)
            : (() => {
                  throw new TypeError(`dofAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Camera3d.dofAt', Camera3dDistanceRequestToJSON({ ...options, camera: this.value } as Parameters<Camera3dAPI['dofAt']>[0]), WorldDofResultFromJSON);
    }

    /**
     * Return the 3d camera's identity, transform and projection information.
     *
     * @returns Return the 3d camera's identity, transform and projection information.
     */
    async info(): Promise<Camera3dInfo> {
        return new Camera3dAPI(this.configuration).info({ camera: this.value } as Parameters<Camera3dAPI['info']>[0]);
    }

    /**
     * Return the 3d camera's identity, transform and projection information.
     *
     * Synchronous variant of `info`.
     *
     * @returns Return the 3d camera's identity, transform and projection information.
     */
    infoSync(): Camera3dInfo {
        return syncBridgeCall(this.configuration, 'Camera3d.info', Camera3dRequestToJSON({ camera: this.value } as Parameters<Camera3dAPI['info']>[0]), Camera3dInfoFromJSON);
    }

    /**
     * Select the 3d camera LOD level for a distance.
     *
     * @param distance The distance in world units.
     *
     * @returns Select the 3d camera LOD level for a distance.
     */
    async lodAt(distance: number): Promise<LodSampleResult>;
    /**
     * Select the 3d camera LOD level for a distance.
     *
     * @param options A 3D camera distance query for DOF/LOD sampling.
     *
     * @returns Select the 3d camera LOD level for a distance.
     */
    async lodAt(options: Camera3dDistanceOptions): Promise<LodSampleResult>;
    /**
     * Select the 3d camera LOD level for a distance.
     *
     * @param options A 3D camera distance query for DOF/LOD sampling.
     *
     * @returns Select the 3d camera LOD level for a distance.
     */
    async lodAt(...args: unknown[]): Promise<LodSampleResult> {
        const options: Camera3dDistanceOptions =
            args.length === 1 && isCamera3dDistanceOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ distance: args[0] } as Camera3dDistanceOptions)
            : (() => {
                  throw new TypeError(`lodAt: unsupported arguments`);
              })();
        return new Camera3dAPI(this.configuration).lodAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['lodAt']>[0]);
    }

    /**
     * Select the 3d camera LOD level for a distance.
     *
     * Synchronous variant of `lodAt`.
     *
     * @param distance The distance in world units.
     *
     * @returns Select the 3d camera LOD level for a distance.
     */
    lodAtSync(distance: number): LodSampleResult;
    /**
     * Select the 3d camera LOD level for a distance.
     *
     * Synchronous variant of `lodAt`.
     *
     * @param options A 3D camera distance query for DOF/LOD sampling.
     *
     * @returns Select the 3d camera LOD level for a distance.
     */
    lodAtSync(options: Camera3dDistanceOptions): LodSampleResult;
    /**
     * Select the 3d camera LOD level for a distance.
     *
     * Synchronous variant of `lodAt`.
     *
     * @param options A 3D camera distance query for DOF/LOD sampling.
     *
     * @returns Select the 3d camera LOD level for a distance.
     */
    lodAtSync(...args: unknown[]): LodSampleResult {
        const options: Camera3dDistanceOptions =
            args.length === 1 && isCamera3dDistanceOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ distance: args[0] } as Camera3dDistanceOptions)
            : (() => {
                  throw new TypeError(`lodAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Camera3d.lodAt', Camera3dDistanceRequestToJSON({ ...options, camera: this.value } as Parameters<Camera3dAPI['lodAt']>[0]), LodSampleResultFromJSON);
    }

    /**
     * Sample the 3d camera's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's opacity at a time.
     */
    async opacityAt(time: number): Promise<number>;
    /**
     * Sample the 3d camera's opacity at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's opacity at a time.
     */
    async opacityAt(options: Camera3dTimeOptions): Promise<number>;
    /**
     * Sample the 3d camera's opacity at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's opacity at a time.
     */
    async opacityAt(...args: unknown[]): Promise<number> {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`opacityAt: unsupported arguments`);
              })();
        return (await new Camera3dAPI(this.configuration).opacityAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['opacityAt']>[0])).value;
    }

    /**
     * Sample the 3d camera's opacity at a time.
     *
     * Synchronous variant of `opacityAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's opacity at a time.
     */
    opacityAtSync(time: number): number;
    /**
     * Sample the 3d camera's opacity at a time.
     *
     * Synchronous variant of `opacityAt`.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's opacity at a time.
     */
    opacityAtSync(options: Camera3dTimeOptions): number;
    /**
     * Sample the 3d camera's opacity at a time.
     *
     * Synchronous variant of `opacityAt`.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's opacity at a time.
     */
    opacityAtSync(...args: unknown[]): number {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`opacityAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Camera3d.opacityAt', Camera3dTimeRequestToJSON({ ...options, camera: this.value } as Parameters<Camera3dAPI['opacityAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 3d camera's position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's position at a time.
     */
    async positionAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d camera's position at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's position at a time.
     */
    async positionAt(options: Camera3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 3d camera's position at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's position at a time.
     */
    async positionAt(...args: unknown[]): Promise<Vector3> {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`positionAt: unsupported arguments`);
              })();
        return (await new Camera3dAPI(this.configuration).positionAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['positionAt']>[0])).value;
    }

    /**
     * Sample the 3d camera's position at a time.
     *
     * Synchronous variant of `positionAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's position at a time.
     */
    positionAtSync(time: number): Vector3;
    /**
     * Sample the 3d camera's position at a time.
     *
     * Synchronous variant of `positionAt`.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's position at a time.
     */
    positionAtSync(options: Camera3dTimeOptions): Vector3;
    /**
     * Sample the 3d camera's position at a time.
     *
     * Synchronous variant of `positionAt`.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's position at a time.
     */
    positionAtSync(...args: unknown[]): Vector3 {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`positionAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Camera3d.positionAt', Camera3dTimeRequestToJSON({ ...options, camera: this.value } as Parameters<Camera3dAPI['positionAt']>[0]), Vector3ResultFromJSON)).value;
    }

    /**
     * Sample the 3d camera's rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's rotation at a time.
     */
    async rotationAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d camera's rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's rotation at a time.
     */
    async rotationAt(options: Camera3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 3d camera's rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's rotation at a time.
     */
    async rotationAt(...args: unknown[]): Promise<Vector3> {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationAt: unsupported arguments`);
              })();
        return (await new Camera3dAPI(this.configuration).rotationAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['rotationAt']>[0])).value;
    }

    /**
     * Sample the 3d camera's rotation at a time.
     *
     * Synchronous variant of `rotationAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's rotation at a time.
     */
    rotationAtSync(time: number): Vector3;
    /**
     * Sample the 3d camera's rotation at a time.
     *
     * Synchronous variant of `rotationAt`.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's rotation at a time.
     */
    rotationAtSync(options: Camera3dTimeOptions): Vector3;
    /**
     * Sample the 3d camera's rotation at a time.
     *
     * Synchronous variant of `rotationAt`.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's rotation at a time.
     */
    rotationAtSync(...args: unknown[]): Vector3 {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Camera3d.rotationAt', Camera3dTimeRequestToJSON({ ...options, camera: this.value } as Parameters<Camera3dAPI['rotationAt']>[0]), Vector3ResultFromJSON)).value;
    }

    /**
     * Sample the 3d camera's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's world position at a time.
     */
    async worldPositionAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d camera's world position at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's world position at a time.
     */
    async worldPositionAt(options: Camera3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 3d camera's world position at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's world position at a time.
     */
    async worldPositionAt(...args: unknown[]): Promise<Vector3> {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldPositionAt: unsupported arguments`);
              })();
        return (await new Camera3dAPI(this.configuration).worldPositionAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['worldPositionAt']>[0])).value;
    }

    /**
     * Sample the 3d camera's world position at a time.
     *
     * Synchronous variant of `worldPositionAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's world position at a time.
     */
    worldPositionAtSync(time: number): Vector3;
    /**
     * Sample the 3d camera's world position at a time.
     *
     * Synchronous variant of `worldPositionAt`.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's world position at a time.
     */
    worldPositionAtSync(options: Camera3dTimeOptions): Vector3;
    /**
     * Sample the 3d camera's world position at a time.
     *
     * Synchronous variant of `worldPositionAt`.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's world position at a time.
     */
    worldPositionAtSync(...args: unknown[]): Vector3 {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldPositionAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Camera3d.worldPositionAt', Camera3dTimeRequestToJSON({ ...options, camera: this.value } as Parameters<Camera3dAPI['worldPositionAt']>[0]), Vector3ResultFromJSON)).value;
    }

    /**
     * Sample the 3d camera's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's world rotation at a time.
     */
    async worldRotationAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d camera's world rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's world rotation at a time.
     */
    async worldRotationAt(options: Camera3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 3d camera's world rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's world rotation at a time.
     */
    async worldRotationAt(...args: unknown[]): Promise<Vector3> {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldRotationAt: unsupported arguments`);
              })();
        return (await new Camera3dAPI(this.configuration).worldRotationAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['worldRotationAt']>[0])).value;
    }

    /**
     * Sample the 3d camera's world rotation at a time.
     *
     * Synchronous variant of `worldRotationAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's world rotation at a time.
     */
    worldRotationAtSync(time: number): Vector3;
    /**
     * Sample the 3d camera's world rotation at a time.
     *
     * Synchronous variant of `worldRotationAt`.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's world rotation at a time.
     */
    worldRotationAtSync(options: Camera3dTimeOptions): Vector3;
    /**
     * Sample the 3d camera's world rotation at a time.
     *
     * Synchronous variant of `worldRotationAt`.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's world rotation at a time.
     */
    worldRotationAtSync(...args: unknown[]): Vector3 {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldRotationAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Camera3d.worldRotationAt', Camera3dTimeRequestToJSON({ ...options, camera: this.value } as Parameters<Camera3dAPI['worldRotationAt']>[0]), Vector3ResultFromJSON)).value;
    }

    /**
     * Sample the 3d camera's depth at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's depth at a time.
     */
    async zDepthAt(time: number): Promise<number>;
    /**
     * Sample the 3d camera's depth at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's depth at a time.
     */
    async zDepthAt(options: Camera3dTimeOptions): Promise<number>;
    /**
     * Sample the 3d camera's depth at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's depth at a time.
     */
    async zDepthAt(...args: unknown[]): Promise<number> {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`zDepthAt: unsupported arguments`);
              })();
        return (await new Camera3dAPI(this.configuration).zDepthAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['zDepthAt']>[0])).value;
    }

    /**
     * Sample the 3d camera's depth at a time.
     *
     * Synchronous variant of `zDepthAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's depth at a time.
     */
    zDepthAtSync(time: number): number;
    /**
     * Sample the 3d camera's depth at a time.
     *
     * Synchronous variant of `zDepthAt`.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's depth at a time.
     */
    zDepthAtSync(options: Camera3dTimeOptions): number;
    /**
     * Sample the 3d camera's depth at a time.
     *
     * Synchronous variant of `zDepthAt`.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's depth at a time.
     */
    zDepthAtSync(...args: unknown[]): number {
        const options: Camera3dTimeOptions =
            args.length === 1 && isCamera3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera3dTimeOptions)
            : (() => {
                  throw new TypeError(`zDepthAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Camera3d.zDepthAt', Camera3dTimeRequestToJSON({ ...options, camera: this.value } as Parameters<Camera3dAPI['zDepthAt']>[0]), ScalarResultFromJSON)).value;
    }
}
