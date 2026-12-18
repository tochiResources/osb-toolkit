package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Vector2API;
import moe.tochi.osbtk.model.Vector2AddRequest;
import moe.tochi.osbtk.model.Vector2DistanceRequest;
import moe.tochi.osbtk.model.Vector2DotRequest;
import moe.tochi.osbtk.model.Vector2LengthRequest;
import moe.tochi.osbtk.model.Vector2LengthSquaredRequest;
import moe.tochi.osbtk.model.Vector2LerpRequest;
import moe.tochi.osbtk.model.Vector2MaxRequest;
import moe.tochi.osbtk.model.Vector2MinRequest;
import moe.tochi.osbtk.model.Vector2MultiplyRequest;
import moe.tochi.osbtk.model.Vector2NegateRequest;
import moe.tochi.osbtk.model.Vector2NormalizeRequest;
import moe.tochi.osbtk.model.Vector2PerpendicularRequest;
import moe.tochi.osbtk.model.Vector2ReflectRequest;
import moe.tochi.osbtk.model.Vector2ScaleRequest;
import moe.tochi.osbtk.model.Vector2SubtractRequest;
import moe.tochi.osbtk.client.Vector2AddOptions;
import moe.tochi.osbtk.client.Vector2DistanceOptions;
import moe.tochi.osbtk.client.Vector2DotOptions;
import moe.tochi.osbtk.client.Vector2LengthOptions;
import moe.tochi.osbtk.client.Vector2LengthSquaredOptions;
import moe.tochi.osbtk.client.Vector2LerpOptions;
import moe.tochi.osbtk.client.Vector2MaxOptions;
import moe.tochi.osbtk.client.Vector2MinOptions;
import moe.tochi.osbtk.client.Vector2MultiplyOptions;
import moe.tochi.osbtk.client.Vector2NegateOptions;
import moe.tochi.osbtk.client.Vector2NormalizeOptions;
import moe.tochi.osbtk.client.Vector2PerpendicularOptions;
import moe.tochi.osbtk.client.Vector2ReflectOptions;
import moe.tochi.osbtk.client.Vector2ScaleOptions;
import moe.tochi.osbtk.client.Vector2SubtractOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Vector2` base client.
 */
public abstract class Vector2 {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Add two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @return Add two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 add(moe.tochi.osbtk.model.Vector2 a, moe.tochi.osbtk.model.Vector2 b) throws ApiException {
        return add(Vector2AddOptions.builder().a(a).b(b).build());
    }

    /**
     * Add two 2D vectors.
     *
     * @param options Add two 2D vectors.
     *
     * @return Add two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 add(Vector2AddOptions options) throws ApiException {
        return new Vector2API(configuration()).add(new Vector2AddRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Return the distance between two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @return Return the distance between two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 distance(moe.tochi.osbtk.model.Vector2 a, moe.tochi.osbtk.model.Vector2 b) throws ApiException {
        return distance(Vector2DistanceOptions.builder().a(a).b(b).build());
    }

    /**
     * Return the distance between two 2D vectors.
     *
     * @param options Return the distance between two 2D vectors.
     *
     * @return Return the distance between two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 distance(Vector2DistanceOptions options) throws ApiException {
        return new Vector2API(configuration()).distance(new Vector2DistanceRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Compute the dot product of two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @return Compute the dot product of two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 dot(moe.tochi.osbtk.model.Vector2 a, moe.tochi.osbtk.model.Vector2 b) throws ApiException {
        return dot(Vector2DotOptions.builder().a(a).b(b).build());
    }

    /**
     * Compute the dot product of two 2D vectors.
     *
     * @param options Compute the dot product of two 2D vectors.
     *
     * @return Compute the dot product of two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 dot(Vector2DotOptions options) throws ApiException {
        return new Vector2API(configuration()).dot(new Vector2DotRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Return the length of a 2D vector.
     *
     * @param value The input vector.
     *
     * @return Return the length of a 2D vector.
     */
    public static moe.tochi.osbtk.model.Vector2 length(moe.tochi.osbtk.model.Vector2 value) throws ApiException {
        return length(Vector2LengthOptions.builder().value(value).build());
    }

    /**
     * Return the length of a 2D vector.
     *
     * @param options Return the length of a 2D vector.
     *
     * @return Return the length of a 2D vector.
     */
    public static moe.tochi.osbtk.model.Vector2 length(Vector2LengthOptions options) throws ApiException {
        return new Vector2API(configuration()).length(new Vector2LengthRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return the squared length of a 2D vector.
     *
     * @param value The input vector.
     *
     * @return Return the squared length of a 2D vector.
     */
    public static moe.tochi.osbtk.model.Vector2 lengthSquared(moe.tochi.osbtk.model.Vector2 value) throws ApiException {
        return lengthSquared(Vector2LengthSquaredOptions.builder().value(value).build());
    }

    /**
     * Return the squared length of a 2D vector.
     *
     * @param options Return the squared length of a 2D vector.
     *
     * @return Return the squared length of a 2D vector.
     */
    public static moe.tochi.osbtk.model.Vector2 lengthSquared(Vector2LengthSquaredOptions options) throws ApiException {
        return new Vector2API(configuration()).lengthSquared(new Vector2LengthSquaredRequest()
            .value(options.value)).getValue();
    }

    /**
     * Linearly interpolate between two 2D vectors.
     *
     * @param a The vector at `t = 0`.
     * @param b The vector at `t = 1`.
     * @param t The interpolation factor.
     *
     * @return Linearly interpolate between two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 lerp(moe.tochi.osbtk.model.Vector2 a, moe.tochi.osbtk.model.Vector2 b, Double t) throws ApiException {
        return lerp(Vector2LerpOptions.builder().a(a).b(b).t(t).build());
    }

    /**
     * Linearly interpolate between two 2D vectors.
     *
     * @param options Linearly interpolate between two 2D vectors.
     *
     * @return Linearly interpolate between two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 lerp(Vector2LerpOptions options) throws ApiException {
        return new Vector2API(configuration()).lerp(new Vector2LerpRequest()
            .a(options.a)
            .b(options.b)
            .t(options.t)).getValue();
    }

    /**
     * Return the component-wise maximum of two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @return Return the component-wise maximum of two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 max(moe.tochi.osbtk.model.Vector2 a, moe.tochi.osbtk.model.Vector2 b) throws ApiException {
        return max(Vector2MaxOptions.builder().a(a).b(b).build());
    }

    /**
     * Return the component-wise maximum of two 2D vectors.
     *
     * @param options Return the component-wise maximum of two 2D vectors.
     *
     * @return Return the component-wise maximum of two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 max(Vector2MaxOptions options) throws ApiException {
        return new Vector2API(configuration()).max(new Vector2MaxRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Return the component-wise minimum of two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @return Return the component-wise minimum of two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 min(moe.tochi.osbtk.model.Vector2 a, moe.tochi.osbtk.model.Vector2 b) throws ApiException {
        return min(Vector2MinOptions.builder().a(a).b(b).build());
    }

    /**
     * Return the component-wise minimum of two 2D vectors.
     *
     * @param options Return the component-wise minimum of two 2D vectors.
     *
     * @return Return the component-wise minimum of two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 min(Vector2MinOptions options) throws ApiException {
        return new Vector2API(configuration()).min(new Vector2MinRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Multiply two 2D vectors component-wise.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @return Multiply two 2D vectors component-wise.
     */
    public static moe.tochi.osbtk.model.Vector2 multiply(moe.tochi.osbtk.model.Vector2 a, moe.tochi.osbtk.model.Vector2 b) throws ApiException {
        return multiply(Vector2MultiplyOptions.builder().a(a).b(b).build());
    }

    /**
     * Multiply two 2D vectors component-wise.
     *
     * @param options Multiply two 2D vectors component-wise.
     *
     * @return Multiply two 2D vectors component-wise.
     */
    public static moe.tochi.osbtk.model.Vector2 multiply(Vector2MultiplyOptions options) throws ApiException {
        return new Vector2API(configuration()).multiply(new Vector2MultiplyRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Negate a 2D vector.
     *
     * @param value The vector to negate.
     *
     * @return Negate a 2D vector.
     */
    public static moe.tochi.osbtk.model.Vector2 negate(moe.tochi.osbtk.model.Vector2 value) throws ApiException {
        return negate(Vector2NegateOptions.builder().value(value).build());
    }

    /**
     * Negate a 2D vector.
     *
     * @param options Negate a 2D vector.
     *
     * @return Negate a 2D vector.
     */
    public static moe.tochi.osbtk.model.Vector2 negate(Vector2NegateOptions options) throws ApiException {
        return new Vector2API(configuration()).negate(new Vector2NegateRequest()
            .value(options.value)).getValue();
    }

    /**
     * Normalize a 2D vector to unit length.
     *
     * @param value The vector to normalize.
     *
     * @return Normalize a 2D vector to unit length.
     */
    public static moe.tochi.osbtk.model.Vector2 normalize(moe.tochi.osbtk.model.Vector2 value) throws ApiException {
        return normalize(Vector2NormalizeOptions.builder().value(value).build());
    }

    /**
     * Normalize a 2D vector to unit length.
     *
     * @param options Normalize a 2D vector to unit length.
     *
     * @return Normalize a 2D vector to unit length.
     */
    public static moe.tochi.osbtk.model.Vector2 normalize(Vector2NormalizeOptions options) throws ApiException {
        return new Vector2API(configuration()).normalize(new Vector2NormalizeRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @param value The input vector.
     *
     * @return Return a 2D vector rotated 90 degrees counter-clockwise.
     */
    public static moe.tochi.osbtk.model.Vector2 perpendicular(moe.tochi.osbtk.model.Vector2 value) throws ApiException {
        return perpendicular(Vector2PerpendicularOptions.builder().value(value).build());
    }

    /**
     * Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @param options Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @return Return a 2D vector rotated 90 degrees counter-clockwise.
     */
    public static moe.tochi.osbtk.model.Vector2 perpendicular(Vector2PerpendicularOptions options) throws ApiException {
        return new Vector2API(configuration()).perpendicular(new Vector2PerpendicularRequest()
            .value(options.value)).getValue();
    }

    /**
     * Reflect a 2D vector about a normal.
     *
     * @param vector The vector to reflect.
     * @param normal The reflection normal.
     *
     * @return Reflect a 2D vector about a normal.
     */
    public static moe.tochi.osbtk.model.Vector2 reflect(moe.tochi.osbtk.model.Vector2 vector, moe.tochi.osbtk.model.Vector2 normal) throws ApiException {
        return reflect(Vector2ReflectOptions.builder().vector(vector).normal(normal).build());
    }

    /**
     * Reflect a 2D vector about a normal.
     *
     * @param options Reflect a 2D vector about a normal.
     *
     * @return Reflect a 2D vector about a normal.
     */
    public static moe.tochi.osbtk.model.Vector2 reflect(Vector2ReflectOptions options) throws ApiException {
        return new Vector2API(configuration()).reflect(new Vector2ReflectRequest()
            .normal(options.normal)
            .vector(options.vector)).getValue();
    }

    /**
     * Scale a 2D vector by a scalar.
     *
     * @param value The vector to scale.
     * @param factor The scale factor.
     *
     * @return Scale a 2D vector by a scalar.
     */
    public static moe.tochi.osbtk.model.Vector2 scale(moe.tochi.osbtk.model.Vector2 value, Double factor) throws ApiException {
        return scale(Vector2ScaleOptions.builder().value(value).factor(factor).build());
    }

    /**
     * Scale a 2D vector by a scalar.
     *
     * @param options Scale a 2D vector by a scalar.
     *
     * @return Scale a 2D vector by a scalar.
     */
    public static moe.tochi.osbtk.model.Vector2 scale(Vector2ScaleOptions options) throws ApiException {
        return new Vector2API(configuration()).scale(new Vector2ScaleRequest()
            .factor(options.factor)
            .value(options.value)).getValue();
    }

    /**
     * Subtract two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @return Subtract two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 subtract(moe.tochi.osbtk.model.Vector2 a, moe.tochi.osbtk.model.Vector2 b) throws ApiException {
        return subtract(Vector2SubtractOptions.builder().a(a).b(b).build());
    }

    /**
     * Subtract two 2D vectors.
     *
     * @param options Subtract two 2D vectors.
     *
     * @return Subtract two 2D vectors.
     */
    public static moe.tochi.osbtk.model.Vector2 subtract(Vector2SubtractOptions options) throws ApiException {
        return new Vector2API(configuration()).subtract(new Vector2SubtractRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }
}
