package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * A polyline stroking request.
 */
public final class StrokeOptions {
    /**
     * Whether the centreline is closed (default `false`).
     */
    public final Boolean closed;
    /**
     * The centreline points.
     */
    public final List<Vector2> points;
    /**
     * The total stroke width.
     */
    public final Double width;

    private StrokeOptions(Builder builder) {
        this.closed = builder.closed;
        this.points = builder.points;
        this.width = builder.width;
    }

    /**
     * Creates options for `StrokeOptions` with positional values.
     */
    public StrokeOptions(List<Vector2> points, Double width) {
        java.util.Objects.requireNonNull(points, "points");
        java.util.Objects.requireNonNull(width, "width");
        this.closed = null;
        this.points = points;
        this.width = width;
    }

    /**
     * Creates options for `StrokeOptions` with positional values.
     */
    public StrokeOptions(List<Vector2> points, Double width, Boolean closed) {
        java.util.Objects.requireNonNull(points, "points");
        java.util.Objects.requireNonNull(width, "width");
        this.closed = closed;
        this.points = points;
        this.width = width;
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
     * Builder for {@link StrokeOptions}.
     */
    public static final class Builder {
        private Boolean closed;
        private List<Vector2> points;
        private Double width;

        /**
         * Whether the centreline is closed (default `false`).
         */
        public Builder closed(Boolean value) {
            this.closed = value;
            return this;
        }

        /**
         * The centreline points.
         */
        public Builder points(List<Vector2> value) {
            this.points = value;
            return this;
        }

        /**
         * The total stroke width.
         */
        public Builder width(Double value) {
            this.width = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public StrokeOptions build() {
            java.util.Objects.requireNonNull(points, "points");
            java.util.Objects.requireNonNull(width, "width");
            return new StrokeOptions(this);
        }
    }
}
