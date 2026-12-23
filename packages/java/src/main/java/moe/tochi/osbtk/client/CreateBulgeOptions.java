package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Bulge` Distort effect.
 */
public final class CreateBulgeOptions {
    /**
     * Antialiasing (Best Qual Only) (0: Low, 1: High).
     */
    public final Long antialiasing;
    /**
     * Bulge Center.
     */
    public final Vector2 center;
    /**
     * Bulge Height [range -4..4].
     */
    public final Double height;
    /**
     * Horizontal Radius [range 0..4000].
     */
    public final Double hradius;
    /**
     * Pin All Edges.
     */
    public final Boolean pinAllEdges;
    /**
     * Taper Radius [range 0..100].
     */
    public final Double taperRadius;
    /**
     * Vertical Radius [range 0..4000].
     */
    public final Double vradius;

    private CreateBulgeOptions(Builder builder) {
        this.antialiasing = builder.antialiasing;
        this.center = builder.center;
        this.height = builder.height;
        this.hradius = builder.hradius;
        this.pinAllEdges = builder.pinAllEdges;
        this.taperRadius = builder.taperRadius;
        this.vradius = builder.vradius;
    }

    /**
     * Creates options for `CreateBulgeOptions` with positional values.
     */
    public CreateBulgeOptions() {
        this.antialiasing = null;
        this.center = null;
        this.height = null;
        this.hradius = null;
        this.pinAllEdges = null;
        this.taperRadius = null;
        this.vradius = null;
    }

    /**
     * Creates options for `CreateBulgeOptions` with positional values.
     */
    public CreateBulgeOptions(Double hradius) {
        this.antialiasing = null;
        this.center = null;
        this.height = null;
        this.hradius = hradius;
        this.pinAllEdges = null;
        this.taperRadius = null;
        this.vradius = null;
    }

    /**
     * Creates options for `CreateBulgeOptions` with positional values.
     */
    public CreateBulgeOptions(Double hradius, Double vradius) {
        this.antialiasing = null;
        this.center = null;
        this.height = null;
        this.hradius = hradius;
        this.pinAllEdges = null;
        this.taperRadius = null;
        this.vradius = vradius;
    }

    /**
     * Creates options for `CreateBulgeOptions` with positional values.
     */
    public CreateBulgeOptions(Double hradius, Double vradius, Vector2 center) {
        this.antialiasing = null;
        this.center = center;
        this.height = null;
        this.hradius = hradius;
        this.pinAllEdges = null;
        this.taperRadius = null;
        this.vradius = vradius;
    }

    /**
     * Creates options for `CreateBulgeOptions` with positional values.
     */
    public CreateBulgeOptions(Double hradius, Double vradius, Vector2 center, Double height) {
        this.antialiasing = null;
        this.center = center;
        this.height = height;
        this.hradius = hradius;
        this.pinAllEdges = null;
        this.taperRadius = null;
        this.vradius = vradius;
    }

    /**
     * Creates options for `CreateBulgeOptions` with positional values.
     */
    public CreateBulgeOptions(Double hradius, Double vradius, Vector2 center, Double height, Double taperRadius) {
        this.antialiasing = null;
        this.center = center;
        this.height = height;
        this.hradius = hradius;
        this.pinAllEdges = null;
        this.taperRadius = taperRadius;
        this.vradius = vradius;
    }

    /**
     * Creates options for `CreateBulgeOptions` with positional values.
     */
    public CreateBulgeOptions(Double hradius, Double vradius, Vector2 center, Double height, Double taperRadius, Long antialiasing) {
        this.antialiasing = antialiasing;
        this.center = center;
        this.height = height;
        this.hradius = hradius;
        this.pinAllEdges = null;
        this.taperRadius = taperRadius;
        this.vradius = vradius;
    }

    /**
     * Creates options for `CreateBulgeOptions` with positional values.
     */
    public CreateBulgeOptions(Double hradius, Double vradius, Vector2 center, Double height, Double taperRadius, Long antialiasing, Boolean pinAllEdges) {
        this.antialiasing = antialiasing;
        this.center = center;
        this.height = height;
        this.hradius = hradius;
        this.pinAllEdges = pinAllEdges;
        this.taperRadius = taperRadius;
        this.vradius = vradius;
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
     * Builder for {@link CreateBulgeOptions}.
     */
    public static final class Builder {
        private Long antialiasing;
        private Vector2 center;
        private Double height;
        private Double hradius;
        private Boolean pinAllEdges;
        private Double taperRadius;
        private Double vradius;

        /**
         * Antialiasing (Best Qual Only) (0: Low, 1: High).
         */
        public Builder antialiasing(Long value) {
            this.antialiasing = value;
            return this;
        }

        /**
         * Bulge Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Bulge Height [range -4..4].
         */
        public Builder height(Double value) {
            this.height = value;
            return this;
        }

        /**
         * Horizontal Radius [range 0..4000].
         */
        public Builder hradius(Double value) {
            this.hradius = value;
            return this;
        }

        /**
         * Pin All Edges.
         */
        public Builder pinAllEdges(Boolean value) {
            this.pinAllEdges = value;
            return this;
        }

        /**
         * Taper Radius [range 0..100].
         */
        public Builder taperRadius(Double value) {
            this.taperRadius = value;
            return this;
        }

        /**
         * Vertical Radius [range 0..4000].
         */
        public Builder vradius(Double value) {
            this.vradius = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateBulgeOptions build() {
            return new CreateBulgeOptions(this);
        }
    }
}
