package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Return the length of a 3D vector.
 */
public final class Vector3LengthOptions {
    /**
     * The input vector.
     */
    public final Vector3 value;

    private Vector3LengthOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `Vector3LengthOptions` with positional values.
     */
    public Vector3LengthOptions(Vector3 value) {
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
     * Builder for {@link Vector3LengthOptions}.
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
        public Vector3LengthOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new Vector3LengthOptions(this);
        }
    }
}
