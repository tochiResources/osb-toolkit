package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;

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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Boolean closed;
        private List<Vector2> points;
        private Double width;

        public Builder closed(Boolean value) {
            this.closed = value;
            return this;
        }

        public Builder points(List<Vector2> value) {
            this.points = value;
            return this;
        }

        public Builder width(Double value) {
            this.width = value;
            return this;
        }

        public StrokeOptions build() {
            java.util.Objects.requireNonNull(points, "points");
            java.util.Objects.requireNonNull(width, "width");
            return new StrokeOptions(this);
        }
    }
}
