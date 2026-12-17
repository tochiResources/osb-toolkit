import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Camera3dAPI } from '../../../../api/scene/Camera3dAPI';
import { Node3d as Node3dBase } from '../storyboard/Node3d';
import type { Camera3d as Camera3dModel } from '../../../../models/scene/Camera3d';
import type { Camera3dInfo } from '../../../../models/scene/Camera3dInfo';
import type { Camera3dState } from '../../../../models/scene/Camera3dState';
import type { Color4 } from '../../../../models/color/Color4';
import type { Keyframe1 } from '../../../../models/keyframe/Keyframe1';
import type { Keyframe3 } from '../../../../models/keyframe/Keyframe3';
import type { LodSampleResult } from '../../../../models/api/media/LodSampleResult';
import type { Matrix4 } from '../../../../models/core/Matrix4';
import type { MeshFace } from '../../../../models/storyboard/MeshFace';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { Object3d } from '../../../../models/storyboard/Object3d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Vector4 } from '../../../../models/core/Vector4';
import type { WorldDofResult } from '../../../../models/api/scene/WorldDofResult';
import type { Camera3dDistanceOptions, Camera3dLinearizeZOptions, Camera3dStateOptions, Camera3dTimeOptions, Camera3dToScreenSpaceOptions, Object3dConfigureOptions } from '../../../options';
import { isCamera3dDistanceOptions, isCamera3dLinearizeZOptions, isCamera3dStateOptions, isCamera3dTimeOptions, isCamera3dToScreenSpaceOptions, isObject3dConfigureOptions } from '../../../options';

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
    protected createValueClient(tag: string, value: unknown): unknown {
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
    async linearizeZ(optionsOrCamera?: Camera3dLinearizeZOptions | Camera3dState, z?: number): Promise<number> {
        const options: Camera3dLinearizeZOptions = isCamera3dLinearizeZOptions(optionsOrCamera)
            ? optionsOrCamera
            : ({ camera: optionsOrCamera, z: z } as Camera3dLinearizeZOptions);
        return (await new Camera3dAPI(this.configuration).linearizeZ(options)).value;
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
    async stateAt(optionsOrTime?: Camera3dStateOptions | number): Promise<Camera3dState> {
        const options: Camera3dStateOptions = isCamera3dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera3dStateOptions);
        return new Camera3dAPI(this.configuration).stateAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['stateAt']>[0]);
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
    async toScreenSpace(camera: Camera3dState, point: Vector3, transform: Matrix4): Promise<Vector4>;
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
    async toScreenSpace(optionsOrCamera?: Camera3dToScreenSpaceOptions | Camera3dState, point?: Vector3, transform?: Matrix4): Promise<Vector4> {
        const options: Camera3dToScreenSpaceOptions = isCamera3dToScreenSpaceOptions(optionsOrCamera)
            ? optionsOrCamera
            : ({ camera: optionsOrCamera, point: point, transform: transform } as Camera3dToScreenSpaceOptions);
        return new Camera3dAPI(this.configuration).toScreenSpace(options);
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
    async anchorAt(optionsOrTime?: Camera3dTimeOptions | number): Promise<Vector3> {
        const options: Camera3dTimeOptions = isCamera3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera3dTimeOptions);
        return (await new Camera3dAPI(this.configuration).anchorAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['anchorAt']>[0])).value;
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
    async colorAt(optionsOrTime?: Camera3dTimeOptions | number): Promise<Color4> {
        const options: Camera3dTimeOptions = isCamera3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera3dTimeOptions);
        return (await new Camera3dAPI(this.configuration).colorAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['colorAt']>[0])).value;
    }

    /**
     * Configure the 3d camera's state and return its information.
     *
     * @returns Configure the 3d camera's state and return its information.
     */
    async configure(options: Object3dConfigureOptions): Promise<Camera3dInfo> {
        return new Camera3dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Camera3dAPI['configure']>[0]);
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
    async dofAt(optionsOrDistance?: Camera3dDistanceOptions | number): Promise<WorldDofResult> {
        const options: Camera3dDistanceOptions = isCamera3dDistanceOptions(optionsOrDistance)
            ? optionsOrDistance
            : ({ distance: optionsOrDistance } as Camera3dDistanceOptions);
        return new Camera3dAPI(this.configuration).dofAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['dofAt']>[0]);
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
    async lodAt(optionsOrDistance?: Camera3dDistanceOptions | number): Promise<LodSampleResult> {
        const options: Camera3dDistanceOptions = isCamera3dDistanceOptions(optionsOrDistance)
            ? optionsOrDistance
            : ({ distance: optionsOrDistance } as Camera3dDistanceOptions);
        return new Camera3dAPI(this.configuration).lodAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['lodAt']>[0]);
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
    async opacityAt(optionsOrTime?: Camera3dTimeOptions | number): Promise<number> {
        const options: Camera3dTimeOptions = isCamera3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera3dTimeOptions);
        return (await new Camera3dAPI(this.configuration).opacityAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['opacityAt']>[0])).value;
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
    async positionAt(optionsOrTime?: Camera3dTimeOptions | number): Promise<Vector3> {
        const options: Camera3dTimeOptions = isCamera3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera3dTimeOptions);
        return (await new Camera3dAPI(this.configuration).positionAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['positionAt']>[0])).value;
    }

    /**
     * Sample the 3d camera's rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's rotation at a time.
     */
    async rotationAt(time: number): Promise<number>;
    /**
     * Sample the 3d camera's rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's rotation at a time.
     */
    async rotationAt(options: Camera3dTimeOptions): Promise<number>;
    /**
     * Sample the 3d camera's rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's rotation at a time.
     */
    async rotationAt(optionsOrTime?: Camera3dTimeOptions | number): Promise<number> {
        const options: Camera3dTimeOptions = isCamera3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera3dTimeOptions);
        return (await new Camera3dAPI(this.configuration).rotationAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['rotationAt']>[0])).value;
    }

    /**
     * Sample the 3d camera's X rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's X rotation at a time.
     */
    async rotationXAt(time: number): Promise<number>;
    /**
     * Sample the 3d camera's X rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's X rotation at a time.
     */
    async rotationXAt(options: Camera3dTimeOptions): Promise<number>;
    /**
     * Sample the 3d camera's X rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's X rotation at a time.
     */
    async rotationXAt(optionsOrTime?: Camera3dTimeOptions | number): Promise<number> {
        const options: Camera3dTimeOptions = isCamera3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera3dTimeOptions);
        return (await new Camera3dAPI(this.configuration).rotationXAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['rotationXAt']>[0])).value;
    }

    /**
     * Sample the 3d camera's Y rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's Y rotation at a time.
     */
    async rotationYAt(time: number): Promise<number>;
    /**
     * Sample the 3d camera's Y rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's Y rotation at a time.
     */
    async rotationYAt(options: Camera3dTimeOptions): Promise<number>;
    /**
     * Sample the 3d camera's Y rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's Y rotation at a time.
     */
    async rotationYAt(optionsOrTime?: Camera3dTimeOptions | number): Promise<number> {
        const options: Camera3dTimeOptions = isCamera3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera3dTimeOptions);
        return (await new Camera3dAPI(this.configuration).rotationYAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['rotationYAt']>[0])).value;
    }

    /**
     * Sample the 3d camera's Z rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's Z rotation at a time.
     */
    async rotationZAt(time: number): Promise<number>;
    /**
     * Sample the 3d camera's Z rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's Z rotation at a time.
     */
    async rotationZAt(options: Camera3dTimeOptions): Promise<number>;
    /**
     * Sample the 3d camera's Z rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's Z rotation at a time.
     */
    async rotationZAt(optionsOrTime?: Camera3dTimeOptions | number): Promise<number> {
        const options: Camera3dTimeOptions = isCamera3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera3dTimeOptions);
        return (await new Camera3dAPI(this.configuration).rotationZAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['rotationZAt']>[0])).value;
    }

    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[]): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[]): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][]): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[]): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[]): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     * @param vertices The mesh vertices.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[], vertices: Vector3[]): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     * @param vertices The mesh vertices.
     * @param zDepth The painter's-algorithm depth.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[], vertices: Vector3[], zDepth: number | null): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param options Update a 3D object's initial state and flags.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(options: Object3dConfigureOptions): Promise<Camera3dInfo>;
    /**
     * Update the 3d camera's initial state and return its information.
     *
     * @param options Update a 3D object's initial state and flags.
     *
     * @returns Update the 3d camera's initial state and return its information.
     */
    async setInitialState(optionsOrAdditive?: Object3dConfigureOptions | boolean | null, bitmapSize?: number[] | null, color?: Color4 | null, commandSplitThreshold?: number | null, dimensions?: Vector3 | null, dofDisabled?: boolean | null, dofLevel?: number | null, end?: Keyframe3[], exclude?: boolean | null, faces?: MeshFace[], layer?: OsbLayer | null, lodDisabled?: boolean | null, lodLevel?: number | null, materials?: unknown, name?: string | null, opacity?: number | null, orientation?: Vector4 | null, origin?: number | null, pivot?: Vector3 | null, points?: Keyframe3[][], position?: Vector3 | null, rotation?: Vector3 | null, rotationX?: number | null, rotationY?: number | null, rotationZ?: number | null, scale?: Vector3 | null, start?: Keyframe3[], texturePath?: string | null, thickness?: Keyframe1[], vertices?: Vector3[], zDepth?: number | null): Promise<Camera3dInfo> {
        const options: Object3dConfigureOptions = isObject3dConfigureOptions(optionsOrAdditive)
            ? optionsOrAdditive
            : ({ additive: optionsOrAdditive, bitmapSize: bitmapSize, color: color, commandSplitThreshold: commandSplitThreshold, dimensions: dimensions, dofDisabled: dofDisabled, dofLevel: dofLevel, end: end, exclude: exclude, faces: faces, layer: layer, lodDisabled: lodDisabled, lodLevel: lodLevel, materials: materials, name: name, opacity: opacity, orientation: orientation, origin: origin, pivot: pivot, points: points, position: position, rotation: rotation, rotationX: rotationX, rotationY: rotationY, rotationZ: rotationZ, scale: scale, start: start, texturePath: texturePath, thickness: thickness, vertices: vertices, zDepth: zDepth } as Object3dConfigureOptions);
        return new Camera3dAPI(this.configuration).setInitialState({ ...options, object: this.value } as Parameters<Camera3dAPI['setInitialState']>[0]);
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
    async worldPositionAt(optionsOrTime?: Camera3dTimeOptions | number): Promise<Vector3> {
        const options: Camera3dTimeOptions = isCamera3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera3dTimeOptions);
        return (await new Camera3dAPI(this.configuration).worldPositionAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['worldPositionAt']>[0])).value;
    }

    /**
     * Sample the 3d camera's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d camera's world rotation at a time.
     */
    async worldRotationAt(time: number): Promise<number>;
    /**
     * Sample the 3d camera's world rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's world rotation at a time.
     */
    async worldRotationAt(options: Camera3dTimeOptions): Promise<number>;
    /**
     * Sample the 3d camera's world rotation at a time.
     *
     * @param options A 3D camera time request.
     *
     * @returns Sample the 3d camera's world rotation at a time.
     */
    async worldRotationAt(optionsOrTime?: Camera3dTimeOptions | number): Promise<number> {
        const options: Camera3dTimeOptions = isCamera3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera3dTimeOptions);
        return (await new Camera3dAPI(this.configuration).worldRotationAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['worldRotationAt']>[0])).value;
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
    async zDepthAt(optionsOrTime?: Camera3dTimeOptions | number): Promise<number> {
        const options: Camera3dTimeOptions = isCamera3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Camera3dTimeOptions);
        return (await new Camera3dAPI(this.configuration).zDepthAt({ ...options, camera: this.value } as Parameters<Camera3dAPI['zDepthAt']>[0])).value;
    }
}
