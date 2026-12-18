package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Evaluate a smooth Hermite interpolation between two edges.
 */
public final class MathSmoothstepOptions {
    /**
     * The lower edge.
     */
    public final Double edge0;
    /**
     * The upper edge.
     */
    public final Double edge1;
    /**
     * The sample point.
     */
    public final Double x;

    private MathSmoothstepOptions(Builder builder) {
        this.edge0 = builder.edge0;
        this.edge1 = builder.edge1;
        this.x = builder.x;
    }

    /**
     * Creates options for `MathSmoothstepOptions` with positional values.
     */
    public MathSmoothstepOptions(Double edge0, Double edge1, Double x) {
        java.util.Objects.requireNonNull(edge0, "edge0");
        java.util.Objects.requireNonNull(edge1, "edge1");
        java.util.Objects.requireNonNull(x, "x");
        this.edge0 = edge0;
        this.edge1 = edge1;
        this.x = x;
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
     * Builder for {@link MathSmoothstepOptions}.
     */
    public static final class Builder {
        private Double edge0;
        private Double edge1;
        private Double x;

        /**
         * The lower edge.
         */
        public Builder edge0(Double value) {
            this.edge0 = value;
            return this;
        }

        /**
         * The upper edge.
         */
        public Builder edge1(Double value) {
            this.edge1 = value;
            return this;
        }

        /**
         * The sample point.
         */
        public Builder x(Double value) {
            this.x = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathSmoothstepOptions build() {
            java.util.Objects.requireNonNull(edge0, "edge0");
            java.util.Objects.requireNonNull(edge1, "edge1");
            java.util.Objects.requireNonNull(x, "x");
            return new MathSmoothstepOptions(this);
        }
    }
}
