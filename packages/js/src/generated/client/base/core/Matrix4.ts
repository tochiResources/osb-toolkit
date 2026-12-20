import type { Configuration } from '../../../runtime';
import { Matrix4API } from '../../../api/core/Matrix4API';
import { syncBridgeCall } from '../../../bridge';
import type { Matrix4 as Matrix4Model } from '../../../models/core/Matrix4';
import type { Quaternion } from '../../../models/core/Quaternion';
import type { Vector3 } from '../../../models/core/Vector3';
import type { Vector4 } from '../../../models/core/Vector4';
import { Matrix4DeterminantRequestToJSON } from '../../../models/api/core/Matrix4DeterminantRequest';
import { Matrix4FromEulerRequestToJSON } from '../../../models/api/core/Matrix4FromEulerRequest';
import { Matrix4FromQuaternionRequestToJSON } from '../../../models/api/core/Matrix4FromQuaternionRequest';
import { Matrix4LookAtRequestToJSON } from '../../../models/api/core/Matrix4LookAtRequest';
import { Matrix4MultiplyRequestToJSON } from '../../../models/api/core/Matrix4MultiplyRequest';
import { Matrix4OrthographicRequestToJSON } from '../../../models/api/core/Matrix4OrthographicRequest';
import { Matrix4PerspectiveRequestToJSON } from '../../../models/api/core/Matrix4PerspectiveRequest';
import { Matrix4ResultFromJSON } from '../../../models/api/core/Matrix4Result';
import { Matrix4RotationXRequestToJSON } from '../../../models/api/core/Matrix4RotationXRequest';
import { Matrix4RotationYRequestToJSON } from '../../../models/api/core/Matrix4RotationYRequest';
import { Matrix4RotationZRequestToJSON } from '../../../models/api/core/Matrix4RotationZRequest';
import { Matrix4ScaleRequestToJSON } from '../../../models/api/core/Matrix4ScaleRequest';
import { Matrix4TransformPointRequestToJSON } from '../../../models/api/core/Matrix4TransformPointRequest';
import { Matrix4TransformVectorRequestToJSON } from '../../../models/api/core/Matrix4TransformVectorRequest';
import { Matrix4TranslationRequestToJSON } from '../../../models/api/core/Matrix4TranslationRequest';
import { Matrix4TransposeRequestToJSON } from '../../../models/api/core/Matrix4TransposeRequest';
import { ScalarResultFromJSON } from '../../../models/api/core/ScalarResult';
import { Vector3ResultFromJSON } from '../../../models/api/core/Vector3Result';
import { Vector4ResultFromJSON } from '../../../models/api/core/Vector4Result';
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
    static async determinant(value: Matrix4Model): Promise<number>;
    /**
     * Compute the determinant of a 4x4 matrix.
     *
     * @param options Compute the determinant of a 4x4 matrix.
     *
     * @returns Compute the determinant of a 4x4 matrix.
     */
    static async determinant(options: Matrix4DeterminantOptions): Promise<number>;
    /**
     * Compute the determinant of a 4x4 matrix.
     *
     * @param options Compute the determinant of a 4x4 matrix.
     *
     * @returns Compute the determinant of a 4x4 matrix.
     */
    static async determinant(...args: unknown[]): Promise<number> {
        const options: Matrix4DeterminantOptions =
            args.length === 1 && isMatrix4DeterminantOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Matrix4DeterminantOptions)
            : (() => {
                  throw new TypeError(`determinant: unsupported arguments`);
              })();
        return (await new Matrix4API(this.configuration).determinant(options)).value;
    }

    /**
     * Compute the determinant of a 4x4 matrix.
     *
     * Synchronous variant of `determinant`.
     *
     * @param value The input matrix.
     *
     * @returns Compute the determinant of a 4x4 matrix.
     */
    static determinantSync(value: Matrix4Model): number;
    /**
     * Compute the determinant of a 4x4 matrix.
     *
     * Synchronous variant of `determinant`.
     *
     * @param options Compute the determinant of a 4x4 matrix.
     *
     * @returns Compute the determinant of a 4x4 matrix.
     */
    static determinantSync(options: Matrix4DeterminantOptions): number;
    /**
     * Compute the determinant of a 4x4 matrix.
     *
     * Synchronous variant of `determinant`.
     *
     * @param options Compute the determinant of a 4x4 matrix.
     *
     * @returns Compute the determinant of a 4x4 matrix.
     */
    static determinantSync(...args: unknown[]): number {
        const options: Matrix4DeterminantOptions =
            args.length === 1 && isMatrix4DeterminantOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Matrix4DeterminantOptions)
            : (() => {
                  throw new TypeError(`determinant: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Matrix4.determinant', Matrix4DeterminantRequestToJSON(options), ScalarResultFromJSON)).value;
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
    static async fromEuler(x: number, y: number, z: number): Promise<Matrix4Model>;
    /**
     * Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @param options Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @returns Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     */
    static async fromEuler(options: Matrix4FromEulerOptions): Promise<Matrix4Model>;
    /**
     * Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @param options Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @returns Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     */
    static async fromEuler(...args: unknown[]): Promise<Matrix4Model> {
        const options: Matrix4FromEulerOptions =
            args.length === 1 && isMatrix4FromEulerOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ x: args[0], y: args[1], z: args[2] } as Matrix4FromEulerOptions)
            : (() => {
                  throw new TypeError(`fromEuler: unsupported arguments`);
              })();
        return (await new Matrix4API(this.configuration).fromEuler(options)).value;
    }

    /**
     * Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * Synchronous variant of `fromEuler`.
     *
     * @param x The X rotation in radians.
     * @param y The Y rotation in radians.
     * @param z The Z rotation in radians.
     *
     * @returns Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     */
    static fromEulerSync(x: number, y: number, z: number): Matrix4Model;
    /**
     * Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * Synchronous variant of `fromEuler`.
     *
     * @param options Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @returns Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     */
    static fromEulerSync(options: Matrix4FromEulerOptions): Matrix4Model;
    /**
     * Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * Synchronous variant of `fromEuler`.
     *
     * @param options Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @returns Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     */
    static fromEulerSync(...args: unknown[]): Matrix4Model {
        const options: Matrix4FromEulerOptions =
            args.length === 1 && isMatrix4FromEulerOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ x: args[0], y: args[1], z: args[2] } as Matrix4FromEulerOptions)
            : (() => {
                  throw new TypeError(`fromEuler: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Matrix4.fromEuler', Matrix4FromEulerRequestToJSON(options), Matrix4ResultFromJSON)).value;
    }

    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param quaternion The quaternion to convert.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static async fromQuaternion(quaternion: Quaternion): Promise<Matrix4Model>;
    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param options Convert a quaternion to a rotation matrix.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static async fromQuaternion(options: Matrix4FromQuaternionOptions): Promise<Matrix4Model>;
    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param options Convert a quaternion to a rotation matrix.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static async fromQuaternion(...args: unknown[]): Promise<Matrix4Model> {
        const options: Matrix4FromQuaternionOptions =
            args.length === 1 && isMatrix4FromQuaternionOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ quaternion: args[0] } as Matrix4FromQuaternionOptions)
            : (() => {
                  throw new TypeError(`fromQuaternion: unsupported arguments`);
              })();
        return (await new Matrix4API(this.configuration).fromQuaternion(options)).value;
    }

    /**
     * Convert a quaternion to a rotation matrix.
     *
     * Synchronous variant of `fromQuaternion`.
     *
     * @param quaternion The quaternion to convert.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static fromQuaternionSync(quaternion: Quaternion): Matrix4Model;
    /**
     * Convert a quaternion to a rotation matrix.
     *
     * Synchronous variant of `fromQuaternion`.
     *
     * @param options Convert a quaternion to a rotation matrix.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static fromQuaternionSync(options: Matrix4FromQuaternionOptions): Matrix4Model;
    /**
     * Convert a quaternion to a rotation matrix.
     *
     * Synchronous variant of `fromQuaternion`.
     *
     * @param options Convert a quaternion to a rotation matrix.
     *
     * @returns Convert a quaternion to a rotation matrix.
     */
    static fromQuaternionSync(...args: unknown[]): Matrix4Model {
        const options: Matrix4FromQuaternionOptions =
            args.length === 1 && isMatrix4FromQuaternionOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ quaternion: args[0] } as Matrix4FromQuaternionOptions)
            : (() => {
                  throw new TypeError(`fromQuaternion: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Matrix4.fromQuaternion', Matrix4FromQuaternionRequestToJSON(options), Matrix4ResultFromJSON)).value;
    }

    /**
     * Return the 4x4 identity matrix.
     *
     * @returns Return the 4x4 identity matrix.
     */
    static async identity(): Promise<Matrix4Model> {
        return (await new Matrix4API(this.configuration).identity({})).value;
    }

    /**
     * Return the 4x4 identity matrix.
     *
     * Synchronous variant of `identity`.
     *
     * @returns Return the 4x4 identity matrix.
     */
    static identitySync(): Matrix4Model {
        return (syncBridgeCall(this.configuration, 'Matrix4.identity', {}, Matrix4ResultFromJSON)).value;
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
    static async lookAt(eye: Vector3, target: Vector3, up: Vector3): Promise<Matrix4Model>;
    /**
     * Build a right-handed look-at view matrix.
     *
     * @param options Build a right-handed look-at view matrix.
     *
     * @returns Build a right-handed look-at view matrix.
     */
    static async lookAt(options: Matrix4LookAtOptions): Promise<Matrix4Model>;
    /**
     * Build a right-handed look-at view matrix.
     *
     * @param options Build a right-handed look-at view matrix.
     *
     * @returns Build a right-handed look-at view matrix.
     */
    static async lookAt(...args: unknown[]): Promise<Matrix4Model> {
        const options: Matrix4LookAtOptions =
            args.length === 1 && isMatrix4LookAtOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ eye: args[0], target: args[1], up: args[2] } as Matrix4LookAtOptions)
            : (() => {
                  throw new TypeError(`lookAt: unsupported arguments`);
              })();
        return (await new Matrix4API(this.configuration).lookAt(options)).value;
    }

    /**
     * Build a right-handed look-at view matrix.
     *
     * Synchronous variant of `lookAt`.
     *
     * @param eye The eye position.
     * @param target The look-at target.
     * @param up The up vector.
     *
     * @returns Build a right-handed look-at view matrix.
     */
    static lookAtSync(eye: Vector3, target: Vector3, up: Vector3): Matrix4Model;
    /**
     * Build a right-handed look-at view matrix.
     *
     * Synchronous variant of `lookAt`.
     *
     * @param options Build a right-handed look-at view matrix.
     *
     * @returns Build a right-handed look-at view matrix.
     */
    static lookAtSync(options: Matrix4LookAtOptions): Matrix4Model;
    /**
     * Build a right-handed look-at view matrix.
     *
     * Synchronous variant of `lookAt`.
     *
     * @param options Build a right-handed look-at view matrix.
     *
     * @returns Build a right-handed look-at view matrix.
     */
    static lookAtSync(...args: unknown[]): Matrix4Model {
        const options: Matrix4LookAtOptions =
            args.length === 1 && isMatrix4LookAtOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ eye: args[0], target: args[1], up: args[2] } as Matrix4LookAtOptions)
            : (() => {
                  throw new TypeError(`lookAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Matrix4.lookAt', Matrix4LookAtRequestToJSON(options), Matrix4ResultFromJSON)).value;
    }

    /**
     * Multiply two 4x4 matrices.
     *
     * @param a The left matrix.
     * @param b The right matrix.
     *
     * @returns Multiply two 4x4 matrices.
     */
    static async multiply(a: Matrix4Model, b: Matrix4Model): Promise<Matrix4Model>;
    /**
     * Multiply two 4x4 matrices.
     *
     * @param options Multiply two 4x4 matrices.
     *
     * @returns Multiply two 4x4 matrices.
     */
    static async multiply(options: Matrix4MultiplyOptions): Promise<Matrix4Model>;
    /**
     * Multiply two 4x4 matrices.
     *
     * @param options Multiply two 4x4 matrices.
     *
     * @returns Multiply two 4x4 matrices.
     */
    static async multiply(...args: unknown[]): Promise<Matrix4Model> {
        const options: Matrix4MultiplyOptions =
            args.length === 1 && isMatrix4MultiplyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Matrix4MultiplyOptions)
            : (() => {
                  throw new TypeError(`multiply: unsupported arguments`);
              })();
        return (await new Matrix4API(this.configuration).multiply(options)).value;
    }

    /**
     * Multiply two 4x4 matrices.
     *
     * Synchronous variant of `multiply`.
     *
     * @param a The left matrix.
     * @param b The right matrix.
     *
     * @returns Multiply two 4x4 matrices.
     */
    static multiplySync(a: Matrix4Model, b: Matrix4Model): Matrix4Model;
    /**
     * Multiply two 4x4 matrices.
     *
     * Synchronous variant of `multiply`.
     *
     * @param options Multiply two 4x4 matrices.
     *
     * @returns Multiply two 4x4 matrices.
     */
    static multiplySync(options: Matrix4MultiplyOptions): Matrix4Model;
    /**
     * Multiply two 4x4 matrices.
     *
     * Synchronous variant of `multiply`.
     *
     * @param options Multiply two 4x4 matrices.
     *
     * @returns Multiply two 4x4 matrices.
     */
    static multiplySync(...args: unknown[]): Matrix4Model {
        const options: Matrix4MultiplyOptions =
            args.length === 1 && isMatrix4MultiplyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Matrix4MultiplyOptions)
            : (() => {
                  throw new TypeError(`multiply: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Matrix4.multiply', Matrix4MultiplyRequestToJSON(options), Matrix4ResultFromJSON)).value;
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
    static async orthographic(left: number, right: number, bottom: number, top: number, near: number, far: number): Promise<Matrix4Model>;
    /**
     * Build a right-handed orthographic projection matrix.
     *
     * @param options Build a right-handed orthographic projection matrix.
     *
     * @returns Build a right-handed orthographic projection matrix.
     */
    static async orthographic(options: Matrix4OrthographicOptions): Promise<Matrix4Model>;
    /**
     * Build a right-handed orthographic projection matrix.
     *
     * @param options Build a right-handed orthographic projection matrix.
     *
     * @returns Build a right-handed orthographic projection matrix.
     */
    static async orthographic(...args: unknown[]): Promise<Matrix4Model> {
        const options: Matrix4OrthographicOptions =
            args.length === 1 && isMatrix4OrthographicOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ left: args[0], right: args[1], bottom: args[2], top: args[3], near: args[4], far: args[5] } as Matrix4OrthographicOptions)
            : (() => {
                  throw new TypeError(`orthographic: unsupported arguments`);
              })();
        return (await new Matrix4API(this.configuration).orthographic(options)).value;
    }

    /**
     * Build a right-handed orthographic projection matrix.
     *
     * Synchronous variant of `orthographic`.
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
    static orthographicSync(left: number, right: number, bottom: number, top: number, near: number, far: number): Matrix4Model;
    /**
     * Build a right-handed orthographic projection matrix.
     *
     * Synchronous variant of `orthographic`.
     *
     * @param options Build a right-handed orthographic projection matrix.
     *
     * @returns Build a right-handed orthographic projection matrix.
     */
    static orthographicSync(options: Matrix4OrthographicOptions): Matrix4Model;
    /**
     * Build a right-handed orthographic projection matrix.
     *
     * Synchronous variant of `orthographic`.
     *
     * @param options Build a right-handed orthographic projection matrix.
     *
     * @returns Build a right-handed orthographic projection matrix.
     */
    static orthographicSync(...args: unknown[]): Matrix4Model {
        const options: Matrix4OrthographicOptions =
            args.length === 1 && isMatrix4OrthographicOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ left: args[0], right: args[1], bottom: args[2], top: args[3], near: args[4], far: args[5] } as Matrix4OrthographicOptions)
            : (() => {
                  throw new TypeError(`orthographic: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Matrix4.orthographic', Matrix4OrthographicRequestToJSON(options), Matrix4ResultFromJSON)).value;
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
    static async perspective(fovY: number, aspect: number, near: number, far: number): Promise<Matrix4Model>;
    /**
     * Build a right-handed perspective projection matrix.
     *
     * @param options Build a right-handed perspective projection matrix.
     *
     * @returns Build a right-handed perspective projection matrix.
     */
    static async perspective(options: Matrix4PerspectiveOptions): Promise<Matrix4Model>;
    /**
     * Build a right-handed perspective projection matrix.
     *
     * @param options Build a right-handed perspective projection matrix.
     *
     * @returns Build a right-handed perspective projection matrix.
     */
    static async perspective(...args: unknown[]): Promise<Matrix4Model> {
        const options: Matrix4PerspectiveOptions =
            args.length === 1 && isMatrix4PerspectiveOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ fovY: args[0], aspect: args[1], near: args[2], far: args[3] } as Matrix4PerspectiveOptions)
            : (() => {
                  throw new TypeError(`perspective: unsupported arguments`);
              })();
        return (await new Matrix4API(this.configuration).perspective(options)).value;
    }

    /**
     * Build a right-handed perspective projection matrix.
     *
     * Synchronous variant of `perspective`.
     *
     * @param fovY The vertical field of view in radians.
     * @param aspect The aspect ratio (width / height).
     * @param near The near clip distance.
     * @param far The far clip distance.
     *
     * @returns Build a right-handed perspective projection matrix.
     */
    static perspectiveSync(fovY: number, aspect: number, near: number, far: number): Matrix4Model;
    /**
     * Build a right-handed perspective projection matrix.
     *
     * Synchronous variant of `perspective`.
     *
     * @param options Build a right-handed perspective projection matrix.
     *
     * @returns Build a right-handed perspective projection matrix.
     */
    static perspectiveSync(options: Matrix4PerspectiveOptions): Matrix4Model;
    /**
     * Build a right-handed perspective projection matrix.
     *
     * Synchronous variant of `perspective`.
     *
     * @param options Build a right-handed perspective projection matrix.
     *
     * @returns Build a right-handed perspective projection matrix.
     */
    static perspectiveSync(...args: unknown[]): Matrix4Model {
        const options: Matrix4PerspectiveOptions =
            args.length === 1 && isMatrix4PerspectiveOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ fovY: args[0], aspect: args[1], near: args[2], far: args[3] } as Matrix4PerspectiveOptions)
            : (() => {
                  throw new TypeError(`perspective: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Matrix4.perspective', Matrix4PerspectiveRequestToJSON(options), Matrix4ResultFromJSON)).value;
    }

    /**
     * Build a rotation matrix around the X axis (radians).
     *
     * @param angle The rotation angle in radians.
     *
     * @returns Build a rotation matrix around the X axis (radians).
     */
    static async rotationX(angle: number): Promise<Matrix4Model>;
    /**
     * Build a rotation matrix around the X axis (radians).
     *
     * @param options Build a rotation matrix around the X axis (radians).
     *
     * @returns Build a rotation matrix around the X axis (radians).
     */
    static async rotationX(options: Matrix4RotationXOptions): Promise<Matrix4Model>;
    /**
     * Build a rotation matrix around the X axis (radians).
     *
     * @param options Build a rotation matrix around the X axis (radians).
     *
     * @returns Build a rotation matrix around the X axis (radians).
     */
    static async rotationX(...args: unknown[]): Promise<Matrix4Model> {
        const options: Matrix4RotationXOptions =
            args.length === 1 && isMatrix4RotationXOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ angle: args[0] } as Matrix4RotationXOptions)
            : (() => {
                  throw new TypeError(`rotationX: unsupported arguments`);
              })();
        return (await new Matrix4API(this.configuration).rotationX(options)).value;
    }

    /**
     * Build a rotation matrix around the X axis (radians).
     *
     * Synchronous variant of `rotationX`.
     *
     * @param angle The rotation angle in radians.
     *
     * @returns Build a rotation matrix around the X axis (radians).
     */
    static rotationXSync(angle: number): Matrix4Model;
    /**
     * Build a rotation matrix around the X axis (radians).
     *
     * Synchronous variant of `rotationX`.
     *
     * @param options Build a rotation matrix around the X axis (radians).
     *
     * @returns Build a rotation matrix around the X axis (radians).
     */
    static rotationXSync(options: Matrix4RotationXOptions): Matrix4Model;
    /**
     * Build a rotation matrix around the X axis (radians).
     *
     * Synchronous variant of `rotationX`.
     *
     * @param options Build a rotation matrix around the X axis (radians).
     *
     * @returns Build a rotation matrix around the X axis (radians).
     */
    static rotationXSync(...args: unknown[]): Matrix4Model {
        const options: Matrix4RotationXOptions =
            args.length === 1 && isMatrix4RotationXOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ angle: args[0] } as Matrix4RotationXOptions)
            : (() => {
                  throw new TypeError(`rotationX: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Matrix4.rotationX', Matrix4RotationXRequestToJSON(options), Matrix4ResultFromJSON)).value;
    }

    /**
     * Build a rotation matrix around the Y axis (radians).
     *
     * @param angle The rotation angle in radians.
     *
     * @returns Build a rotation matrix around the Y axis (radians).
     */
    static async rotationY(angle: number): Promise<Matrix4Model>;
    /**
     * Build a rotation matrix around the Y axis (radians).
     *
     * @param options Build a rotation matrix around the Y axis (radians).
     *
     * @returns Build a rotation matrix around the Y axis (radians).
     */
    static async rotationY(options: Matrix4RotationYOptions): Promise<Matrix4Model>;
    /**
     * Build a rotation matrix around the Y axis (radians).
     *
     * @param options Build a rotation matrix around the Y axis (radians).
     *
     * @returns Build a rotation matrix around the Y axis (radians).
     */
    static async rotationY(...args: unknown[]): Promise<Matrix4Model> {
        const options: Matrix4RotationYOptions =
            args.length === 1 && isMatrix4RotationYOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ angle: args[0] } as Matrix4RotationYOptions)
            : (() => {
                  throw new TypeError(`rotationY: unsupported arguments`);
              })();
        return (await new Matrix4API(this.configuration).rotationY(options)).value;
    }

    /**
     * Build a rotation matrix around the Y axis (radians).
     *
     * Synchronous variant of `rotationY`.
     *
     * @param angle The rotation angle in radians.
     *
     * @returns Build a rotation matrix around the Y axis (radians).
     */
    static rotationYSync(angle: number): Matrix4Model;
    /**
     * Build a rotation matrix around the Y axis (radians).
     *
     * Synchronous variant of `rotationY`.
     *
     * @param options Build a rotation matrix around the Y axis (radians).
     *
     * @returns Build a rotation matrix around the Y axis (radians).
     */
    static rotationYSync(options: Matrix4RotationYOptions): Matrix4Model;
    /**
     * Build a rotation matrix around the Y axis (radians).
     *
     * Synchronous variant of `rotationY`.
     *
     * @param options Build a rotation matrix around the Y axis (radians).
     *
     * @returns Build a rotation matrix around the Y axis (radians).
     */
    static rotationYSync(...args: unknown[]): Matrix4Model {
        const options: Matrix4RotationYOptions =
            args.length === 1 && isMatrix4RotationYOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ angle: args[0] } as Matrix4RotationYOptions)
            : (() => {
                  throw new TypeError(`rotationY: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Matrix4.rotationY', Matrix4RotationYRequestToJSON(options), Matrix4ResultFromJSON)).value;
    }

    /**
     * Build a rotation matrix around the Z axis (radians).
     *
     * @param angle The rotation angle in radians.
     *
     * @returns Build a rotation matrix around the Z axis (radians).
     */
    static async rotationZ(angle: number): Promise<Matrix4Model>;
    /**
     * Build a rotation matrix around the Z axis (radians).
     *
     * @param options Build a rotation matrix around the Z axis (radians).
     *
     * @returns Build a rotation matrix around the Z axis (radians).
     */
    static async rotationZ(options: Matrix4RotationZOptions): Promise<Matrix4Model>;
    /**
     * Build a rotation matrix around the Z axis (radians).
     *
     * @param options Build a rotation matrix around the Z axis (radians).
     *
     * @returns Build a rotation matrix around the Z axis (radians).
     */
    static async rotationZ(...args: unknown[]): Promise<Matrix4Model> {
        const options: Matrix4RotationZOptions =
            args.length === 1 && isMatrix4RotationZOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ angle: args[0] } as Matrix4RotationZOptions)
            : (() => {
                  throw new TypeError(`rotationZ: unsupported arguments`);
              })();
        return (await new Matrix4API(this.configuration).rotationZ(options)).value;
    }

    /**
     * Build a rotation matrix around the Z axis (radians).
     *
     * Synchronous variant of `rotationZ`.
     *
     * @param angle The rotation angle in radians.
     *
     * @returns Build a rotation matrix around the Z axis (radians).
     */
    static rotationZSync(angle: number): Matrix4Model;
    /**
     * Build a rotation matrix around the Z axis (radians).
     *
     * Synchronous variant of `rotationZ`.
     *
     * @param options Build a rotation matrix around the Z axis (radians).
     *
     * @returns Build a rotation matrix around the Z axis (radians).
     */
    static rotationZSync(options: Matrix4RotationZOptions): Matrix4Model;
    /**
     * Build a rotation matrix around the Z axis (radians).
     *
     * Synchronous variant of `rotationZ`.
     *
     * @param options Build a rotation matrix around the Z axis (radians).
     *
     * @returns Build a rotation matrix around the Z axis (radians).
     */
    static rotationZSync(...args: unknown[]): Matrix4Model {
        const options: Matrix4RotationZOptions =
            args.length === 1 && isMatrix4RotationZOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ angle: args[0] } as Matrix4RotationZOptions)
            : (() => {
                  throw new TypeError(`rotationZ: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Matrix4.rotationZ', Matrix4RotationZRequestToJSON(options), Matrix4ResultFromJSON)).value;
    }

    /**
     * Build a scale matrix.
     *
     * @param scale The per-axis scale.
     *
     * @returns Build a scale matrix.
     */
    static async scale(scale: Vector3): Promise<Matrix4Model>;
    /**
     * Build a scale matrix.
     *
     * @param options Build a scale matrix.
     *
     * @returns Build a scale matrix.
     */
    static async scale(options: Matrix4ScaleOptions): Promise<Matrix4Model>;
    /**
     * Build a scale matrix.
     *
     * @param options Build a scale matrix.
     *
     * @returns Build a scale matrix.
     */
    static async scale(...args: unknown[]): Promise<Matrix4Model> {
        const options: Matrix4ScaleOptions =
            args.length === 1 && isMatrix4ScaleOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ scale: args[0] } as Matrix4ScaleOptions)
            : (() => {
                  throw new TypeError(`scale: unsupported arguments`);
              })();
        return (await new Matrix4API(this.configuration).scale(options)).value;
    }

    /**
     * Build a scale matrix.
     *
     * Synchronous variant of `scale`.
     *
     * @param scale The per-axis scale.
     *
     * @returns Build a scale matrix.
     */
    static scaleSync(scale: Vector3): Matrix4Model;
    /**
     * Build a scale matrix.
     *
     * Synchronous variant of `scale`.
     *
     * @param options Build a scale matrix.
     *
     * @returns Build a scale matrix.
     */
    static scaleSync(options: Matrix4ScaleOptions): Matrix4Model;
    /**
     * Build a scale matrix.
     *
     * Synchronous variant of `scale`.
     *
     * @param options Build a scale matrix.
     *
     * @returns Build a scale matrix.
     */
    static scaleSync(...args: unknown[]): Matrix4Model {
        const options: Matrix4ScaleOptions =
            args.length === 1 && isMatrix4ScaleOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ scale: args[0] } as Matrix4ScaleOptions)
            : (() => {
                  throw new TypeError(`scale: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Matrix4.scale', Matrix4ScaleRequestToJSON(options), Matrix4ResultFromJSON)).value;
    }

    /**
     * Project a 3D point through a 4x4 matrix.
     *
     * @param matrix The transform matrix.
     * @param point The point to transform.
     *
     * @returns Project a 3D point through a 4x4 matrix.
     */
    static async transformPoint(matrix: Matrix4Model, point: Vector3): Promise<Vector3>;
    /**
     * Project a 3D point through a 4x4 matrix.
     *
     * @param options Project a 3D point through a 4x4 matrix.
     *
     * @returns Project a 3D point through a 4x4 matrix.
     */
    static async transformPoint(options: Matrix4TransformPointOptions): Promise<Vector3>;
    /**
     * Project a 3D point through a 4x4 matrix.
     *
     * @param options Project a 3D point through a 4x4 matrix.
     *
     * @returns Project a 3D point through a 4x4 matrix.
     */
    static async transformPoint(...args: unknown[]): Promise<Vector3> {
        const options: Matrix4TransformPointOptions =
            args.length === 1 && isMatrix4TransformPointOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ matrix: args[0], point: args[1] } as Matrix4TransformPointOptions)
            : (() => {
                  throw new TypeError(`transformPoint: unsupported arguments`);
              })();
        return (await new Matrix4API(this.configuration).transformPoint(options)).value;
    }

    /**
     * Project a 3D point through a 4x4 matrix.
     *
     * Synchronous variant of `transformPoint`.
     *
     * @param matrix The transform matrix.
     * @param point The point to transform.
     *
     * @returns Project a 3D point through a 4x4 matrix.
     */
    static transformPointSync(matrix: Matrix4Model, point: Vector3): Vector3;
    /**
     * Project a 3D point through a 4x4 matrix.
     *
     * Synchronous variant of `transformPoint`.
     *
     * @param options Project a 3D point through a 4x4 matrix.
     *
     * @returns Project a 3D point through a 4x4 matrix.
     */
    static transformPointSync(options: Matrix4TransformPointOptions): Vector3;
    /**
     * Project a 3D point through a 4x4 matrix.
     *
     * Synchronous variant of `transformPoint`.
     *
     * @param options Project a 3D point through a 4x4 matrix.
     *
     * @returns Project a 3D point through a 4x4 matrix.
     */
    static transformPointSync(...args: unknown[]): Vector3 {
        const options: Matrix4TransformPointOptions =
            args.length === 1 && isMatrix4TransformPointOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ matrix: args[0], point: args[1] } as Matrix4TransformPointOptions)
            : (() => {
                  throw new TypeError(`transformPoint: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Matrix4.transformPoint', Matrix4TransformPointRequestToJSON(options), Vector3ResultFromJSON)).value;
    }

    /**
     * Transform a 4D vector by a 4x4 matrix.
     *
     * @param matrix The transform matrix.
     * @param vector The vector to transform.
     *
     * @returns Transform a 4D vector by a 4x4 matrix.
     */
    static async transformVector(matrix: Matrix4Model, vector: Vector4): Promise<Vector4>;
    /**
     * Transform a 4D vector by a 4x4 matrix.
     *
     * @param options Transform a 4D vector by a 4x4 matrix.
     *
     * @returns Transform a 4D vector by a 4x4 matrix.
     */
    static async transformVector(options: Matrix4TransformVectorOptions): Promise<Vector4>;
    /**
     * Transform a 4D vector by a 4x4 matrix.
     *
     * @param options Transform a 4D vector by a 4x4 matrix.
     *
     * @returns Transform a 4D vector by a 4x4 matrix.
     */
    static async transformVector(...args: unknown[]): Promise<Vector4> {
        const options: Matrix4TransformVectorOptions =
            args.length === 1 && isMatrix4TransformVectorOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ matrix: args[0], vector: args[1] } as Matrix4TransformVectorOptions)
            : (() => {
                  throw new TypeError(`transformVector: unsupported arguments`);
              })();
        return (await new Matrix4API(this.configuration).transformVector(options)).value;
    }

    /**
     * Transform a 4D vector by a 4x4 matrix.
     *
     * Synchronous variant of `transformVector`.
     *
     * @param matrix The transform matrix.
     * @param vector The vector to transform.
     *
     * @returns Transform a 4D vector by a 4x4 matrix.
     */
    static transformVectorSync(matrix: Matrix4Model, vector: Vector4): Vector4;
    /**
     * Transform a 4D vector by a 4x4 matrix.
     *
     * Synchronous variant of `transformVector`.
     *
     * @param options Transform a 4D vector by a 4x4 matrix.
     *
     * @returns Transform a 4D vector by a 4x4 matrix.
     */
    static transformVectorSync(options: Matrix4TransformVectorOptions): Vector4;
    /**
     * Transform a 4D vector by a 4x4 matrix.
     *
     * Synchronous variant of `transformVector`.
     *
     * @param options Transform a 4D vector by a 4x4 matrix.
     *
     * @returns Transform a 4D vector by a 4x4 matrix.
     */
    static transformVectorSync(...args: unknown[]): Vector4 {
        const options: Matrix4TransformVectorOptions =
            args.length === 1 && isMatrix4TransformVectorOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ matrix: args[0], vector: args[1] } as Matrix4TransformVectorOptions)
            : (() => {
                  throw new TypeError(`transformVector: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Matrix4.transformVector', Matrix4TransformVectorRequestToJSON(options), Vector4ResultFromJSON)).value;
    }

    /**
     * Build a translation matrix.
     *
     * @param translation The translation vector.
     *
     * @returns Build a translation matrix.
     */
    static async translation(translation: Vector3): Promise<Matrix4Model>;
    /**
     * Build a translation matrix.
     *
     * @param options Build a translation matrix.
     *
     * @returns Build a translation matrix.
     */
    static async translation(options: Matrix4TranslationOptions): Promise<Matrix4Model>;
    /**
     * Build a translation matrix.
     *
     * @param options Build a translation matrix.
     *
     * @returns Build a translation matrix.
     */
    static async translation(...args: unknown[]): Promise<Matrix4Model> {
        const options: Matrix4TranslationOptions =
            args.length === 1 && isMatrix4TranslationOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ translation: args[0] } as Matrix4TranslationOptions)
            : (() => {
                  throw new TypeError(`translation: unsupported arguments`);
              })();
        return (await new Matrix4API(this.configuration).translation(options)).value;
    }

    /**
     * Build a translation matrix.
     *
     * Synchronous variant of `translation`.
     *
     * @param translation The translation vector.
     *
     * @returns Build a translation matrix.
     */
    static translationSync(translation: Vector3): Matrix4Model;
    /**
     * Build a translation matrix.
     *
     * Synchronous variant of `translation`.
     *
     * @param options Build a translation matrix.
     *
     * @returns Build a translation matrix.
     */
    static translationSync(options: Matrix4TranslationOptions): Matrix4Model;
    /**
     * Build a translation matrix.
     *
     * Synchronous variant of `translation`.
     *
     * @param options Build a translation matrix.
     *
     * @returns Build a translation matrix.
     */
    static translationSync(...args: unknown[]): Matrix4Model {
        const options: Matrix4TranslationOptions =
            args.length === 1 && isMatrix4TranslationOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ translation: args[0] } as Matrix4TranslationOptions)
            : (() => {
                  throw new TypeError(`translation: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Matrix4.translation', Matrix4TranslationRequestToJSON(options), Matrix4ResultFromJSON)).value;
    }

    /**
     * Transpose a 4x4 matrix.
     *
     * @param value The matrix to transpose.
     *
     * @returns Transpose a 4x4 matrix.
     */
    static async transpose(value: Matrix4Model): Promise<Matrix4Model>;
    /**
     * Transpose a 4x4 matrix.
     *
     * @param options Transpose a 4x4 matrix.
     *
     * @returns Transpose a 4x4 matrix.
     */
    static async transpose(options: Matrix4TransposeOptions): Promise<Matrix4Model>;
    /**
     * Transpose a 4x4 matrix.
     *
     * @param options Transpose a 4x4 matrix.
     *
     * @returns Transpose a 4x4 matrix.
     */
    static async transpose(...args: unknown[]): Promise<Matrix4Model> {
        const options: Matrix4TransposeOptions =
            args.length === 1 && isMatrix4TransposeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Matrix4TransposeOptions)
            : (() => {
                  throw new TypeError(`transpose: unsupported arguments`);
              })();
        return (await new Matrix4API(this.configuration).transpose(options)).value;
    }

    /**
     * Transpose a 4x4 matrix.
     *
     * Synchronous variant of `transpose`.
     *
     * @param value The matrix to transpose.
     *
     * @returns Transpose a 4x4 matrix.
     */
    static transposeSync(value: Matrix4Model): Matrix4Model;
    /**
     * Transpose a 4x4 matrix.
     *
     * Synchronous variant of `transpose`.
     *
     * @param options Transpose a 4x4 matrix.
     *
     * @returns Transpose a 4x4 matrix.
     */
    static transposeSync(options: Matrix4TransposeOptions): Matrix4Model;
    /**
     * Transpose a 4x4 matrix.
     *
     * Synchronous variant of `transpose`.
     *
     * @param options Transpose a 4x4 matrix.
     *
     * @returns Transpose a 4x4 matrix.
     */
    static transposeSync(...args: unknown[]): Matrix4Model {
        const options: Matrix4TransposeOptions =
            args.length === 1 && isMatrix4TransposeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Matrix4TransposeOptions)
            : (() => {
                  throw new TypeError(`transpose: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Matrix4.transpose', Matrix4TransposeRequestToJSON(options), Matrix4ResultFromJSON)).value;
    }
}
