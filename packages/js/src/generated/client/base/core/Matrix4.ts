import type { Configuration } from '../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../progress';
import { Matrix4API } from '../../../api/core/Matrix4API';
import type { Matrix4 as Matrix4Model } from '../../../models/core/Matrix4';
import type { Quaternion } from '../../../models/core/Quaternion';
import type { Vector3 } from '../../../models/core/Vector3';
import type { Vector4 } from '../../../models/core/Vector4';
import type { Matrix4DeterminantOptions, Matrix4FromEulerOptions, Matrix4FromQuaternionOptions, Matrix4LookAtOptions, Matrix4MultiplyOptions, Matrix4OrthographicOptions, Matrix4PerspectiveOptions, Matrix4RotationXOptions, Matrix4RotationYOptions, Matrix4RotationZOptions, Matrix4ScaleOptions, Matrix4TransformPointOptions, Matrix4TransformVectorOptions, Matrix4TranslationOptions, Matrix4TransposeOptions } from '../../options';
import { isMatrix4DeterminantOptions, isMatrix4FromEulerOptions, isMatrix4FromQuaternionOptions, isMatrix4LookAtOptions, isMatrix4MultiplyOptions, isMatrix4OrthographicOptions, isMatrix4PerspectiveOptions, isMatrix4RotationXOptions, isMatrix4RotationYOptions, isMatrix4RotationZOptions, isMatrix4ScaleOptions, isMatrix4TransformPointOptions, isMatrix4TransformVectorOptions, isMatrix4TranslationOptions, isMatrix4TransposeOptions } from '../../options';

/**
 * The stateless osbClient `Matrix4` base client.
 */
