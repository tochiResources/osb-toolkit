package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Return the XY components of a 3D vector.
 */
public final class MathVec3XyOptions {
    /**
     * The input vector.
     */
    public final Vector3 value;

    private MathVec3XyOptions(Builder builder) {
        this.value = builder.value;
    }

    /**
     * Creates options for `MathVec3XyOptions` with positional values.
     */
    public MathVec3XyOptions(Vector3 value) {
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
     * Builder for {@link MathVec3XyOptions}.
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
        public MathVec3XyOptions build() {
            java.util.Objects.requireNonNull(value, "value");
            return new MathVec3XyOptions(this);
        }
    }
}
