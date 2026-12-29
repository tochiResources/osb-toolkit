package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Return the XY components of a 3D vector.
 */
public final class Vector3XyOptions {
    /**
     * The input vector.
     */
    public final Vector3 value;

    private Vector3XyOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `Vector3XyOptions` with positional values.
     */
    public Vector3XyOptions(Vector3 value) {
        java.util.Objects.requireNonNull(value, "value");
        this.value = value;
    }

    /**
     * Creates a new builder for these options.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder for {@link Vector3XyOptions}.
     */
    public static final class Builder {
        private Vector3 value;

        /**
         * The input vector.
         */
        public Builder value(Vector3 value) {
            this.value = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Vector3XyOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new Vector3XyOptions(this);
        }
    }
}