export abstract class Matrix4 {
    /** The stateless native bridge configuration resolved by the `Matrix4` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Matrix4` must be bound to a stateless native bridge.');
    }

    /** The generated `Matrix4` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Matrix4` must be bound to a stateless native bridge.');
    }

    /**
     * Compute the determinant of a 4x4 matrix.
     *
     * @param value The input matrix.
     *
     * @returns Compute the determinant of a 4x4 matrix.
     */
    static determinant(value: Matrix4Model): number;
    /**
     * Compute the determinant of a 4x4 matrix.
     *
     * @param options Compute the determinant of a 4x4 matrix.
     *
     * @returns Compute the determinant of a 4x4 matrix.
     */
    static determinant(options: Matrix4DeterminantOptions): number;
    /**
     * Compute the determinant of a 4x4 matrix.
     *
     * @param options Compute the determinant of a 4x4 matrix.
     *
     * @returns Compute the determinant of a 4x4 matrix.
     */
    static determinant(...args: unknown[]): number {
        const options: Matrix4DeterminantOptions =
            args.length === 1 && isMatrix4DeterminantOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Matrix4DeterminantOptions)
            : (() => {
                  throw new TypeError(`determinant: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Matrix4API(this.configuration).determinant(options)).value;
    }

    /**
     * Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @param x The X rotation in radians.
     * @param y The Y rotation in radians.
     * @param z The Z rotation in radians.
     *
     * @returns Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     */
    static fromEuler(x: number, y: number, z: number): Matrix4Model;
    /**
     * Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @param options Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @returns Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     */
    static fromEuler(options: Matrix4FromEulerOptions): Matrix4Model;
    /**
     * Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @param options Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @returns Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     */
    static fromEuler(...args: unknown[]): Matrix4Model {
        const options: Matrix4FromEulerOptions =
            args.length === 1 && isMatrix4FromEulerOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ x: args[0], y: args[1], z: args[2] } as Matrix4FromEulerOptions)
            : (() => {
                  throw new TypeError(`fromEuler: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Matrix4API(this.configuration).fromEuler(options)).value;
    }

    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param quaternion The quaternion to convert.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static fromQuaternion(quaternion: Quaternion): Matrix4Model;
    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param options Convert a quaternion to a rotation matrix.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static fromQuaternion(options: Matrix4FromQuaternionOptions): Matrix4Model;
    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param options Convert a quaternion to a rotation matrix.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static fromQuaternion(...args: unknown[]): Matrix4Model {
        const options: Matrix4FromQuaternionOptions =
            args.length === 1 && isMatrix4FromQuaternionOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ quaternion: args[0] } as Matrix4FromQuaternionOptions)
            : (() => {
                  throw new TypeError(`fromQuaternion: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Matrix4API(this.configuration).fromQuaternion(options)).value;
    }

    /**
     * Return the 4x4 identity matrix.
     *
     * @returns Return the 4x4 identity matrix.
     */
    static identity(): Matrix4Model {
        return new Matrix4API(this.configuration).identity({}).value;
    }

    /**
     * Build a right-handed look-at view matrix.
     *
     * @param eye The eye position.
     * @param target The look-at target.
     * @param up The up vector.
     *
     * @returns Build a right-handed look-at view matrix.
     */
    static lookAt(eye: Vector3, target: Vector3, up: Vector3): Matrix4Model;
    /**
     * Build a right-handed look-at view matrix.
     *
     * @param options Build a right-handed look-at view matrix.
     *
     * @returns Build a right-handed look-at view matrix.
     */
    static lookAt(options: Matrix4LookAtOptions): Matrix4Model;
    /**
     * Build a right-handed look-at view matrix.
     *
     * @param options Build a right-handed look-at view matrix.
     *
     * @returns Build a right-handed look-at view matrix.
     */
    static lookAt(...args: unknown[]): Matrix4Model {
        const options: Matrix4LookAtOptions =
            args.length === 1 && isMatrix4LookAtOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ eye: args[0], target: args[1], up: args[2] } as Matrix4LookAtOptions)
            : (() => {
                  throw new TypeError(`lookAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Matrix4API(this.configuration).lookAt(options)).value;
    }

    /**
     * Multiply two 4x4 matrices.
     *
     * @param a The left matrix.
     * @param b The right matrix.
     *
     * @returns Multiply two 4x4 matrices.
     */
    static multiply(a: Matrix4Model, b: Matrix4Model): Matrix4Model;
    /**
     * Multiply two 4x4 matrices.
     *
     * @param options Multiply two 4x4 matrices.
     *
     * @returns Multiply two 4x4 matrices.
     */
    static multiply(options: Matrix4MultiplyOptions): Matrix4Model;
    /**
     * Multiply two 4x4 matrices.
     *
     * @param options Multiply two 4x4 matrices.
     *
     * @returns Multiply two 4x4 matrices.
     */
    static multiply(...args: unknown[]): Matrix4Model {
        const options: Matrix4MultiplyOptions =
            args.length === 1 && isMatrix4MultiplyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Matrix4MultiplyOptions)
            : (() => {
                  throw new TypeError(`multiply: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Matrix4API(this.configuration).multiply(options)).value;
    }

    /**
     * Build a right-handed orthographic projection matrix.
     *
     * @param left The left clip plane.
     * @param right The right clip plane.
     * @param bottom The bottom clip plane.
     * @param top The top clip plane.
     * @param near The near clip distance.
     * @param far The far clip distance.
     *
     * @returns Build a right-handed orthographic projection matrix.
     */
    static orthographic(left: number, right: number, bottom: number, top: number, near: number, far: number): Matrix4Model;
    /**
     * Build a right-handed orthographic projection matrix.
     *
     * @param options Build a right-handed orthographic projection matrix.
     *
     * @returns Build a right-handed orthographic projection matrix.
     */
    static orthographic(options: Matrix4OrthographicOptions): Matrix4Model;
    /**
     * Build a right-handed orthographic projection matrix.
     *
     * @param options Build a right-handed orthographic projection matrix.
     *
     * @returns Build a right-handed orthographic projection matrix.
     */
    static orthographic(...args: unknown[]): Matrix4Model {
        const options: Matrix4OrthographicOptions =
            args.length === 1 && isMatrix4OrthographicOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ left: args[0], right: args[1], bottom: args[2], top: args[3], near: args[4], far: args[5] } as Matrix4OrthographicOptions)
            : (() => {
                  throw new TypeError(`orthographic: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Matrix4API(this.configuration).orthographic(options)).value;
    }

    /**
     * Build a right-handed perspective projection matrix.
     *
     * @param fovY The vertical field of view in radians.
     * @param aspect The aspect ratio (width / height).
     * @param near The near clip distance.
     * @param far The far clip distance.
     *
     * @returns Build a right-handed perspective projection matrix.
     */
    static perspective(fovY: number, aspect: number, near: number, far: number): Matrix4Model;
    /**
     * Build a right-handed perspective projection matrix.
     *
     * @param options Build a right-handed perspective projection matrix.
     *
     * @returns Build a right-handed perspective projection matrix.
     */
    static perspective(options: Matrix4PerspectiveOptions): Matrix4Model;
    /**
     * Build a right-handed perspective projection matrix.
     *
     * @param options Build a right-handed perspective projection matrix.
     *
     * @returns Build a right-handed perspective projection matrix.
     */
    static perspective(...args: unknown[]): Matrix4Model {
        const options: Matrix4PerspectiveOptions =
            args.length === 1 && isMatrix4PerspectiveOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ fovY: args[0], aspect: args[1], near: args[2], far: args[3] } as Matrix4PerspectiveOptions)
            : (() => {
                  throw new TypeError(`perspective: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Matrix4API(this.configuration).perspective(options)).value;
    }

    /**
     * Build a rotation matrix around the X axis (radians).
     *
     * @param angle The rotation angle in radians.
     *
     * @returns Build a rotation matrix around the X axis (radians).
     */
    static rotationX(angle: number): Matrix4Model;
    /**
     * Build a rotation matrix around the X axis (radians).
     *
     * @param options Build a rotation matrix around the X axis (radians).
     *
     * @returns Build a rotation matrix around the X axis (radians).
     */
    static rotationX(options: Matrix4RotationXOptions): Matrix4Model;
    /**
     * Build a rotation matrix around the X axis (radians).
     *
     * @param options Build a rotation matrix around the X axis (radians).
     *
     * @returns Build a rotation matrix around the X axis (radians).
     */
    static rotationX(...args: unknown[]): Matrix4Model {
        const options: Matrix4RotationXOptions =
            args.length === 1 && isMatrix4RotationXOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ angle: args[0] } as Matrix4RotationXOptions)
            : (() => {
                  throw new TypeError(`rotationX: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Matrix4API(this.configuration).rotationX(options)).value;
    }

    /**
     * Build a rotation matrix around the Y axis (radians).
     *
     * @param angle The rotation angle in radians.
     *
     * @returns Build a rotation matrix around the Y axis (radians).
     */
    static rotationY(angle: number): Matrix4Model;
    /**
     * Build a rotation matrix around the Y axis (radians).
     *
     * @param options Build a rotation matrix around the Y axis (radians).
     *
     * @returns Build a rotation matrix around the Y axis (radians).
     */
    static rotationY(options: Matrix4RotationYOptions): Matrix4Model;
    /**
     * Build a rotation matrix around the Y axis (radians).
     *
     * @param options Build a rotation matrix around the Y axis (radians).
     *
     * @returns Build a rotation matrix around the Y axis (radians).
     */
    static rotationY(...args: unknown[]): Matrix4Model {
        const options: Matrix4RotationYOptions =
            args.length === 1 && isMatrix4RotationYOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ angle: args[0] } as Matrix4RotationYOptions)
            : (() => {
                  throw new TypeError(`rotationY: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Matrix4API(this.configuration).rotationY(options)).value;
    }

    /**
     * Build a rotation matrix around the Z axis (radians).
     *
     * @param angle The rotation angle in radians.
     *
     * @returns Build a rotation matrix around the Z axis (radians).
     */
    static rotationZ(angle: number): Matrix4Model;
    /**
     * Build a rotation matrix around the Z axis (radians).
     *
     * @param options Build a rotation matrix around the Z axis (radians).
     *
     * @returns Build a rotation matrix around the Z axis (radians).
     */
    static rotationZ(options: Matrix4RotationZOptions): Matrix4Model;
    /**
     * Build a rotation matrix around the Z axis (radians).
     *
     * @param options Build a rotation matrix around the Z axis (radians).
     *
     * @returns Build a rotation matrix around the Z axis (radians).
     */
    static rotationZ(...args: unknown[]): Matrix4Model {
        const options: Matrix4RotationZOptions =
            args.length === 1 && isMatrix4RotationZOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ angle: args[0] } as Matrix4RotationZOptions)
            : (() => {
                  throw new TypeError(`rotationZ: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Matrix4API(this.configuration).rotationZ(options)).value;
    }

    /**
     * Build a scale matrix.
     *
     * @param scale The per-axis scale.
     *
     * @returns Build a scale matrix.
     */
    static scale(scale: Vector3): Matrix4Model;
    /**
     * Build a scale matrix.
     *
     * @param options Build a scale matrix.
     *
     * @returns Build a scale matrix.
     */
    static scale(options: Matrix4ScaleOptions): Matrix4Model;
    /**
     * Build a scale matrix.
     *
     * @param options Build a scale matrix.
     *
     * @returns Build a scale matrix.
     */
    static scale(...args: unknown[]): Matrix4Model {
        const options: Matrix4ScaleOptions =
            args.length === 1 && isMatrix4ScaleOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ scale: args[0] } as Matrix4ScaleOptions)
            : (() => {
                  throw new TypeError(`scale: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Matrix4API(this.configuration).scale(options)).value;
    }

    /**
     * Project a 3D point through a 4x4 matrix.
     *
     * @param matrix The transform matrix.
     * @param point The point to transform.
     *
     * @returns Project a 3D point through a 4x4 matrix.
     */
    static transformPoint(matrix: Matrix4Model, point: Vector3): Vector3;
    /**
     * Project a 3D point through a 4x4 matrix.
     *
     * @param options Project a 3D point through a 4x4 matrix.
     *
     * @returns Project a 3D point through a 4x4 matrix.
     */
    static transformPoint(options: Matrix4TransformPointOptions): Vector3;
    /**
     * Project a 3D point through a 4x4 matrix.
     *
     * @param options Project a 3D point through a 4x4 matrix.
     *
     * @returns Project a 3D point through a 4x4 matrix.
     */
    static transformPoint(...args: unknown[]): Vector3 {
        const options: Matrix4TransformPointOptions =
            args.length === 1 && isMatrix4TransformPointOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ matrix: args[0], point: args[1] } as Matrix4TransformPointOptions)
            : (() => {
                  throw new TypeError(`transformPoint: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Matrix4API(this.configuration).transformPoint(options)).value;
    }

    /**
     * Transform a 4D vector by a 4x4 matrix.
     *
     * @param matrix The transform matrix.
     * @param vector The vector to transform.
     *
     * @returns Transform a 4D vector by a 4x4 matrix.
     */
    static transformVector(matrix: Matrix4Model, vector: Vector4): Vector4;
    /**
     * Transform a 4D vector by a 4x4 matrix.
     *
     * @param options Transform a 4D vector by a 4x4 matrix.
     *
     * @returns Transform a 4D vector by a 4x4 matrix.
     */
    static transformVector(options: Matrix4TransformVectorOptions): Vector4;
    /**
     * Transform a 4D vector by a 4x4 matrix.
     *
     * @param options Transform a 4D vector by a 4x4 matrix.
     *
     * @returns Transform a 4D vector by a 4x4 matrix.
     */
    static transformVector(...args: unknown[]): Vector4 {
        const options: Matrix4TransformVectorOptions =
            args.length === 1 && isMatrix4TransformVectorOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ matrix: args[0], vector: args[1] } as Matrix4TransformVectorOptions)
            : (() => {
                  throw new TypeError(`transformVector: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Matrix4API(this.configuration).transformVector(options)).value;
    }

    /**
     * Build a translation matrix.
     *
     * @param translation The translation vector.
     *
     * @returns Build a translation matrix.
     */
    static translation(translation: Vector3): Matrix4Model;
    /**
     * Build a translation matrix.
     *
     * @param options Build a translation matrix.
     *
     * @returns Build a translation matrix.
     */
    static translation(options: Matrix4TranslationOptions): Matrix4Model;
    /**
     * Build a translation matrix.
     *
     * @param options Build a translation matrix.
     *
     * @returns Build a translation matrix.
     */
    static translation(...args: unknown[]): Matrix4Model {
        const options: Matrix4TranslationOptions =
            args.length === 1 && isMatrix4TranslationOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ translation: args[0] } as Matrix4TranslationOptions)
            : (() => {
                  throw new TypeError(`translation: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Matrix4API(this.configuration).translation(options)).value;
    }

    /**
     * Transpose a 4x4 matrix.
     *
     * @param value The matrix to transpose.
     *
     * @returns Transpose a 4x4 matrix.
     */
    static transpose(value: Matrix4Model): Matrix4Model;
    /**
     * Transpose a 4x4 matrix.
     *
     * @param options Transpose a 4x4 matrix.
     *
     * @returns Transpose a 4x4 matrix.
     */
    static transpose(options: Matrix4TransposeOptions): Matrix4Model;
    /**
     * Transpose a 4x4 matrix.
     *
     * @param options Transpose a 4x4 matrix.
     *
     * @returns Transpose a 4x4 matrix.
     */
    static transpose(...args: unknown[]): Matrix4Model {
        const options: Matrix4TransposeOptions =
            args.length === 1 && isMatrix4TransposeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Matrix4TransposeOptions)
            : (() => {
                  throw new TypeError(`transpose: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Matrix4API(this.configuration).transpose(options)).value;
    }
}
