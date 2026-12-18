package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * A circular-arc sampling request.
 */
public final class ArcOptions {
    /**
     * The arc centre.
     */
    public final Vector2 center;
    /**
     * The number of points (default `64`).
     */
    public final Integer count;
    /**
     * The radius.
     */
    public final Double radius;
    /**
     * The start angle in degrees.
     */
    public final Double startAngle;
    /**
     * The sweep angle in degrees.
     */
    public final Double sweepAngle;

    private ArcOptions(Builder builder) {
        this.center = builder.center;
        this.count = builder.count;
        this.radius = builder.radius;
        this.startAngle = builder.startAngle;
        this.sweepAngle = builder.sweepAngle;
    }

    /**
     * Creates options for `ArcOptions` with positional values.
     */
    public ArcOptions(Vector2 center, Double radius, Double startAngle, Double sweepAngle) {
        java.util.Objects.requireNonNull(center, "center");
        java.util.Objects.requireNonNull(radius, "radius");
        java.util.Objects.requireNonNull(startAngle, "startAngle");
        java.util.Objects.requireNonNull(sweepAngle, "sweepAngle");
        this.center = center;
        this.count = null;
        this.radius = radius;
        this.startAngle = startAngle;
        this.sweepAngle = sweepAngle;
    }

    /**
     * Creates options for `ArcOptions` with positional values.
     */
    public ArcOptions(Vector2 center, Double radius, Double startAngle, Double sweepAngle, Integer count) {
        java.util.Objects.requireNonNull(center, "center");
        java.util.Objects.requireNonNull(radius, "radius");
        java.util.Objects.requireNonNull(startAngle, "startAngle");
        java.util.Objects.requireNonNull(sweepAngle, "sweepAngle");
        this.center = center;
        this.count = count;
        this.radius = radius;
        this.startAngle = startAngle;
        this.sweepAngle = sweepAngle;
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
     * Builder for {@link ArcOptions}.
     */
    public static final class Builder {
        private Vector2 center;
        private Integer count;
        private Double radius;
        private Double startAngle;
        private Double sweepAngle;

        /**
         * The arc centre.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * The number of points (default `64`).
         */
        public Builder count(Integer value) {
            this.count = value;
            return this;
        }

        /**
         * The radius.
         */
        public Builder radius(Double value) {
            this.radius = value;
            return this;
        }

        /**
         * The start angle in degrees.
         */
        public Builder startAngle(Double value) {
            this.startAngle = value;
            return this;
        }

        /**
         * The sweep angle in degrees.
         */
        public Builder sweepAngle(Double value) {
            this.sweepAngle = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ArcOptions build() {
            java.util.Objects.requireNonNull(center, "center");
            java.util.Objects.requireNonNull(radius, "radius");
            java.util.Objects.requireNonNull(startAngle, "startAngle");
            java.util.Objects.requireNonNull(sweepAngle, "sweepAngle");
            return new ArcOptions(this);
        }
    }
}
