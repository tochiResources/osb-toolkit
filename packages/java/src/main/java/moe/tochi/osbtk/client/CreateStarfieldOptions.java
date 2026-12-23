package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Starfield` Simulation effect.
 */
public final class CreateStarfieldOptions {
    /**
     * Blend w. Original [range 0..100].
     */
    public final Double blendWithOriginal;
    /**
     * Grid Spacing [range 1..100].
     */
    public final Double gridSpacing;
    /**
     * Phase.
     */
    public final Double phase;
    /**
     * Scatter [range 0..1000].
     */
    public final Double scatter;
    /**
     * Shading [range -100..100].
     */
    public final Double shading;
    /**
     * Size [range 0..1000].
     */
    public final Double size;
    /**
     * Speed [range -10..10].
     */
    public final Double speed;

    private CreateStarfieldOptions(Builder builder) {
        this.blendWithOriginal = builder.blendWithOriginal;
        this.gridSpacing = builder.gridSpacing;
        this.phase = builder.phase;
        this.scatter = builder.scatter;
        this.shading = builder.shading;
        this.size = builder.size;
        this.speed = builder.speed;
    }

    /**
     * Creates options for `CreateStarfieldOptions` with positional values.
     */
    public CreateStarfieldOptions() {
        this.blendWithOriginal = null;
        this.gridSpacing = null;
        this.phase = null;
        this.scatter = null;
        this.shading = null;
        this.size = null;
        this.speed = null;
    }

    /**
     * Creates options for `CreateStarfieldOptions` with positional values.
     */
    public CreateStarfieldOptions(Double gridSpacing) {
        this.blendWithOriginal = null;
        this.gridSpacing = gridSpacing;
        this.phase = null;
        this.scatter = null;
        this.shading = null;
        this.size = null;
        this.speed = null;
    }

    /**
     * Creates options for `CreateStarfieldOptions` with positional values.
     */
    public CreateStarfieldOptions(Double gridSpacing, Double size) {
        this.blendWithOriginal = null;
        this.gridSpacing = gridSpacing;
        this.phase = null;
        this.scatter = null;
        this.shading = null;
        this.size = size;
        this.speed = null;
    }

    /**
     * Creates options for `CreateStarfieldOptions` with positional values.
     */
    public CreateStarfieldOptions(Double gridSpacing, Double size, Double shading) {
        this.blendWithOriginal = null;
        this.gridSpacing = gridSpacing;
        this.phase = null;
        this.scatter = null;
        this.shading = shading;
        this.size = size;
        this.speed = null;
    }

    /**
     * Creates options for `CreateStarfieldOptions` with positional values.
     */
    public CreateStarfieldOptions(Double gridSpacing, Double size, Double shading, Double scatter) {
        this.blendWithOriginal = null;
        this.gridSpacing = gridSpacing;
        this.phase = null;
        this.scatter = scatter;
        this.shading = shading;
        this.size = size;
        this.speed = null;
    }

    /**
     * Creates options for `CreateStarfieldOptions` with positional values.
     */
    public CreateStarfieldOptions(Double gridSpacing, Double size, Double shading, Double scatter, Double speed) {
        this.blendWithOriginal = null;
        this.gridSpacing = gridSpacing;
        this.phase = null;
        this.scatter = scatter;
        this.shading = shading;
        this.size = size;
        this.speed = speed;
    }

    /**
     * Creates options for `CreateStarfieldOptions` with positional values.
     */
    public CreateStarfieldOptions(Double gridSpacing, Double size, Double shading, Double scatter, Double speed, Double phase) {
        this.blendWithOriginal = null;
        this.gridSpacing = gridSpacing;
        this.phase = phase;
        this.scatter = scatter;
        this.shading = shading;
        this.size = size;
        this.speed = speed;
    }

    /**
     * Creates options for `CreateStarfieldOptions` with positional values.
     */
    public CreateStarfieldOptions(Double gridSpacing, Double size, Double shading, Double scatter, Double speed, Double phase, Double blendWithOriginal) {
        this.blendWithOriginal = blendWithOriginal;
        this.gridSpacing = gridSpacing;
        this.phase = phase;
        this.scatter = scatter;
        this.shading = shading;
        this.size = size;
        this.speed = speed;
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
     * Builder for {@link CreateStarfieldOptions}.
     */
    public static final class Builder {
        private Double blendWithOriginal;
        private Double gridSpacing;
        private Double phase;
        private Double scatter;
        private Double shading;
        private Double size;
        private Double speed;

        /**
         * Blend w. Original [range 0..100].
         */
        public Builder blendWithOriginal(Double value) {
            this.blendWithOriginal = value;
            return this;
        }

        /**
         * Grid Spacing [range 1..100].
         */
        public Builder gridSpacing(Double value) {
            this.gridSpacing = value;
            return this;
        }

        /**
         * Phase.
         */
        public Builder phase(Double value) {
            this.phase = value;
            return this;
        }

        /**
         * Scatter [range 0..1000].
         */
        public Builder scatter(Double value) {
            this.scatter = value;
            return this;
        }

        /**
         * Shading [range -100..100].
         */
        public Builder shading(Double value) {
            this.shading = value;
            return this;
        }

        /**
         * Size [range 0..1000].
         */
        public Builder size(Double value) {
            this.size = value;
            return this;
        }

        /**
         * Speed [range -10..10].
         */
        public Builder speed(Double value) {
            this.speed = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateStarfieldOptions build() {
            return new CreateStarfieldOptions(this);
        }
    }
}
