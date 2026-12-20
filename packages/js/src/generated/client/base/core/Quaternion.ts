import type { Configuration } from '../../../runtime';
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
    static async conjugate(quaternion: QuaternionModel): Promise<QuaternionModel>;
    /**
     * Return the conjugate of a quaternion.
     *
     * @param options Return the conjugate of a quaternion.
     *
     * @returns Return the conjugate of a quaternion.
     */
    static async conjugate(options: QuaternionConjugateOptions): Promise<QuaternionModel>;
    /**
     * Return the conjugate of a quaternion.
     *
     * @param options Return the conjugate of a quaternion.
     *
     * @returns Return the conjugate of a quaternion.
     */
    static async conjugate(...args: unknown[]): Promise<QuaternionModel> {
        const options: QuaternionConjugateOptions =
            args.length === 1 && isQuaternionConjugateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ quaternion: args[0] } as QuaternionConjugateOptions)
            : (() => {
                  throw new TypeError(`conjugate: unsupported arguments`);
              })();
        return (await new QuaternionAPI(this.configuration).conjugate(options)).value;
    }

    /**
     * Compute the dot product of two quaternions.
     *
     * @param a The first quaternion.
     * @param b The second quaternion.
     *
     * @returns Compute the dot product of two quaternions.
     */
    static async dot(a: QuaternionModel, b: QuaternionModel): Promise<number>;
    /**
     * Compute the dot product of two quaternions.
     *
     * @param options Compute the dot product of two quaternions.
     *
     * @returns Compute the dot product of two quaternions.
     */
    static async dot(options: QuaternionDotOptions): Promise<number>;
    /**
     * Compute the dot product of two quaternions.
     *
     * @param options Compute the dot product of two quaternions.
     *
     * @returns Compute the dot product of two quaternions.
     */
    static async dot(...args: unknown[]): Promise<number> {
        const options: QuaternionDotOptions =
            args.length === 1 && isQuaternionDotOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as QuaternionDotOptions)
            : (() => {
                  throw new TypeError(`dot: unsupported arguments`);
              })();
        return (await new QuaternionAPI(this.configuration).dot(options)).value;
    }

    /**
     * Build a quaternion from an axis and an angle (radians).
     *
     * @param axis The rotation axis.
     * @param angle The rotation angle in radians.
     *
     * @returns Build a quaternion from an axis and an angle (radians).
     */
    static async fromAxisAngle(axis: Vector3, angle: number): Promise<QuaternionModel>;
    /**
     * Build a quaternion from an axis and an angle (radians).
     *
     * @param options Build a quaternion from an axis and an angle (radians).
     *
     * @returns Build a quaternion from an axis and an angle (radians).
     */
    static async fromAxisAngle(options: QuaternionFromAxisAngleOptions): Promise<QuaternionModel>;
    /**
     * Build a quaternion from an axis and an angle (radians).
     *
     * @param options Build a quaternion from an axis and an angle (radians).
     *
     * @returns Build a quaternion from an axis and an angle (radians).
     */
    static async fromAxisAngle(...args: unknown[]): Promise<QuaternionModel> {
        const options: QuaternionFromAxisAngleOptions =
            args.length === 1 && isQuaternionFromAxisAngleOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ axis: args[0], angle: args[1] } as QuaternionFromAxisAngleOptions)
            : (() => {
                  throw new TypeError(`fromAxisAngle: unsupported arguments`);
              })();
        return (await new QuaternionAPI(this.configuration).fromAxisAngle(options)).value;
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
    static async fromEuler(x: number, y: number, z: number): Promise<QuaternionModel>;
    /**
     * Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @param options Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @returns Build a quaternion from intrinsic XYZ Euler angles (radians).
     */
    static async fromEuler(options: QuaternionFromEulerOptions): Promise<QuaternionModel>;
    /**
     * Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @param options Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @returns Build a quaternion from intrinsic XYZ Euler angles (radians).
     */
    static async fromEuler(...args: unknown[]): Promise<QuaternionModel> {
        const options: QuaternionFromEulerOptions =
            args.length === 1 && isQuaternionFromEulerOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ x: args[0], y: args[1], z: args[2] } as QuaternionFromEulerOptions)
            : (() => {
                  throw new TypeError(`fromEuler: unsupported arguments`);
              })();
        return (await new QuaternionAPI(this.configuration).fromEuler(options)).value;
    }

    /**
     * Return the identity quaternion.
     *
     * @returns Return the identity quaternion.
     */
    static async identity(): Promise<QuaternionModel> {
        return (await new QuaternionAPI(this.configuration).identity({})).value;
    }

    /**
     * Return the length of a quaternion.
     *
     * @param quaternion The input quaternion.
     *
     * @returns Return the length of a quaternion.
     */
    static async length(quaternion: QuaternionModel): Promise<number>;
    /**
     * Return the length of a quaternion.
     *
     * @param options Return the length of a quaternion.
     *
     * @returns Return the length of a quaternion.
     */
    static async length(options: QuaternionLengthOptions): Promise<number>;
    /**
     * Return the length of a quaternion.
     *
     * @param options Return the length of a quaternion.
     *
     * @returns Return the length of a quaternion.
     */
    static async length(...args: unknown[]): Promise<number> {
        const options: QuaternionLengthOptions =
            args.length === 1 && isQuaternionLengthOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ quaternion: args[0] } as QuaternionLengthOptions)
            : (() => {
                  throw new TypeError(`length: unsupported arguments`);
              })();
        return (await new QuaternionAPI(this.configuration).length(options)).value;
    }

    /**
     * Multiply two quaternions.
     *
     * @param a The left quaternion.
     * @param b The right quaternion.
     *
     * @returns Multiply two quaternions.
     */
    static async multiply(a: QuaternionModel, b: QuaternionModel): Promise<QuaternionModel>;
    /**
     * Multiply two quaternions.
     *
     * @param options Multiply two quaternions.
     *
     * @returns Multiply two quaternions.
     */
    static async multiply(options: QuaternionMultiplyOptions): Promise<QuaternionModel>;
    /**
     * Multiply two quaternions.
     *
     * @param options Multiply two quaternions.
     *
     * @returns Multiply two quaternions.
     */
    static async multiply(...args: unknown[]): Promise<QuaternionModel> {
        const options: QuaternionMultiplyOptions =
            args.length === 1 && isQuaternionMultiplyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as QuaternionMultiplyOptions)
            : (() => {
                  throw new TypeError(`multiply: unsupported arguments`);
              })();
        return (await new QuaternionAPI(this.configuration).multiply(options)).value;
    }

    /**
     * Normalize a quaternion to unit length.
     *
     * @param quaternion The quaternion to normalize.
     *
     * @returns Normalize a quaternion to unit length.
     */
    static async normalize(quaternion: QuaternionModel): Promise<QuaternionModel>;
    /**
     * Normalize a quaternion to unit length.
     *
     * @param options Normalize a quaternion to unit length.
     *
     * @returns Normalize a quaternion to unit length.
     */
    static async normalize(options: QuaternionNormalizeOptions): Promise<QuaternionModel>;
    /**
     * Normalize a quaternion to unit length.
     *
     * @param options Normalize a quaternion to unit length.
     *
     * @returns Normalize a quaternion to unit length.
     */
    static async normalize(...args: unknown[]): Promise<QuaternionModel> {
        const options: QuaternionNormalizeOptions =
            args.length === 1 && isQuaternionNormalizeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ quaternion: args[0] } as QuaternionNormalizeOptions)
            : (() => {
                  throw new TypeError(`normalize: unsupported arguments`);
              })();
        return (await new QuaternionAPI(this.configuration).normalize(options)).value;
    }

    /**
     * Rotate a 3D vector by a quaternion.
     *
     * @param quaternion The rotation quaternion.
     * @param vector The vector to rotate.
     *
     * @returns Rotate a 3D vector by a quaternion.
     */
    static async rotateVector(quaternion: QuaternionModel, vector: Vector3): Promise<Vector3>;
    /**
     * Rotate a 3D vector by a quaternion.
     *
     * @param options Rotate a 3D vector by a quaternion.
     *
     * @returns Rotate a 3D vector by a quaternion.
     */
    static async rotateVector(options: QuaternionRotateVectorOptions): Promise<Vector3>;
    /**
     * Rotate a 3D vector by a quaternion.
     *
     * @param options Rotate a 3D vector by a quaternion.
     *
     * @returns Rotate a 3D vector by a quaternion.
     */
    static async rotateVector(...args: unknown[]): Promise<Vector3> {
        const options: QuaternionRotateVectorOptions =
            args.length === 1 && isQuaternionRotateVectorOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ quaternion: args[0], vector: args[1] } as QuaternionRotateVectorOptions)
            : (() => {
                  throw new TypeError(`rotateVector: unsupported arguments`);
              })();
        return (await new QuaternionAPI(this.configuration).rotateVector(options)).value;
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
    static async slerp(a: QuaternionModel, b: QuaternionModel, t: number): Promise<QuaternionModel>;
    /**
     * Spherically interpolate between two quaternions.
     *
     * @param options Spherically interpolate between two quaternions.
     *
     * @returns Spherically interpolate between two quaternions.
     */
    static async slerp(options: QuaternionSlerpOptions): Promise<QuaternionModel>;
    /**
     * Spherically interpolate between two quaternions.
     *
     * @param options Spherically interpolate between two quaternions.
     *
     * @returns Spherically interpolate between two quaternions.
     */
    static async slerp(...args: unknown[]): Promise<QuaternionModel> {
        const options: QuaternionSlerpOptions =
            args.length === 1 && isQuaternionSlerpOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ a: args[0], b: args[1], t: args[2] } as QuaternionSlerpOptions)
            : (() => {
                  throw new TypeError(`slerp: unsupported arguments`);
              })();
        return (await new QuaternionAPI(this.configuration).slerp(options)).value;
    }

    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param quaternion The quaternion to convert.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static async toMatrix(quaternion: QuaternionModel): Promise<Matrix4>;
    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param options Convert a quaternion to a rotation matrix.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static async toMatrix(options: QuaternionToMatrixOptions): Promise<Matrix4>;
    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param options Convert a quaternion to a rotation matrix.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static async toMatrix(...args: unknown[]): Promise<Matrix4> {
        const options: QuaternionToMatrixOptions =
            args.length === 1 && isQuaternionToMatrixOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ quaternion: args[0] } as QuaternionToMatrixOptions)
            : (() => {
                  throw new TypeError(`toMatrix: unsupported arguments`);
              })();
        return (await new QuaternionAPI(this.configuration).toMatrix(options)).value;
    }
}
