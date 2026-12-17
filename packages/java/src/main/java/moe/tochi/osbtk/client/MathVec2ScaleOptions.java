package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Scale a 2D vector by a scalar.
 */
public final class MathVec2ScaleOptions {
    /**
     * The scale factor.
     */
    public final Double factor;
    /**
     * The vector to scale.
     */
    public final Vector2 value;

    private MathVec2ScaleOptions(Builder builder) {
        this.factor = builder.factor;
        this.value = builder.value;
    }

    /**
     * Creates options for `MathVec2ScaleOptions` with positional values.
     */
    public MathVec2ScaleOptions(Vector2 value, Double factor) {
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
     * Builder for {@link MathVec2ScaleOptions}.
     */
    public static final class Builder {
        private Double factor;
        private Vector2 value;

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
        public Builder value(Vector2 value) {
            this.value = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathVec2ScaleOptions build() {
            java.util.Objects.requireNonNull(factor, "factor");
            java.util.Objects.requireNonNull(value, "value");
            return new MathVec2ScaleOptions(this);
        }
    }
}
