package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector4;
import java.util.List;
import java.util.Map;

/**
 * Scale a 4D vector by a scalar.
 */
public final class Vector4ScaleOptions {
    /**
     * The scale factor.
     */
    public final Double factor;
    /**
     * The vector to scale.
     */
    public final Vector4 value;

    private Vector4ScaleOptions(Builder builder) {
        this.factor = builder.factor;
        this.value = builder.value;
    }

    /**
     * Creates options for `Vector4ScaleOptions` with positional values.
     */
    public Vector4ScaleOptions(Vector4 value, Double factor) {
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
     * Builder for {@link Vector4ScaleOptions}.
     */
    public static final class Builder {
        private Double factor;
        private Vector4 value;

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
        public Builder value(Vector4 value) {
            this.value = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Vector4ScaleOptions build() {
            java.util.Objects.requireNonNull(factor, "factor");
            java.util.Objects.requireNonNull(value, "value");
            return new Vector4ScaleOptions(this);
        }
    }
}
