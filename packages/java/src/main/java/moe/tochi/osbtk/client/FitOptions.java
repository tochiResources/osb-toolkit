package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * A curve-fitting request: approximate a polyline with cubic Béziers.
 */
public final class FitOptions {
    /**
     * The points to fit.
     */
    public final List<Vector2> points;
    /**
     * The maximum allowed deviation.
     */
    public final Double tolerance;

    private FitOptions(Builder builder) {
        this.points = builder.points;
        this.tolerance = builder.tolerance;
    }

    /**
     * Creates options for `FitOptions` with positional values.
     */
    public FitOptions(List<Vector2> points, Double tolerance) {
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
     * Builder for {@link FitOptions}.
     */
    public static final class Builder {
        private List<Vector2> points;
        private Double tolerance;

        /**
         * The points to fit.
         */
        public Builder points(List<Vector2> value) {
            this.points = value;
            return this;
        }

        /**
         * The maximum allowed deviation.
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
        public FitOptions build() {
            java.util.Objects.requireNonNull(points, "points");
            java.util.Objects.requireNonNull(tolerance, "tolerance");
            return new FitOptions(this);
        }
    }
}
