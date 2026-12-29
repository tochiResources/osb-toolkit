package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Light Sweep` Generate effect.
 */
public final class CreateLightSweepOptions {
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Direction.
     */
    public final Double direction;
    /**
     * Edge Intensity [range 0..500].
     */
    public final Double edgeIntensity;
    /**
     * Edge Thickness [range 0..100].
     */
    public final Double edgeThickness;
    /**
     * Light Color.
     */
    public final Color4 lightColor;
    /**
     * Light Reception (0: Add, 1: Composite, 2: Cutout).
     */
    public final Long lightReceptionMode;
    /**
     * Shape (0: Linear, 1: Smooth, 2: Sharp).
     */
    public final Long shape;
    /**
     * Sweep Intensity [range 0..500].
     */
    public final Double sweepIntensity;
    /**
     * Width [range 0..4000].
     */
    public final Double width;

    private CreateLightSweepOptions(Builder builder) {
        this.center = builder.center;
        this.direction = builder.direction;
        this.edgeIntensity = builder.edgeIntensity;
        this.edgeThickness = builder.edgeThickness;
        this.lightColor = builder.lightColor;
        this.lightReceptionMode = builder.lightReceptionMode;
        this.shape = builder.shape;
        this.sweepIntensity = builder.sweepIntensity;
        this.width = builder.width;
    }

    /**
     * Creates options for `CreateLightSweepOptions` with positional values.
     */
    public CreateLightSweepOptions() {
        this.center = null;
        this.direction = null;
        this.edgeIntensity = null;
        this.edgeThickness = null;
        this.lightColor = null;
        this.lightReceptionMode = null;
        this.shape = null;
        this.sweepIntensity = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateLightSweepOptions` with positional values.
     */
    public CreateLightSweepOptions(Vector2 center) {
        this.center = center;
        this.direction = null;
        this.edgeIntensity = null;
        this.edgeThickness = null;
        this.lightColor = null;
        this.lightReceptionMode = null;
        this.shape = null;
        this.sweepIntensity = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateLightSweepOptions` with positional values.
     */
    public CreateLightSweepOptions(Vector2 center, Double direction) {
        this.center = center;
        this.direction = direction;
        this.edgeIntensity = null;
        this.edgeThickness = null;
        this.lightColor = null;
        this.lightReceptionMode = null;
        this.shape = null;
        this.sweepIntensity = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateLightSweepOptions` with positional values.
     */
    public CreateLightSweepOptions(Vector2 center, Double direction, Long shape) {
        this.center = center;
        this.direction = direction;
        this.edgeIntensity = null;
        this.edgeThickness = null;
        this.lightColor = null;
        this.lightReceptionMode = null;
        this.shape = shape;
        this.sweepIntensity = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateLightSweepOptions` with positional values.
     */
    public CreateLightSweepOptions(Vector2 center, Double direction, Long shape, Double width) {
        this.center = center;
        this.direction = direction;
        this.edgeIntensity = null;
        this.edgeThickness = null;
        this.lightColor = null;
        this.lightReceptionMode = null;
        this.shape = shape;
        this.sweepIntensity = null;
        this.width = width;
    }

    /**
     * Creates options for `CreateLightSweepOptions` with positional values.
     */
    public CreateLightSweepOptions(Vector2 center, Double direction, Long shape, Double width, Double sweepIntensity) {
        this.center = center;
        this.direction = direction;
        this.edgeIntensity = null;
        this.edgeThickness = null;
        this.lightColor = null;
        this.lightReceptionMode = null;
        this.shape = shape;
        this.sweepIntensity = sweepIntensity;
        this.width = width;
    }

    /**
     * Creates options for `CreateLightSweepOptions` with positional values.
     */
    public CreateLightSweepOptions(Vector2 center, Double direction, Long shape, Double width, Double sweepIntensity, Double edgeIntensity) {
        this.center = center;
        this.direction = direction;
        this.edgeIntensity = edgeIntensity;
        this.edgeThickness = null;
        this.lightColor = null;
        this.lightReceptionMode = null;
        this.shape = shape;
        this.sweepIntensity = sweepIntensity;
        this.width = width;
    }

    /**
     * Creates options for `CreateLightSweepOptions` with positional values.
     */
    public CreateLightSweepOptions(Vector2 center, Double direction, Long shape, Double width, Double sweepIntensity, Double edgeIntensity, Double edgeThickness) {
        this.center = center;
        this.direction = direction;
        this.edgeIntensity = edgeIntensity;
        this.edgeThickness = edgeThickness;
        this.lightColor = null;
        this.lightReceptionMode = null;
        this.shape = shape;
        this.sweepIntensity = sweepIntensity;
        this.width = width;
    }

    /**
     * Creates options for `CreateLightSweepOptions` with positional values.
     */
    public CreateLightSweepOptions(Vector2 center, Double direction, Long shape, Double width, Double sweepIntensity, Double edgeIntensity, Double edgeThickness, Color4 lightColor) {
        this.center = center;
        this.direction = direction;
        this.edgeIntensity = edgeIntensity;
        this.edgeThickness = edgeThickness;
        this.lightColor = lightColor;
        this.lightReceptionMode = null;
        this.shape = shape;
        this.sweepIntensity = sweepIntensity;
        this.width = width;
    }

    /**
     * Creates options for `CreateLightSweepOptions` with positional values.
     */
    public CreateLightSweepOptions(Vector2 center, Double direction, Long shape, Double width, Double sweepIntensity, Double edgeIntensity, Double edgeThickness, Color4 lightColor, Long lightReceptionMode) {
        this.center = center;
        this.direction = direction;
        this.edgeIntensity = edgeIntensity;
        this.edgeThickness = edgeThickness;
        this.lightColor = lightColor;
        this.lightReceptionMode = lightReceptionMode;
        this.shape = shape;
        this.sweepIntensity = sweepIntensity;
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
     * Builder for {@link CreateLightSweepOptions}.
     */
    public static final class Builder {
        private Vector2 center;
        private Double direction;
        private Double edgeIntensity;
        private Double edgeThickness;
        private Color4 lightColor;
        private Long lightReceptionMode;
        private Long shape;
        private Double sweepIntensity;
        private Double width;

        /**
         * Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Direction.
         */
        public Builder direction(Double value) {
            this.direction = value;
            return this;
        }

        /**
         * Edge Intensity [range 0..500].
         */
        public Builder edgeIntensity(Double value) {
            this.edgeIntensity = value;
            return this;
        }

        /**
         * Edge Thickness [range 0..100].
         */
        public Builder edgeThickness(Double value) {
            this.edgeThickness = value;
            return this;
        }

        /**
         * Light Color.
         */
        public Builder lightColor(Color4 value) {
            this.lightColor = value;
            return this;
        }

        /**
         * Light Reception (0: Add, 1: Composite, 2: Cutout).
         */
        public Builder lightReceptionMode(Long value) {
            this.lightReceptionMode = value;
            return this;
        }

        /**
         * Shape (0: Linear, 1: Smooth, 2: Sharp).
         */
        public Builder shape(Long value) {
            this.shape = value;
            return this;
        }

        /**
         * Sweep Intensity [range 0..500].
         */
        public Builder sweepIntensity(Double value) {
            this.sweepIntensity = value;
            return this;
        }

        /**
         * Width [range 0..4000].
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
        public CreateLightSweepOptions build() {
            return new CreateLightSweepOptions(this);
        }
    }
}
