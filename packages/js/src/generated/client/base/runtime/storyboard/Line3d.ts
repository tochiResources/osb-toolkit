import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Line3dAPI } from '../../../../api/storyboard/Line3dAPI';
import { Sprite3d as Sprite3dBase } from './Sprite3d';
import type { Color4 } from '../../../../models/color/Color4';
import type { Keyframe1 } from '../../../../models/keyframe/Keyframe1';
import type { Keyframe3 } from '../../../../models/keyframe/Keyframe3';
import type { Line3dInfo } from '../../../../models/storyboard/Line3dInfo';
import type { Line3dState } from '../../../../models/storyboard/Line3dState';
import type { MeshFace } from '../../../../models/storyboard/MeshFace';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { Object3d } from '../../../../models/storyboard/Object3d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Vector4 } from '../../../../models/core/Vector4';
import type { Object3dConfigureOptions, Object3dStateOptions, Object3dTimeOptions } from '../../../options';
import { isObject3dConfigureOptions, isObject3dStateOptions, isObject3dTimeOptions } from '../../../options';

/**
 * The abstract osbClient `Line3d` base client.
 */
export abstract class Line3d extends Sprite3dBase implements Disposable {
    /** Creates a new `Line3d` base client. */
    constructor(
        configuration: Configuration,
        value: Node3d
    ) {
        super(configuration, value as never);
    }

    declare readonly value: Node3d & Object3d;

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
     * Configure the 3d line's state and geometry and return its information.
     *
     * @returns Configure the 3d line's state and geometry and return its information.
     */
    async configure(options: Object3dConfigureOptions): Promise<Line3dInfo> {
        return new Line3dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Line3dAPI['configure']>[0]);
    }

    /**
     * Sample the 3d line's end point at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d line's end point at a time.
     */
    async endAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d line's end point at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's end point at a time.
     */
    async endAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 3d line's end point at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's end point at a time.
     */
    async endAt(optionsOrTime?: Object3dTimeOptions | number): Promise<Vector3> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Line3dAPI(this.configuration).endAt({ ...options, object: this.value } as Parameters<Line3dAPI['endAt']>[0])).value;
    }

    /**
     * Return the 3d line's identity, sprite, endpoint and thickness information.
     *
     * @returns Return the 3d line's identity, sprite, endpoint and thickness information.
     */
    async info(): Promise<Line3dInfo> {
        return new Line3dAPI(this.configuration).info({ object: this.value } as Parameters<Line3dAPI['info']>[0]);
    }

    /**
     * Update the 3d line's initial state and return its information.
     *
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     *
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     *
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     *
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     *
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     *
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     *
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[]): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[]): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][]): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[]): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[]): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[], vertices: Vector3[]): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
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
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[], vertices: Vector3[], zDepth: number | null): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
     *
     * @param options Update a 3D object's initial state and flags.
     *
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(options: Object3dConfigureOptions): Promise<Line3dInfo>;
    /**
     * Update the 3d line's initial state and return its information.
     *
     * @param options Update a 3D object's initial state and flags.
     *
     * @returns Update the 3d line's initial state and return its information.
     */
    async setInitialState(optionsOrAdditive?: Object3dConfigureOptions | boolean | null, bitmapSize?: number[] | null, color?: Color4 | null, commandSplitThreshold?: number | null, dimensions?: Vector3 | null, dofDisabled?: boolean | null, dofLevel?: number | null, end?: Keyframe3[], exclude?: boolean | null, faces?: MeshFace[], layer?: OsbLayer | null, lodDisabled?: boolean | null, lodLevel?: number | null, materials?: unknown, name?: string | null, opacity?: number | null, orientation?: Vector4 | null, origin?: number | null, pivot?: Vector3 | null, points?: Keyframe3[][], position?: Vector3 | null, rotation?: Vector3 | null, rotationX?: number | null, rotationY?: number | null, rotationZ?: number | null, scale?: Vector3 | null, start?: Keyframe3[], texturePath?: string | null, thickness?: Keyframe1[], vertices?: Vector3[], zDepth?: number | null): Promise<Line3dInfo> {
        const options: Object3dConfigureOptions = isObject3dConfigureOptions(optionsOrAdditive)
            ? optionsOrAdditive
            : ({ additive: optionsOrAdditive, bitmapSize: bitmapSize, color: color, commandSplitThreshold: commandSplitThreshold, dimensions: dimensions, dofDisabled: dofDisabled, dofLevel: dofLevel, end: end, exclude: exclude, faces: faces, layer: layer, lodDisabled: lodDisabled, lodLevel: lodLevel, materials: materials, name: name, opacity: opacity, orientation: orientation, origin: origin, pivot: pivot, points: points, position: position, rotation: rotation, rotationX: rotationX, rotationY: rotationY, rotationZ: rotationZ, scale: scale, start: start, texturePath: texturePath, thickness: thickness, vertices: vertices, zDepth: zDepth } as Object3dConfigureOptions);
        return new Line3dAPI(this.configuration).setInitialState({ ...options, object: this.value } as Parameters<Line3dAPI['setInitialState']>[0]);
    }

    /**
     * Sample the 3d line's start point at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d line's start point at a time.
     */
    async startAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d line's start point at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's start point at a time.
     */
    async startAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 3d line's start point at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's start point at a time.
     */
    async startAt(optionsOrTime?: Object3dTimeOptions | number): Promise<Vector3> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Line3dAPI(this.configuration).startAt({ ...options, object: this.value } as Parameters<Line3dAPI['startAt']>[0])).value;
    }

    /**
     * Sample the 3d line's full sprite and line state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d line's full sprite and line state at a time.
     */
    async stateAt(time: number): Promise<Line3dState>;
    /**
     * Sample the 3d line's full sprite and line state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d line's full sprite and line state at a time.
     */
    async stateAt(options: Object3dStateOptions): Promise<Line3dState>;
    /**
     * Sample the 3d line's full sprite and line state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d line's full sprite and line state at a time.
     */
    async stateAt(optionsOrTime?: Object3dStateOptions | number): Promise<Line3dState> {
        const options: Object3dStateOptions = isObject3dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dStateOptions);
        return new Line3dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Line3dAPI['stateAt']>[0]);
    }

    /**
     * Sample the 3d line's thickness at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d line's thickness at a time.
     */
    async thicknessAt(time: number): Promise<number>;
    /**
     * Sample the 3d line's thickness at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's thickness at a time.
     */
    async thicknessAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3d line's thickness at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's thickness at a time.
     */
    async thicknessAt(optionsOrTime?: Object3dTimeOptions | number): Promise<number> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Line3dAPI(this.configuration).thicknessAt({ ...options, object: this.value } as Parameters<Line3dAPI['thicknessAt']>[0])).value;
    }
}
