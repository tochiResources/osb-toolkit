package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Matrix4API;
import moe.tochi.osbtk.model.Matrix4DeterminantRequest;
import moe.tochi.osbtk.model.Matrix4FromEulerRequest;
import moe.tochi.osbtk.model.Matrix4FromQuaternionRequest;
import moe.tochi.osbtk.model.Matrix4LookAtRequest;
import moe.tochi.osbtk.model.Matrix4MultiplyRequest;
import moe.tochi.osbtk.model.Matrix4OrthographicRequest;
import moe.tochi.osbtk.model.Matrix4PerspectiveRequest;
import moe.tochi.osbtk.model.Matrix4RotationXRequest;
import moe.tochi.osbtk.model.Matrix4RotationYRequest;
import moe.tochi.osbtk.model.Matrix4RotationZRequest;
import moe.tochi.osbtk.model.Matrix4ScaleRequest;
import moe.tochi.osbtk.model.Matrix4TransformPointRequest;
import moe.tochi.osbtk.model.Matrix4TransformVectorRequest;
import moe.tochi.osbtk.model.Matrix4TranslationRequest;
import moe.tochi.osbtk.model.Matrix4TransposeRequest;
import moe.tochi.osbtk.model.Quaternion;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.model.Vector4;
import moe.tochi.osbtk.client.Matrix4DeterminantOptions;
import moe.tochi.osbtk.client.Matrix4FromEulerOptions;
import moe.tochi.osbtk.client.Matrix4FromQuaternionOptions;
import moe.tochi.osbtk.client.Matrix4LookAtOptions;
import moe.tochi.osbtk.client.Matrix4MultiplyOptions;
import moe.tochi.osbtk.client.Matrix4OrthographicOptions;
import moe.tochi.osbtk.client.Matrix4PerspectiveOptions;
import moe.tochi.osbtk.client.Matrix4RotationXOptions;
import moe.tochi.osbtk.client.Matrix4RotationYOptions;
import moe.tochi.osbtk.client.Matrix4RotationZOptions;
import moe.tochi.osbtk.client.Matrix4ScaleOptions;
import moe.tochi.osbtk.client.Matrix4TransformPointOptions;
import moe.tochi.osbtk.client.Matrix4TransformVectorOptions;
import moe.tochi.osbtk.client.Matrix4TranslationOptions;
import moe.tochi.osbtk.client.Matrix4TransposeOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Matrix4` base client.
 */
public abstract class Matrix4 {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Compute the determinant of a 4x4 matrix.
     *
     * @param value The input matrix.
     *
     * @return Compute the determinant of a 4x4 matrix.
     */
    public static double determinant(moe.tochi.osbtk.model.Matrix4 value) throws ApiException {
        return determinant(Matrix4DeterminantOptions.builder().value(value).build());
    }

    /**
     * Compute the determinant of a 4x4 matrix.
     *
     * @param options Compute the determinant of a 4x4 matrix.
     *
     * @return Compute the determinant of a 4x4 matrix.
     */
    public static double determinant(Matrix4DeterminantOptions options) throws ApiException {
        return new Matrix4API(configuration()).determinant(new Matrix4DeterminantRequest()
            .value(options.value)).getValue();
    }

    /**
     * Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @param x The X rotation in radians.
     * @param y The Y rotation in radians.
     * @param z The Z rotation in radians.
     *
     * @return Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     */
    public static moe.tochi.osbtk.model.Matrix4 fromEuler(Double x, Double y, Double z) throws ApiException {
        return fromEuler(Matrix4FromEulerOptions.builder().x(x).y(y).z(z).build());
    }

    /**
     * Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @param options Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     *
     * @return Build a rotation matrix from intrinsic XYZ Euler angles (radians).
     */
    public static moe.tochi.osbtk.model.Matrix4 fromEuler(Matrix4FromEulerOptions options) throws ApiException {
        return new Matrix4API(configuration()).fromEuler(new Matrix4FromEulerRequest()
            .x(options.x)
            .y(options.y)
            .z(options.z)).getValue();
    }

    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param quaternion The quaternion to convert.
     *
     * @return Convert a quaternion to a rotation matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 fromQuaternion(Quaternion quaternion) throws ApiException {
        return fromQuaternion(Matrix4FromQuaternionOptions.builder().quaternion(quaternion).build());
    }

    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param options Convert a quaternion to a rotation matrix.
     *
     * @return Convert a quaternion to a rotation matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 fromQuaternion(Matrix4FromQuaternionOptions options) throws ApiException {
        return new Matrix4API(configuration()).fromQuaternion(new Matrix4FromQuaternionRequest()
            .quaternion(options.quaternion)).getValue();
    }

    /**
     * Return the 4x4 identity matrix.
     *
     * @return Return the 4x4 identity matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 identity() throws ApiException {
        return new Matrix4API(configuration()).identity(new java.util.HashMap<String, Object>()).getValue();
    }

    /**
     * Build a right-handed look-at view matrix.
     *
     * @param eye The eye position.
     * @param target The look-at target.
     * @param up The up vector.
     *
     * @return Build a right-handed look-at view matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 lookAt(Vector3 eye, Vector3 target, Vector3 up) throws ApiException {
        return lookAt(Matrix4LookAtOptions.builder().eye(eye).target(target).up(up).build());
    }

    /**
     * Build a right-handed look-at view matrix.
     *
     * @param options Build a right-handed look-at view matrix.
     *
     * @return Build a right-handed look-at view matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 lookAt(Matrix4LookAtOptions options) throws ApiException {
        return new Matrix4API(configuration()).lookAt(new Matrix4LookAtRequest()
            .eye(options.eye)
            .target(options.target)
            .up(options.up)).getValue();
    }

    /**
     * Multiply two 4x4 matrices.
     *
     * @param a The left matrix.
     * @param b The right matrix.
     *
     * @return Multiply two 4x4 matrices.
     */
    public static moe.tochi.osbtk.model.Matrix4 multiply(moe.tochi.osbtk.model.Matrix4 a, moe.tochi.osbtk.model.Matrix4 b) throws ApiException {
        return multiply(Matrix4MultiplyOptions.builder().a(a).b(b).build());
    }

    /**
     * Multiply two 4x4 matrices.
     *
     * @param options Multiply two 4x4 matrices.
     *
     * @return Multiply two 4x4 matrices.
     */
    public static moe.tochi.osbtk.model.Matrix4 multiply(Matrix4MultiplyOptions options) throws ApiException {
        return new Matrix4API(configuration()).multiply(new Matrix4MultiplyRequest()
            .a(options.a)
            .b(options.b)).getValue();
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
     * @return Build a right-handed orthographic projection matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 orthographic(Double left, Double right, Double bottom, Double top, Double near, Double far) throws ApiException {
        return orthographic(Matrix4OrthographicOptions.builder().left(left).right(right).bottom(bottom).top(top).near(near).far(far).build());
    }

    /**
     * Build a right-handed orthographic projection matrix.
     *
     * @param options Build a right-handed orthographic projection matrix.
     *
     * @return Build a right-handed orthographic projection matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 orthographic(Matrix4OrthographicOptions options) throws ApiException {
        return new Matrix4API(configuration()).orthographic(new Matrix4OrthographicRequest()
            .bottom(options.bottom)
            .far(options.far)
            .left(options.left)
            .near(options.near)
            .right(options.right)
            .top(options.top)).getValue();
    }

    /**
     * Build a right-handed perspective projection matrix.
     *
     * @param fovY The vertical field of view in radians.
     * @param aspect The aspect ratio (width / height).
     * @param near The near clip distance.
     * @param far The far clip distance.
     *
     * @return Build a right-handed perspective projection matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 perspective(Double fovY, Double aspect, Double near, Double far) throws ApiException {
        return perspective(Matrix4PerspectiveOptions.builder().fovY(fovY).aspect(aspect).near(near).far(far).build());
    }

    /**
     * Build a right-handed perspective projection matrix.
     *
     * @param options Build a right-handed perspective projection matrix.
     *
     * @return Build a right-handed perspective projection matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 perspective(Matrix4PerspectiveOptions options) throws ApiException {
        return new Matrix4API(configuration()).perspective(new Matrix4PerspectiveRequest()
            .aspect(options.aspect)
            .far(options.far)
            .fovY(options.fovY)
            .near(options.near)).getValue();
    }

    /**
     * Build a rotation matrix around the X axis (radians).
     *
     * @param angle The rotation angle in radians.
     *
     * @return Build a rotation matrix around the X axis (radians).
     */
    public static moe.tochi.osbtk.model.Matrix4 rotationX(Double angle) throws ApiException {
        return rotationX(Matrix4RotationXOptions.builder().angle(angle).build());
    }

    /**
     * Build a rotation matrix around the X axis (radians).
     *
     * @param options Build a rotation matrix around the X axis (radians).
     *
     * @return Build a rotation matrix around the X axis (radians).
     */
    public static moe.tochi.osbtk.model.Matrix4 rotationX(Matrix4RotationXOptions options) throws ApiException {
        return new Matrix4API(configuration()).rotationX(new Matrix4RotationXRequest()
            .angle(options.angle)).getValue();
    }

    /**
     * Build a rotation matrix around the Y axis (radians).
     *
     * @param angle The rotation angle in radians.
     *
     * @return Build a rotation matrix around the Y axis (radians).
     */
    public static moe.tochi.osbtk.model.Matrix4 rotationY(Double angle) throws ApiException {
        return rotationY(Matrix4RotationYOptions.builder().angle(angle).build());
    }

    /**
     * Build a rotation matrix around the Y axis (radians).
     *
     * @param options Build a rotation matrix around the Y axis (radians).
     *
     * @return Build a rotation matrix around the Y axis (radians).
     */
    public static moe.tochi.osbtk.model.Matrix4 rotationY(Matrix4RotationYOptions options) throws ApiException {
        return new Matrix4API(configuration()).rotationY(new Matrix4RotationYRequest()
            .angle(options.angle)).getValue();
    }

    /**
     * Build a rotation matrix around the Z axis (radians).
     *
     * @param angle The rotation angle in radians.
     *
     * @return Build a rotation matrix around the Z axis (radians).
     */
    public static moe.tochi.osbtk.model.Matrix4 rotationZ(Double angle) throws ApiException {
        return rotationZ(Matrix4RotationZOptions.builder().angle(angle).build());
    }

    /**
     * Build a rotation matrix around the Z axis (radians).
     *
     * @param options Build a rotation matrix around the Z axis (radians).
     *
     * @return Build a rotation matrix around the Z axis (radians).
     */
    public static moe.tochi.osbtk.model.Matrix4 rotationZ(Matrix4RotationZOptions options) throws ApiException {
        return new Matrix4API(configuration()).rotationZ(new Matrix4RotationZRequest()
            .angle(options.angle)).getValue();
    }

    /**
     * Build a scale matrix.
     *
     * @param scale The per-axis scale.
     *
     * @return Build a scale matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 scale(Vector3 scale) throws ApiException {
        return scale(Matrix4ScaleOptions.builder().scale(scale).build());
    }

    /**
     * Build a scale matrix.
     *
     * @param options Build a scale matrix.
     *
     * @return Build a scale matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 scale(Matrix4ScaleOptions options) throws ApiException {
        return new Matrix4API(configuration()).scale(new Matrix4ScaleRequest()
            .scale(options.scale)).getValue();
    }

    /**
     * Project a 3D point through a 4x4 matrix.
     *
     * @param matrix The transform matrix.
     * @param point The point to transform.
     *
     * @return Project a 3D point through a 4x4 matrix.
     */
    public static moe.tochi.osbtk.model.Vector3 transformPoint(moe.tochi.osbtk.model.Matrix4 matrix, Vector3 point) throws ApiException {
        return transformPoint(Matrix4TransformPointOptions.builder().matrix(matrix).point(point).build());
    }

    /**
     * Project a 3D point through a 4x4 matrix.
     *
     * @param options Project a 3D point through a 4x4 matrix.
     *
     * @return Project a 3D point through a 4x4 matrix.
     */
    public static moe.tochi.osbtk.model.Vector3 transformPoint(Matrix4TransformPointOptions options) throws ApiException {
        return new Matrix4API(configuration()).transformPoint(new Matrix4TransformPointRequest()
            .matrix(options.matrix)
            .point(options.point)).getValue();
    }

    /**
     * Transform a 4D vector by a 4x4 matrix.
     *
     * @param matrix The transform matrix.
     * @param vector The vector to transform.
     *
     * @return Transform a 4D vector by a 4x4 matrix.
     */
    public static moe.tochi.osbtk.model.Vector4 transformVector(moe.tochi.osbtk.model.Matrix4 matrix, Vector4 vector) throws ApiException {
        return transformVector(Matrix4TransformVectorOptions.builder().matrix(matrix).vector(vector).build());
    }

    /**
     * Transform a 4D vector by a 4x4 matrix.
     *
     * @param options Transform a 4D vector by a 4x4 matrix.
     *
     * @return Transform a 4D vector by a 4x4 matrix.
     */
    public static moe.tochi.osbtk.model.Vector4 transformVector(Matrix4TransformVectorOptions options) throws ApiException {
        return new Matrix4API(configuration()).transformVector(new Matrix4TransformVectorRequest()
            .matrix(options.matrix)
            .vector(options.vector)).getValue();
    }

    /**
     * Build a translation matrix.
     *
     * @param translation The translation vector.
     *
     * @return Build a translation matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 translation(Vector3 translation) throws ApiException {
        return translation(Matrix4TranslationOptions.builder().translation(translation).build());
    }

    /**
     * Build a translation matrix.
     *
     * @param options Build a translation matrix.
     *
     * @return Build a translation matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 translation(Matrix4TranslationOptions options) throws ApiException {
        return new Matrix4API(configuration()).translation(new Matrix4TranslationRequest()
            .translation(options.translation)).getValue();
    }

    /**
     * Transpose a 4x4 matrix.
     *
     * @param value The matrix to transpose.
     *
     * @return Transpose a 4x4 matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 transpose(moe.tochi.osbtk.model.Matrix4 value) throws ApiException {
        return transpose(Matrix4TransposeOptions.builder().value(value).build());
    }

    /**
     * Transpose a 4x4 matrix.
     *
     * @param options Transpose a 4x4 matrix.
     *
     * @return Transpose a 4x4 matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 transpose(Matrix4TransposeOptions options) throws ApiException {
        return new Matrix4API(configuration()).transpose(new Matrix4TransposeRequest()
            .value(options.value)).getValue();
    }
}
