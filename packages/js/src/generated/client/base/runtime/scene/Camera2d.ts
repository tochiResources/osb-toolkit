import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Camera2dAPI } from '../../../../api/scene/Camera2dAPI';
import { Node2d as Node2dBase } from '../storyboard/Node2d';
import type { Camera2d as Camera2dModel } from '../../../../models/scene/Camera2d';
import type { Camera2dInfo } from '../../../../models/scene/Camera2dInfo';
import type { Camera2dState } from '../../../../models/scene/Camera2dState';
import type { Channel2d } from '../../../../models/keyframe/Channel2d';
import type { Color4 } from '../../../../models/color/Color4';
import type { LodSampleResult } from '../../../../models/api/media/LodSampleResult';
import type { MeshFace } from '../../../../models/storyboard/MeshFace';
import type { Node2d } from '../../../../models/storyboard/Node2d';
import type { Object2d } from '../../../../models/storyboard/Object2d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { OsbOrigin } from '../../../../models/core/OsbOrigin';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { WorldDofResult } from '../../../../models/api/scene/WorldDofResult';
import type { Camera2dDistanceOptions, Camera2dStateOptions, Camera2dTimeOptions, Object2dConfigureOptions } from '../../../options';
import { isCamera2dDistanceOptions, isCamera2dStateOptions, isCamera2dTimeOptions, isObject2dConfigureOptions } from '../../../options';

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
    async configure(options: Object2dConfigureOptions): Promise<Camera2dInfo> {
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
     * Update the 2d camera's initial state and return its information.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[]): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[]): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     * @param thickness The line thickness channel.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     * @param thickness The line thickness channel.
     * @param vertices The mesh vertices.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null, vertices: Vector2[]): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(options: Object2dConfigureOptions): Promise<Camera2dInfo>;
    /**
     * Update the 2d camera's initial state and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @returns Update the 2d camera's initial state and return its information.
     */
    async setInitialState(optionsOrAdditive?: Object2dConfigureOptions | boolean | null, anchor?: Vector2 | null, bitmapSize?: number[] | null, color?: Color4 | null, commandSplitThreshold?: number | null, dofDisabled?: boolean | null, dofLevel?: number | null, end?: Channel2d | null, exclude?: boolean | null, faces?: MeshFace[], flipH?: boolean | null, flipV?: boolean | null, layer?: OsbLayer | null, lodDisabled?: boolean | null, lodLevel?: number | null, materials?: unknown, name?: string | null, opacity?: number | null, origin?: OsbOrigin | null, points?: Channel2d[], position?: Vector2 | null, rotation?: number | null, scale?: Vector2 | null, start?: Channel2d | null, texturePath?: string | null, thickness?: Channel2d | null, vertices?: Vector2[]): Promise<Camera2dInfo> {
        const options: Object2dConfigureOptions = isObject2dConfigureOptions(optionsOrAdditive)
            ? optionsOrAdditive
            : ({ additive: optionsOrAdditive, anchor: anchor, bitmapSize: bitmapSize, color: color, commandSplitThreshold: commandSplitThreshold, dofDisabled: dofDisabled, dofLevel: dofLevel, end: end, exclude: exclude, faces: faces, flipH: flipH, flipV: flipV, layer: layer, lodDisabled: lodDisabled, lodLevel: lodLevel, materials: materials, name: name, opacity: opacity, origin: origin, points: points, position: position, rotation: rotation, scale: scale, start: start, texturePath: texturePath, thickness: thickness, vertices: vertices } as Object2dConfigureOptions);
        return new Camera2dAPI(this.configuration).setInitialState({ ...options, object: this.value } as Parameters<Camera2dAPI['setInitialState']>[0]);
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
