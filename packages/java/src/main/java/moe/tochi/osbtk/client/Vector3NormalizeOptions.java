package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Normalize a 3D vector to unit length.
 */
public final class Vector3NormalizeOptions {
    /**
     * The vector to normalize.
     */
    public final Vector3 value;

    private Vector3NormalizeOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `Vector3NormalizeOptions` with positional values.
     */
    public Vector3NormalizeOptions(Vector3 value) {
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
     * Builder for {@link Vector3NormalizeOptions}.
     */
    public static final class Builder {
        private Vector3 value;

        /**
         * The vector to normalize.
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
        public Vector3NormalizeOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new Vector3NormalizeOptions(this);
        }
    }
}
