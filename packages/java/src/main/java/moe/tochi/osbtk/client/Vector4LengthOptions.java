package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector4;
import java.util.List;
import java.util.Map;

/**
 * Return the length of a 4D vector.
 */
public final class Vector4LengthOptions {
    /**
     * The input vector.
     */
    public final Vector4 value;

    private Vector4LengthOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `Vector4LengthOptions` with positional values.
     */
    public Vector4LengthOptions(Vector4 value) {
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
     * Builder for {@link Vector4LengthOptions}.
     */
    public static final class Builder {
        private Vector4 value;

        /**
         * The input vector.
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
        public Vector4LengthOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new Vector4LengthOptions(this);
        }
    }
}
