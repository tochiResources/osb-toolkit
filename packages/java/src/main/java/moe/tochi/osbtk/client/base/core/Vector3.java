package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Vector3API;
import moe.tochi.osbtk.model.Vector3AddRequest;
import moe.tochi.osbtk.model.Vector3CrossRequest;
import moe.tochi.osbtk.model.Vector3DotRequest;
import moe.tochi.osbtk.model.Vector3LengthRequest;
import moe.tochi.osbtk.model.Vector3LerpRequest;
import moe.tochi.osbtk.model.Vector3MultiplyRequest;
import moe.tochi.osbtk.model.Vector3NegateRequest;
import moe.tochi.osbtk.model.Vector3NormalizeRequest;
import moe.tochi.osbtk.model.Vector3ScaleRequest;
import moe.tochi.osbtk.model.Vector3SubtractRequest;
import moe.tochi.osbtk.model.Vector3XyRequest;
import moe.tochi.osbtk.client.Vector3AddOptions;
import moe.tochi.osbtk.client.Vector3CrossOptions;
import moe.tochi.osbtk.client.Vector3DotOptions;
import moe.tochi.osbtk.client.Vector3LengthOptions;
import moe.tochi.osbtk.client.Vector3LerpOptions;
import moe.tochi.osbtk.client.Vector3MultiplyOptions;
import moe.tochi.osbtk.client.Vector3NegateOptions;
import moe.tochi.osbtk.client.Vector3NormalizeOptions;
import moe.tochi.osbtk.client.Vector3ScaleOptions;
import moe.tochi.osbtk.client.Vector3SubtractOptions;
import moe.tochi.osbtk.client.Vector3XyOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Vector3` base client.
 */
public abstract class Vector3 {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Add two 3D vectors.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @return Add two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 add(moe.tochi.osbtk.model.Vector3 a, moe.tochi.osbtk.model.Vector3 b) throws ApiException {
        return add(Vector3AddOptions.builder().a(a).b(b).build());
    }

    /**
     * Add two 3D vectors.
     *
     * @param options Add two 3D vectors.
     *
     * @return Add two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 add(Vector3AddOptions options) throws ApiException {
        return new Vector3API(configuration()).add(new Vector3AddRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Compute the cross product of two 3D vectors.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @return Compute the cross product of two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 cross(moe.tochi.osbtk.model.Vector3 a, moe.tochi.osbtk.model.Vector3 b) throws ApiException {
        return cross(Vector3CrossOptions.builder().a(a).b(b).build());
    }

    /**
     * Compute the cross product of two 3D vectors.
     *
     * @param options Compute the cross product of two 3D vectors.
     *
     * @return Compute the cross product of two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 cross(Vector3CrossOptions options) throws ApiException {
        return new Vector3API(configuration()).cross(new Vector3CrossRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Compute the dot product of two 3D vectors.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @return Compute the dot product of two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 dot(moe.tochi.osbtk.model.Vector3 a, moe.tochi.osbtk.model.Vector3 b) throws ApiException {
        return dot(Vector3DotOptions.builder().a(a).b(b).build());
    }

    /**
     * Compute the dot product of two 3D vectors.
     *
     * @param options Compute the dot product of two 3D vectors.
     *
     * @return Compute the dot product of two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 dot(Vector3DotOptions options) throws ApiException {
        return new Vector3API(configuration()).dot(new Vector3DotRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Return the length of a 3D vector.
     *
     * @param value The input vector.
     *
     * @return Return the length of a 3D vector.
     */
    public static moe.tochi.osbtk.model.Vector3 length(moe.tochi.osbtk.model.Vector3 value) throws ApiException {
        return length(Vector3LengthOptions.builder().value(value).build());
    }

    /**
     * Return the length of a 3D vector.
     *
     * @param options Return the length of a 3D vector.
     *
     * @return Return the length of a 3D vector.
     */
    public static moe.tochi.osbtk.model.Vector3 length(Vector3LengthOptions options) throws ApiException {
        return new Vector3API(configuration()).length(new Vector3LengthRequest()
            .value(options.value)).getValue();
    }

    /**
     * Linearly interpolate between two 3D vectors.
     *
     * @param a The vector at `t = 0`.
     * @param b The vector at `t = 1`.
     * @param t The interpolation factor.
     *
     * @return Linearly interpolate between two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 lerp(moe.tochi.osbtk.model.Vector3 a, moe.tochi.osbtk.model.Vector3 b, Double t) throws ApiException {
        return lerp(Vector3LerpOptions.builder().a(a).b(b).t(t).build());
    }

    /**
     * Linearly interpolate between two 3D vectors.
     *
     * @param options Linearly interpolate between two 3D vectors.
     *
     * @return Linearly interpolate between two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 lerp(Vector3LerpOptions options) throws ApiException {
        return new Vector3API(configuration()).lerp(new Vector3LerpRequest()
            .a(options.a)
            .b(options.b)
            .t(options.t)).getValue();
    }

    /**
     * Multiply two 3D vectors component-wise.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @return Multiply two 3D vectors component-wise.
     */
    public static moe.tochi.osbtk.model.Vector3 multiply(moe.tochi.osbtk.model.Vector3 a, moe.tochi.osbtk.model.Vector3 b) throws ApiException {
        return multiply(Vector3MultiplyOptions.builder().a(a).b(b).build());
    }

    /**
     * Multiply two 3D vectors component-wise.
     *
     * @param options Multiply two 3D vectors component-wise.
     *
     * @return Multiply two 3D vectors component-wise.
     */
    public static moe.tochi.osbtk.model.Vector3 multiply(Vector3MultiplyOptions options) throws ApiException {
        return new Vector3API(configuration()).multiply(new Vector3MultiplyRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Negate a 3D vector.
     *
     * @param value The vector to negate.
     *
     * @return Negate a 3D vector.
     */
    public static moe.tochi.osbtk.model.Vector3 negate(moe.tochi.osbtk.model.Vector3 value) throws ApiException {
        return negate(Vector3NegateOptions.builder().value(value).build());
    }

    /**
     * Negate a 3D vector.
     *
     * @param options Negate a 3D vector.
     *
     * @return Negate a 3D vector.
     */
    public static moe.tochi.osbtk.model.Vector3 negate(Vector3NegateOptions options) throws ApiException {
        return new Vector3API(configuration()).negate(new Vector3NegateRequest()
            .value(options.value)).getValue();
    }

    /**
     * Normalize a 3D vector to unit length.
     *
     * @param value The vector to normalize.
     *
     * @return Normalize a 3D vector to unit length.
     */
    public static moe.tochi.osbtk.model.Vector3 normalize(moe.tochi.osbtk.model.Vector3 value) throws ApiException {
        return normalize(Vector3NormalizeOptions.builder().value(value).build());
    }

    /**
     * Normalize a 3D vector to unit length.
     *
     * @param options Normalize a 3D vector to unit length.
     *
     * @return Normalize a 3D vector to unit length.
     */
    public static moe.tochi.osbtk.model.Vector3 normalize(Vector3NormalizeOptions options) throws ApiException {
        return new Vector3API(configuration()).normalize(new Vector3NormalizeRequest()
            .value(options.value)).getValue();
    }

    /**
     * Scale a 3D vector by a scalar.
     *
     * @param value The vector to scale.
     * @param factor The scale factor.
     *
     * @return Scale a 3D vector by a scalar.
     */
    public static moe.tochi.osbtk.model.Vector3 scale(moe.tochi.osbtk.model.Vector3 value, Double factor) throws ApiException {
        return scale(Vector3ScaleOptions.builder().value(value).factor(factor).build());
    }

    /**
     * Scale a 3D vector by a scalar.
     *
     * @param options Scale a 3D vector by a scalar.
     *
     * @return Scale a 3D vector by a scalar.
     */
    public static moe.tochi.osbtk.model.Vector3 scale(Vector3ScaleOptions options) throws ApiException {
        return new Vector3API(configuration()).scale(new Vector3ScaleRequest()
            .factor(options.factor)
            .value(options.value)).getValue();
    }

    /**
     * Subtract two 3D vectors.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @return Subtract two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 subtract(moe.tochi.osbtk.model.Vector3 a, moe.tochi.osbtk.model.Vector3 b) throws ApiException {
        return subtract(Vector3SubtractOptions.builder().a(a).b(b).build());
    }

    /**
     * Subtract two 3D vectors.
     *
     * @param options Subtract two 3D vectors.
     *
     * @return Subtract two 3D vectors.
     */
    public static moe.tochi.osbtk.model.Vector3 subtract(Vector3SubtractOptions options) throws ApiException {
        return new Vector3API(configuration()).subtract(new Vector3SubtractRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Return the XY components of a 3D vector.
     *
     * @param value The input vector.
     *
     * @return Return the XY components of a 3D vector.
     */
    public static moe.tochi.osbtk.model.Vector3 xy(moe.tochi.osbtk.model.Vector3 value) throws ApiException {
        return xy(Vector3XyOptions.builder().value(value).build());
    }

    /**
     * Return the XY components of a 3D vector.
     *
     * @param options Return the XY components of a 3D vector.
     *
     * @return Return the XY components of a 3D vector.
     */
    public static moe.tochi.osbtk.model.Vector3 xy(Vector3XyOptions options) throws ApiException {
        return new Vector3API(configuration()).xy(new Vector3XyRequest()
            .value(options.value)).getValue();
    }
}
