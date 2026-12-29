package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Vector4API;
import moe.tochi.osbtk.model.Vector4AddRequest;
import moe.tochi.osbtk.model.Vector4DotRequest;
import moe.tochi.osbtk.model.Vector4LengthRequest;
import moe.tochi.osbtk.model.Vector4NormalizeRequest;
import moe.tochi.osbtk.model.Vector4ScaleRequest;
import moe.tochi.osbtk.model.Vector4SubtractRequest;
import moe.tochi.osbtk.client.Vector4AddOptions;
import moe.tochi.osbtk.client.Vector4DotOptions;
import moe.tochi.osbtk.client.Vector4LengthOptions;
import moe.tochi.osbtk.client.Vector4NormalizeOptions;
import moe.tochi.osbtk.client.Vector4ScaleOptions;
import moe.tochi.osbtk.client.Vector4SubtractOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Vector4` base client.
 */
public abstract class Vector4 {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Add two 4D vectors.
     *
     * @param a The first 4D vector.
     * @param b The second 4D vector.
     *
     * @return Add two 4D vectors.
     */
    public static moe.tochi.osbtk.model.Vector4 add(moe.tochi.osbtk.model.Vector4 a, moe.tochi.osbtk.model.Vector4 b) throws ApiException {
        return add(Vector4AddOptions.builder().a(a).b(b).build());
    }

    /**
     * Add two 4D vectors.
     *
     * @param options Add two 4D vectors.
     *
     * @return Add two 4D vectors.
     */
    public static moe.tochi.osbtk.model.Vector4 add(Vector4AddOptions options) throws ApiException {
        return new Vector4API(configuration()).add(new Vector4AddRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Compute the dot product of two 4D vectors.
     *
     * @param a The first 4D vector.
     * @param b The second 4D vector.
     *
     * @return Compute the dot product of two 4D vectors.
     */
    public static moe.tochi.osbtk.model.Vector4 dot(moe.tochi.osbtk.model.Vector4 a, moe.tochi.osbtk.model.Vector4 b) throws ApiException {
        return dot(Vector4DotOptions.builder().a(a).b(b).build());
    }

    /**
     * Compute the dot product of two 4D vectors.
     *
     * @param options Compute the dot product of two 4D vectors.
     *
     * @return Compute the dot product of two 4D vectors.
     */
    public static moe.tochi.osbtk.model.Vector4 dot(Vector4DotOptions options) throws ApiException {
        return new Vector4API(configuration()).dot(new Vector4DotRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }

    /**
     * Return the length of a 4D vector.
     *
     * @param value The input vector.
     *
     * @return Return the length of a 4D vector.
     */
    public static moe.tochi.osbtk.model.Vector4 length(moe.tochi.osbtk.model.Vector4 value) throws ApiException {
        return length(Vector4LengthOptions.builder().value(value).build());
    }

    /**
     * Return the length of a 4D vector.
     *
     * @param options Return the length of a 4D vector.
     *
     * @return Return the length of a 4D vector.
     */
    public static moe.tochi.osbtk.model.Vector4 length(Vector4LengthOptions options) throws ApiException {
        return new Vector4API(configuration()).length(new Vector4LengthRequest()
            .value(options.value)).getValue();
    }

    /**
     * Normalize a 4D vector to unit length.
     *
     * @param value The vector to normalize.
     *
     * @return Normalize a 4D vector to unit length.
     */
    public static moe.tochi.osbtk.model.Vector4 normalize(moe.tochi.osbtk.model.Vector4 value) throws ApiException {
        return normalize(Vector4NormalizeOptions.builder().value(value).build());
    }

    /**
     * Normalize a 4D vector to unit length.
     *
     * @param options Normalize a 4D vector to unit length.
     *
     * @return Normalize a 4D vector to unit length.
     */
    public static moe.tochi.osbtk.model.Vector4 normalize(Vector4NormalizeOptions options) throws ApiException {
        return new Vector4API(configuration()).normalize(new Vector4NormalizeRequest()
            .value(options.value)).getValue();
    }

    /**
     * Scale a 4D vector by a scalar.
     *
     * @param value The vector to scale.
     * @param factor The scale factor.
     *
     * @return Scale a 4D vector by a scalar.
     */
    public static moe.tochi.osbtk.model.Vector4 scale(moe.tochi.osbtk.model.Vector4 value, Double factor) throws ApiException {
        return scale(Vector4ScaleOptions.builder().value(value).factor(factor).build());
    }

    /**
     * Scale a 4D vector by a scalar.
     *
     * @param options Scale a 4D vector by a scalar.
     *
     * @return Scale a 4D vector by a scalar.
     */
    public static moe.tochi.osbtk.model.Vector4 scale(Vector4ScaleOptions options) throws ApiException {
        return new Vector4API(configuration()).scale(new Vector4ScaleRequest()
            .factor(options.factor)
            .value(options.value)).getValue();
    }

    /**
     * Subtract two 4D vectors.
     *
     * @param a The first 4D vector.
     * @param b The second 4D vector.
     *
     * @return Subtract two 4D vectors.
     */
    public static moe.tochi.osbtk.model.Vector4 subtract(moe.tochi.osbtk.model.Vector4 a, moe.tochi.osbtk.model.Vector4 b) throws ApiException {
        return subtract(Vector4SubtractOptions.builder().a(a).b(b).build());
    }

    /**
     * Subtract two 4D vectors.
     *
     * @param options Subtract two 4D vectors.
     *
     * @return Subtract two 4D vectors.
     */
    public static moe.tochi.osbtk.model.Vector4 subtract(Vector4SubtractOptions options) throws ApiException {
        return new Vector4API(configuration()).subtract(new Vector4SubtractRequest()
            .a(options.a)
            .b(options.b)).getValue();
    }
}
