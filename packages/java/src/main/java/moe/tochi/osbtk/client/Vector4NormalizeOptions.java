package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector4;
import java.util.List;
import java.util.Map;

/**
 * Normalize a 4D vector to unit length.
 */
public final class Vector4NormalizeOptions {
    /**
     * The vector to normalize.
     */
    public final Vector4 value;

    private Vector4NormalizeOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `Vector4NormalizeOptions` with positional values.
     */
    public Vector4NormalizeOptions(Vector4 value) {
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
     * Builder for {@link Vector4NormalizeOptions}.
     */
    public static final class Builder {
        private Vector4 value;

        /**
         * The vector to normalize.
         */
        public Builder value(Vector4 value) {
            this.value = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Vector4NormalizeOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new Vector4NormalizeOptions(this);
        }
    }
}
