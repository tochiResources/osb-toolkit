package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * An ellipse sampling request.
 */
public final class EllipseOptions {
    /**
     * The ellipse centre.
     */
    public final Vector2 center;
    /**
     * The number of points (default `64`).
     */
    public final Integer count;
    /**
     * The horizontal radius.
     */
    public final Double radiusX;
    /**
     * The vertical radius.
     */
    public final Double radiusY;

    private EllipseOptions(Builder builder) {
        this.center = builder.center;
        this.count = builder.count;
        this.radiusX = builder.radiusX;
        this.radiusY = builder.radiusY;
    }

    /**
     * Creates options for `EllipseOptions` with positional values.
     */
    public EllipseOptions(Vector2 center, Double radiusX, Double radiusY) {
        java.util.Objects.requireNonNull(center, "center");
        java.util.Objects.requireNonNull(radiusX, "radiusX");
        java.util.Objects.requireNonNull(radiusY, "radiusY");
        this.center = center;
        this.count = null;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
    }

    /**
     * Creates options for `EllipseOptions` with positional values.
     */
    public EllipseOptions(Vector2 center, Double radiusX, Double radiusY, Integer count) {
        java.util.Objects.requireNonNull(center, "center");
        java.util.Objects.requireNonNull(radiusX, "radiusX");
        java.util.Objects.requireNonNull(radiusY, "radiusY");
        this.center = center;
        this.count = count;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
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
     * Builder for {@link EllipseOptions}.
     */
    public static final class Builder {
        private Vector2 center;
        private Integer count;
        private Double radiusX;
        private Double radiusY;

        /**
         * The ellipse centre.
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
         * The horizontal radius.
         */
        public Builder radiusX(Double value) {
            this.radiusX = value;
            return this;
        }

        /**
         * The vertical radius.
         */
        public Builder radiusY(Double value) {
            this.radiusY = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public EllipseOptions build() {
            java.util.Objects.requireNonNull(center, "center");
            java.util.Objects.requireNonNull(radiusX, "radiusX");
            java.util.Objects.requireNonNull(radiusY, "radiusY");
            return new EllipseOptions(this);
        }
    }
}
