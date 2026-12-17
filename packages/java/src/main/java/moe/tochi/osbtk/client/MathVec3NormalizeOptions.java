package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Normalize a 3D vector to unit length.
 */
public final class MathVec3NormalizeOptions {
    /**
     * The vector to normalize.
     */
    public final Vector3 value;

    private MathVec3NormalizeOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `MathVec3NormalizeOptions` with positional values.
     */
    public MathVec3NormalizeOptions(Vector3 value) {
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
     * Builder for {@link MathVec3NormalizeOptions}.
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
        public MathVec3NormalizeOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new MathVec3NormalizeOptions(this);
        }
    }
}
