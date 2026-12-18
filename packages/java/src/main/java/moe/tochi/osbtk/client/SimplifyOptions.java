package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * A Douglas-Peucker simplification request.
 */
public final class SimplifyOptions {
    /**
     * The polyline to simplify.
     */
    public final List<Vector2> points;
    /**
     * The maximum deviation to allow.
     */
    public final Double tolerance;

    private SimplifyOptions(Builder builder) {
        this.points = builder.points;
        this.tolerance = builder.tolerance;
    }

    /**
     * Creates options for `SimplifyOptions` with positional values.
     */
    public SimplifyOptions(List<Vector2> points, Double tolerance) {
        java.util.Objects.requireNonNull(points, "points");
        java.util.Objects.requireNonNull(tolerance, "tolerance");
        this.points = points;
        this.tolerance = tolerance;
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
     * Builder for {@link SimplifyOptions}.
     */
    public static final class Builder {
        private List<Vector2> points;
        private Double tolerance;

        /**
         * The polyline to simplify.
         */
        public Builder points(List<Vector2> value) {
            this.points = value;
            return this;
        }

        /**
         * The maximum deviation to allow.
         */
        public Builder tolerance(Double value) {
            this.tolerance = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SimplifyOptions build() {
            java.util.Objects.requireNonNull(points, "points");
            java.util.Objects.requireNonNull(tolerance, "tolerance");
            return new SimplifyOptions(this);
        }
    }
}
