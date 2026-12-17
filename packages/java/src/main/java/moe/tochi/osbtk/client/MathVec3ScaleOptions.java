package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Scale a 3D vector by a scalar.
 */
public final class MathVec3ScaleOptions {
    /**
     * The scale factor.
     */
    public final Double factor;
    /**
     * The vector to scale.
     */
    public final Vector3 value;

    private MathVec3ScaleOptions(Builder builder) {
        this.factor = builder.factor;
        this.value = builder.value;
    }

    /**
     * Creates options for `MathVec3ScaleOptions` with positional values.
     */
    public MathVec3ScaleOptions(Vector3 value, Double factor) {
        java.util.Objects.requireNonNull(value, "value");
        java.util.Objects.requireNonNull(factor, "factor");
        this.factor = factor;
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
     * Builder for {@link MathVec3ScaleOptions}.
     */
    public static final class Builder {
        private Double factor;
        private Vector3 value;

        /**
         * The scale factor.
         */
        public Builder factor(Double value) {
            this.factor = value;
            return this;
        }

        /**
         * The vector to scale.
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
        public MathVec3ScaleOptions build() {
            java.util.Objects.requireNonNull(factor, "factor");
            java.util.Objects.requireNonNull(value, "value");
            return new MathVec3ScaleOptions(this);
        }
    }
}
