package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.QuaternionAPI;
import moe.tochi.osbtk.model.Matrix4;
import moe.tochi.osbtk.model.QuaternionConjugateRequest;
import moe.tochi.osbtk.model.QuaternionDotRequest;
import moe.tochi.osbtk.model.QuaternionFromAxisAngleRequest;
import moe.tochi.osbtk.model.QuaternionFromEulerRequest;
import moe.tochi.osbtk.model.QuaternionLengthRequest;
import moe.tochi.osbtk.model.QuaternionMultiplyRequest;
import moe.tochi.osbtk.model.QuaternionNormalizeRequest;
import moe.tochi.osbtk.model.QuaternionRotateVectorRequest;
import moe.tochi.osbtk.model.QuaternionSlerpRequest;
import moe.tochi.osbtk.model.QuaternionToMatrixRequest;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.client.QuaternionConjugateOptions;
import moe.tochi.osbtk.client.QuaternionDotOptions;
import moe.tochi.osbtk.client.QuaternionFromAxisAngleOptions;
import moe.tochi.osbtk.client.QuaternionFromEulerOptions;
import moe.tochi.osbtk.client.QuaternionLengthOptions;
import moe.tochi.osbtk.client.QuaternionMultiplyOptions;
import moe.tochi.osbtk.client.QuaternionNormalizeOptions;
import moe.tochi.osbtk.client.QuaternionRotateVectorOptions;
import moe.tochi.osbtk.client.QuaternionSlerpOptions;
import moe.tochi.osbtk.client.QuaternionToMatrixOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Quaternion` base client.
 */
public abstract class Quaternion {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Return the conjugate of a quaternion.
     *
     * @param quaternion The input quaternion.
     *
     * @return Return the conjugate of a quaternion.
     */
    public static moe.tochi.osbtk.model.Quaternion conjugate(moe.tochi.osbtk.model.Quaternion quaternion) throws ApiException {
        return conjugate(QuaternionConjugateOptions.builder().quaternion(quaternion).build());
    }

    /**
     * Return the conjugate of a quaternion.
     *
     * @param options Return the conjugate of a quaternion.
     *
     * @return Return the conjugate of a quaternion.
     */
    public static moe.tochi.osbtk.model.Quaternion conjugate(QuaternionConjugateOptions options) throws ApiException {
        return new QuaternionAPI(configuration()).conjugate(new QuaternionConjugateRequest()
            .quaternion(options.quaternion)).getValue();
    }

    /**
     * Compute the dot product of two quaternions.
     *
     * @param a The first quaternion.
     * @param b The second quaternion.
     *
     * @return Compute the dot product of two quaternions.
     */
    public static double dot(moe.tochi.osbtk.model.Quaternion a, moe.tochi.osbtk.model.Quaternion b) throws ApiException {
        return dot(QuaternionDotOptions.builder().a(a).b(b).build());
    }

    /**
     * Compute the dot product of two quaternions.
     *
     * @param options Compute the dot product of two quaternions.
     *
     * @return Compute the dot product of two quaternions.
     */
    public static double dot(QuaternionDotOptions options) throws ApiException {
        return new QuaternionAPI(configuration()).dot(new QuaternionDotRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Build a quaternion from an axis and an angle (radians).
     *
     * @param axis The rotation axis.
     * @param angle The rotation angle in radians.
     *
     * @return Build a quaternion from an axis and an angle (radians).
     */
    public static moe.tochi.osbtk.model.Quaternion fromAxisAngle(Vector3 axis, Double angle) throws ApiException {
        return fromAxisAngle(QuaternionFromAxisAngleOptions.builder().axis(axis).angle(angle).build());
    }

    /**
     * Build a quaternion from an axis and an angle (radians).
     *
     * @param options Build a quaternion from an axis and an angle (radians).
     *
     * @return Build a quaternion from an axis and an angle (radians).
     */
    public static moe.tochi.osbtk.model.Quaternion fromAxisAngle(QuaternionFromAxisAngleOptions options) throws ApiException {
        return new QuaternionAPI(configuration()).fromAxisAngle(new QuaternionFromAxisAngleRequest()
            .angle(options.angle)
            .axis(options.axis)).getValue();
    }

    /**
     * Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @param x The X rotation in radians.
     * @param y The Y rotation in radians.
     * @param z The Z rotation in radians.
     *
     * @return Build a quaternion from intrinsic XYZ Euler angles (radians).
     */
    public static moe.tochi.osbtk.model.Quaternion fromEuler(Double x, Double y, Double z) throws ApiException {
        return fromEuler(QuaternionFromEulerOptions.builder().x(x).y(y).z(z).build());
    }

    /**
     * Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @param options Build a quaternion from intrinsic XYZ Euler angles (radians).
     *
     * @return Build a quaternion from intrinsic XYZ Euler angles (radians).
     */
    public static moe.tochi.osbtk.model.Quaternion fromEuler(QuaternionFromEulerOptions options) throws ApiException {
        return new QuaternionAPI(configuration()).fromEuler(new QuaternionFromEulerRequest()
            .x(options.x)
            .y(options.y)
            .z(options.z)).getValue();
    }

    /**
     * Return the identity quaternion.
     *
     * @return Return the identity quaternion.
     */
    public static moe.tochi.osbtk.model.Quaternion identity() throws ApiException {
        return new QuaternionAPI(configuration()).identity(new java.util.HashMap<String, Object>()).getValue();
    }

    /**
     * Return the length of a quaternion.
     *
     * @param quaternion The input quaternion.
     *
     * @return Return the length of a quaternion.
     */
    public static double length(moe.tochi.osbtk.model.Quaternion quaternion) throws ApiException {
        return length(QuaternionLengthOptions.builder().quaternion(quaternion).build());
    }

    /**
     * Return the length of a quaternion.
     *
     * @param options Return the length of a quaternion.
     *
     * @return Return the length of a quaternion.
     */
    public static double length(QuaternionLengthOptions options) throws ApiException {
        return new QuaternionAPI(configuration()).length(new QuaternionLengthRequest()
            .quaternion(options.quaternion)).getValue();
    }

    /**
     * Multiply two quaternions.
     *
     * @param a The left quaternion.
     * @param b The right quaternion.
     *
     * @return Multiply two quaternions.
     */
    public static moe.tochi.osbtk.model.Quaternion multiply(moe.tochi.osbtk.model.Quaternion a, moe.tochi.osbtk.model.Quaternion b) throws ApiException {
        return multiply(QuaternionMultiplyOptions.builder().a(a).b(b).build());
    }

    /**
     * Multiply two quaternions.
     *
     * @param options Multiply two quaternions.
     *
     * @return Multiply two quaternions.
     */
    public static moe.tochi.osbtk.model.Quaternion multiply(QuaternionMultiplyOptions options) throws ApiException {
        return new QuaternionAPI(configuration()).multiply(new QuaternionMultiplyRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Normalize a quaternion to unit length.
     *
     * @param quaternion The quaternion to normalize.
     *
     * @return Normalize a quaternion to unit length.
     */
    public static moe.tochi.osbtk.model.Quaternion normalize(moe.tochi.osbtk.model.Quaternion quaternion) throws ApiException {
        return normalize(QuaternionNormalizeOptions.builder().quaternion(quaternion).build());
    }

    /**
     * Normalize a quaternion to unit length.
     *
     * @param options Normalize a quaternion to unit length.
     *
     * @return Normalize a quaternion to unit length.
     */
    public static moe.tochi.osbtk.model.Quaternion normalize(QuaternionNormalizeOptions options) throws ApiException {
        return new QuaternionAPI(configuration()).normalize(new QuaternionNormalizeRequest()
            .quaternion(options.quaternion)).getValue();
    }

    /**
     * Rotate a 3D vector by a quaternion.
     *
     * @param quaternion The rotation quaternion.
     * @param vector The vector to rotate.
     *
     * @return Rotate a 3D vector by a quaternion.
     */
    public static moe.tochi.osbtk.model.Vector3 rotateVector(moe.tochi.osbtk.model.Quaternion quaternion, Vector3 vector) throws ApiException {
        return rotateVector(QuaternionRotateVectorOptions.builder().quaternion(quaternion).vector(vector).build());
    }

    /**
     * Rotate a 3D vector by a quaternion.
     *
     * @param options Rotate a 3D vector by a quaternion.
     *
     * @return Rotate a 3D vector by a quaternion.
     */
    public static moe.tochi.osbtk.model.Vector3 rotateVector(QuaternionRotateVectorOptions options) throws ApiException {
        return new QuaternionAPI(configuration()).rotateVector(new QuaternionRotateVectorRequest()
            .quaternion(options.quaternion)
            .vector(options.vector)).getValue();
    }

    /**
     * Spherically interpolate between two quaternions.
     *
     * @param a The quaternion at `t = 0`.
     * @param b The quaternion at `t = 1`.
     * @param t The interpolation factor.
     *
     * @return Spherically interpolate between two quaternions.
     */
    public static moe.tochi.osbtk.model.Quaternion slerp(moe.tochi.osbtk.model.Quaternion a, moe.tochi.osbtk.model.Quaternion b, Double t) throws ApiException {
        return slerp(QuaternionSlerpOptions.builder().a(a).b(b).t(t).build());
    }

    /**
     * Spherically interpolate between two quaternions.
     *
     * @param options Spherically interpolate between two quaternions.
     *
     * @return Spherically interpolate between two quaternions.
     */
    public static moe.tochi.osbtk.model.Quaternion slerp(QuaternionSlerpOptions options) throws ApiException {
        return new QuaternionAPI(configuration()).slerp(new QuaternionSlerpRequest()
            .a(options.a)
            .b(options.b)
            .t(options.t)).getValue();
    }

    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param quaternion The quaternion to convert.
     *
     * @return Convert a quaternion to a rotation matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 toMatrix(moe.tochi.osbtk.model.Quaternion quaternion) throws ApiException {
        return toMatrix(QuaternionToMatrixOptions.builder().quaternion(quaternion).build());
    }

    /**
     * Convert a quaternion to a rotation matrix.
     *
     * @param options Convert a quaternion to a rotation matrix.
     *
     * @return Convert a quaternion to a rotation matrix.
     */
    public static moe.tochi.osbtk.model.Matrix4 toMatrix(QuaternionToMatrixOptions options) throws ApiException {
        return new QuaternionAPI(configuration()).toMatrix(new QuaternionToMatrixRequest()
            .quaternion(options.quaternion)).getValue();
    }
}
