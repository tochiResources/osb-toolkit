import type { Configuration } from '../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../progress';
import { QuaternionAPI } from '../../../api/core/QuaternionAPI';
import type { Matrix4 } from '../../../models/core/Matrix4';
import type { Quaternion as QuaternionModel } from '../../../models/core/Quaternion';
import type { Vector3 } from '../../../models/core/Vector3';
import type { QuaternionConjugateOptions, QuaternionDotOptions, QuaternionFromAxisAngleOptions, QuaternionFromEulerOptions, QuaternionLengthOptions, QuaternionMultiplyOptions, QuaternionNormalizeOptions, QuaternionRotateVectorOptions, QuaternionSlerpOptions, QuaternionToMatrixOptions } from '../../options';
import { isQuaternionConjugateOptions, isQuaternionDotOptions, isQuaternionFromAxisAngleOptions, isQuaternionFromEulerOptions, isQuaternionLengthOptions, isQuaternionMultiplyOptions, isQuaternionNormalizeOptions, isQuaternionRotateVectorOptions, isQuaternionSlerpOptions, isQuaternionToMatrixOptions } from '../../options';

/**
 * The stateless osbClient `Quaternion` base client.
 */
export abstract class Quaternion {
    /** The stateless native bridge configuration resolved by the `Quaternion` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Quaternion` must be bound to a stateless native bridge.');
    }

    /** The generated `Quaternion` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Quaternion` must be bound to a stateless native bridge.');
    }

    /**
     * Return the conjugate of a quaternion.
     *
     * @param quaternion The input quaternion.
     *
     * @returns Return the conjugate of a quaternion.
     */
    static conjugate(quaternion: QuaternionModel): QuaternionModel;
    /**
     * Return the conjugate of a quaternion.
     *
     * @param options Return the conjugate of a quaternion.
     *
     * @returns Return the conjugate of a quaternion.
     */
    static conjugate(options: QuaternionConjugateOptions): QuaternionModel;
    /**
     * Return the conjugate of a quaternion.
     *
     * @param options Return the conjugate of a quaternion.
     *
     * @returns Return the conjugate of a quaternion.
     */
    static conjugate(...args: unknown[]): QuaternionModel {
        const options: QuaternionConjugateOptions =
            args.length === 1 && isQuaternionConjugateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ quaternion: args[0] } as QuaternionConjugateOptions)
            : (() => {
                  throw new TypeError(`conjugate: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new QuaternionAPI(this.configuration).conjugate(options)).value;
    }

    /**
     * Compute the dot product of two quaternions.
     *
     * @param a The first quaternion.
     * @param b The second quaternion.
     *
     * @returns Compute the dot product of two quaternions.
     */
    static dot(a: QuaternionModel, b: QuaternionModel): number;
    /**
     * Compute the dot product of two quaternions.
     *
     * @param options Compute the dot product of two quaternions.
     *
     * @returns Compute the dot product of two quaternions.
     */
    static dot(options: QuaternionDotOptions): number;
    /**
     * Compute the dot product of two quaternions.
     *
     * @param options Compute the dot product of two quaternions.
     *
     * @returns Compute the dot product of two quaternions.
     */
    static dot(...args: unknown[]): number {
        const options: QuaternionDotOptions =
            args.length === 1 && isQuaternionDotOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as QuaternionDotOptions)
            : (() => {
                  throw new TypeError(`dot: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new QuaternionAPI(this.configuration).dot(options)).value;
    }

    /**
     * Build a quaternion from an axis and an angle (radians).
     *
     * @param axis The rotation axis.
     * @param angle The rotation angle in radians.
     *
     * @returns Build a quaternion from an axis and an angle (radians).
     */
    static fromAxisAngle(axis: Vector3, angle: number): QuaternionModel;
    /**
     * Build a quaternion from an axis and an angle (radians).
     *
     * @param options Build a quaternion from an axis and an angle (radians).
     *
     * @returns Build a quaternion from an axis and an angle (radians).
     */
    static fromAxisAngle(options: QuaternionFromAxisAngleOptions): QuaternionModel;
    /**
     * Build a quaternion from an axis and an angle (radians).
     *
     * @param options Build a quaternion from an axis and an angle (radians).
     *
     * @returns Build a quaternion from an axis and an angle (radians).
     */
    static fromAxisAngle(...args: unknown[]): QuaternionModel {
        const options: QuaternionFromAxisAngleOptions =
            args.length === 1 && isQuaternionFromAxisAngleOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ axis: args[0], angle: args[1] } as QuaternionFromAxisAngleOptions)
            : (() => {
                  throw new TypeError(`fromAxisAngle: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new QuaternionAPI(this.configuration).fromAxisAngle(options)).value;
    }

    /**
     * Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @param x The X rotation in radians.
     * @param y The Y rotation in radians.
     * @param z The Z rotation in radians.
     *
     * @returns Build a quaternion from intrinsic XYZ Euler angles (radians).
     */
    static fromEuler(x: number, y: number, z: number): QuaternionModel;
    /**
     * Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @param options Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @returns Build a quaternion from intrinsic XYZ Euler angles (radians).
     */
    static fromEuler(options: QuaternionFromEulerOptions): QuaternionModel;
    /**
     * Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @param options Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @returns Build a quaternion from intrinsic XYZ Euler angles (radians).
     */
    static fromEuler(...args: unknown[]): QuaternionModel {
        const options: QuaternionFromEulerOptions =
            args.length === 1 && isQuaternionFromEulerOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ x: args[0], y: args[1], z: args[2] } as QuaternionFromEulerOptions)
            : (() => {
                  throw new TypeError(`fromEuler: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new QuaternionAPI(this.configuration).fromEuler(options)).value;
    }

    /**
     * Return the identity quaternion.
     *
     * @returns Return the identity quaternion.
     */
    static identity(): QuaternionModel {
        return new QuaternionAPI(this.configuration).identity({}).value;
    }

    /**
     * Return the length of a quaternion.
     *
     * @param quaternion The input quaternion.
     *
     * @returns Return the length of a quaternion.
     */
    static length(quaternion: QuaternionModel): number;
    /**
     * Return the length of a quaternion.
     *
     * @param options Return the length of a quaternion.
     *
     * @returns Return the length of a quaternion.
     */
    static length(options: QuaternionLengthOptions): number;
    /**
     * Return the length of a quaternion.
     *
     * @param options Return the length of a quaternion.
     *
     * @returns Return the length of a quaternion.
     */
    static length(...args: unknown[]): number {
        const options: QuaternionLengthOptions =
            args.length === 1 && isQuaternionLengthOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ quaternion: args[0] } as QuaternionLengthOptions)
            : (() => {
                  throw new TypeError(`length: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new QuaternionAPI(this.configuration).length(options)).value;
    }

    /**
     * Multiply two quaternions.
     *
     * @param a The left quaternion.
     * @param b The right quaternion.
     *
     * @returns Multiply two quaternions.
     */
    static multiply(a: QuaternionModel, b: QuaternionModel): QuaternionModel;
    /**
     * Multiply two quaternions.
     *
     * @param options Multiply two quaternions.
     *
     * @returns Multiply two quaternions.
     */
    static multiply(options: QuaternionMultiplyOptions): QuaternionModel;
    /**
     * Multiply two quaternions.
     *
     * @param options Multiply two quaternions.
     *
     * @returns Multiply two quaternions.
     */
    static multiply(...args: unknown[]): QuaternionModel {
        const options: QuaternionMultiplyOptions =
            args.length === 1 && isQuaternionMultiplyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as QuaternionMultiplyOptions)
            : (() => {
                  throw new TypeError(`multiply: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new QuaternionAPI(this.configuration).multiply(options)).value;
    }

    /**
     * Normalize a quaternion to unit length.
     *
     * @param quaternion The quaternion to normalize.
     *
     * @returns Normalize a quaternion to unit length.
     */
    static normalize(quaternion: QuaternionModel): QuaternionModel;
    /**
     * Normalize a quaternion to unit length.
     *
     * @param options Normalize a quaternion to unit length.
     *
     * @returns Normalize a quaternion to unit length.
     */
    static normalize(options: QuaternionNormalizeOptions): QuaternionModel;
    /**
     * Normalize a quaternion to unit length.
     *
     * @param options Normalize a quaternion to unit length.
     *
     * @returns Normalize a quaternion to unit length.
     */
    static normalize(...args: unknown[]): QuaternionModel {
        const options: QuaternionNormalizeOptions =
            args.length === 1 && isQuaternionNormalizeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ quaternion: args[0] } as QuaternionNormalizeOptions)
            : (() => {
                  throw new TypeError(`normalize: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new QuaternionAPI(this.configuration).normalize(options)).value;
    }

    /**
     * Rotate a 3D vector by a quaternion.
     *
     * @param quaternion The rotation quaternion.
     * @param vector The vector to rotate.
     *
     * @returns Rotate a 3D vector by a quaternion.
     */
    static rotateVector(quaternion: QuaternionModel, vector: Vector3): Vector3;
    /**
     * Rotate a 3D vector by a quaternion.
     *
     * @param options Rotate a 3D vector by a quaternion.
     *
     * @returns Rotate a 3D vector by a quaternion.
     */
    static rotateVector(options: QuaternionRotateVectorOptions): Vector3;
    /**
     * Rotate a 3D vector by a quaternion.
     *
     * @param options Rotate a 3D vector by a quaternion.
     *
     * @returns Rotate a 3D vector by a quaternion.
     */
    static rotateVector(...args: unknown[]): Vector3 {
        const options: QuaternionRotateVectorOptions =
            args.length === 1 && isQuaternionRotateVectorOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ quaternion: args[0], vector: args[1] } as QuaternionRotateVectorOptions)
            : (() => {
                  throw new TypeError(`rotateVector: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new QuaternionAPI(this.configuration).rotateVector(options)).value;
    }

    /**
     * Spherically interpolate between two quaternions.
     *
     * @param a The quaternion at `t = 0`.
     * @param b The quaternion at `t = 1`.
     * @param t The interpolation factor.
     *
     * @returns Spherically interpolate between two quaternions.
     */
    static slerp(a: QuaternionModel, b: QuaternionModel, t: number): QuaternionModel;
    /**
     * Spherically interpolate between two quaternions.
     *
     * @param options Spherically interpolate between two quaternions.
     *
     * @returns Spherically interpolate between two quaternions.
     */
    static slerp(options: QuaternionSlerpOptions): QuaternionModel;
    /**
     * Spherically interpolate between two quaternions.
     *
     * @param options Spherically interpolate between two quaternions.
     *
     * @returns Spherically interpolate between two quaternions.
     */
    static slerp(...args: unknown[]): QuaternionModel {
        const options: QuaternionSlerpOptions =
            args.length === 1 && isQuaternionSlerpOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ a: args[0], b: args[1], t: args[2] } as QuaternionSlerpOptions)
            : (() => {
                  throw new TypeError(`slerp: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new QuaternionAPI(this.configuration).slerp(options)).value;
    }

    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param quaternion The quaternion to convert.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static toMatrix(quaternion: QuaternionModel): Matrix4;
    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param options Convert a quaternion to a rotation matrix.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static toMatrix(options: QuaternionToMatrixOptions): Matrix4;
    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param options Convert a quaternion to a rotation matrix.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static toMatrix(...args: unknown[]): Matrix4 {
        const options: QuaternionToMatrixOptions =
            args.length === 1 && isQuaternionToMatrixOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ quaternion: args[0] } as QuaternionToMatrixOptions)
            : (() => {
                  throw new TypeError(`toMatrix: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new QuaternionAPI(this.configuration).toMatrix(options)).value;
    }
}
