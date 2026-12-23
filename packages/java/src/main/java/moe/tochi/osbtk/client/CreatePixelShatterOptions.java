package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Pixel Shatter` Simulation effect.
 */
public final class CreatePixelShatterOptions {
    /**
     * Direction Randomness [range 0..100].
     */
    public final Double directionRandomness;
    /**
     * Enable Depth Sort.
     */
    public final Boolean enableDepthSort;
    /**
     * Force [range -1000..1000].
     */
    public final Double force;
    /**
     * Force Center.
     */
    public final Vector2 forceCenter;
    /**
     * Gravity [range -20..20].
     */
    public final Double gravity;
    /**
     * Grid Spacing [range 1..500].
     */
    public final Double gridSpacing;
    /**
     * Object (0: Polygon, 1: Textured Polygon, 2: Square, 3: Textured Square).
     */
    public final Long object;
    /**
     * Speed Randomness [range 0..100].
     */
    public final Double speedRandomness;
    /**
     * Spinning.
     */
    public final Double spinning;
    /**
     * Start Time (sec) [range -1000..1000].
     */
    public final Double startTime;

    private CreatePixelShatterOptions(Builder builder) {
        this.directionRandomness = builder.directionRandomness;
        this.enableDepthSort = builder.enableDepthSort;
        this.force = builder.force;
        this.forceCenter = builder.forceCenter;
        this.gravity = builder.gravity;
        this.gridSpacing = builder.gridSpacing;
        this.object = builder.object;
        this.speedRandomness = builder.speedRandomness;
        this.spinning = builder.spinning;
        this.startTime = builder.startTime;
    }

    /**
     * Creates options for `CreatePixelShatterOptions` with positional values.
     */
    public CreatePixelShatterOptions() {
        this.directionRandomness = null;
        this.enableDepthSort = null;
        this.force = null;
        this.forceCenter = null;
        this.gravity = null;
        this.gridSpacing = null;
        this.object = null;
        this.speedRandomness = null;
        this.spinning = null;
        this.startTime = null;
    }

    /**
     * Creates options for `CreatePixelShatterOptions` with positional values.
     */
    public CreatePixelShatterOptions(Double force) {
        this.directionRandomness = null;
        this.enableDepthSort = null;
        this.force = force;
        this.forceCenter = null;
        this.gravity = null;
        this.gridSpacing = null;
        this.object = null;
        this.speedRandomness = null;
        this.spinning = null;
        this.startTime = null;
    }

    /**
     * Creates options for `CreatePixelShatterOptions` with positional values.
     */
    public CreatePixelShatterOptions(Double force, Double gravity) {
        this.directionRandomness = null;
        this.enableDepthSort = null;
        this.force = force;
        this.forceCenter = null;
        this.gravity = gravity;
        this.gridSpacing = null;
        this.object = null;
        this.speedRandomness = null;
        this.spinning = null;
        this.startTime = null;
    }

    /**
     * Creates options for `CreatePixelShatterOptions` with positional values.
     */
    public CreatePixelShatterOptions(Double force, Double gravity, Double spinning) {
        this.directionRandomness = null;
        this.enableDepthSort = null;
        this.force = force;
        this.forceCenter = null;
        this.gravity = gravity;
        this.gridSpacing = null;
        this.object = null;
        this.speedRandomness = null;
        this.spinning = spinning;
        this.startTime = null;
    }

    /**
     * Creates options for `CreatePixelShatterOptions` with positional values.
     */
    public CreatePixelShatterOptions(Double force, Double gravity, Double spinning, Vector2 forceCenter) {
        this.directionRandomness = null;
        this.enableDepthSort = null;
        this.force = force;
        this.forceCenter = forceCenter;
        this.gravity = gravity;
        this.gridSpacing = null;
        this.object = null;
        this.speedRandomness = null;
        this.spinning = spinning;
        this.startTime = null;
    }

    /**
     * Creates options for `CreatePixelShatterOptions` with positional values.
     */
    public CreatePixelShatterOptions(Double force, Double gravity, Double spinning, Vector2 forceCenter, Double directionRandomness) {
        this.directionRandomness = directionRandomness;
        this.enableDepthSort = null;
        this.force = force;
        this.forceCenter = forceCenter;
        this.gravity = gravity;
        this.gridSpacing = null;
        this.object = null;
        this.speedRandomness = null;
        this.spinning = spinning;
        this.startTime = null;
    }

    /**
     * Creates options for `CreatePixelShatterOptions` with positional values.
     */
    public CreatePixelShatterOptions(Double force, Double gravity, Double spinning, Vector2 forceCenter, Double directionRandomness, Double speedRandomness) {
        this.directionRandomness = directionRandomness;
        this.enableDepthSort = null;
        this.force = force;
        this.forceCenter = forceCenter;
        this.gravity = gravity;
        this.gridSpacing = null;
        this.object = null;
        this.speedRandomness = speedRandomness;
        this.spinning = spinning;
        this.startTime = null;
    }

    /**
     * Creates options for `CreatePixelShatterOptions` with positional values.
     */
    public CreatePixelShatterOptions(Double force, Double gravity, Double spinning, Vector2 forceCenter, Double directionRandomness, Double speedRandomness, Double gridSpacing) {
        this.directionRandomness = directionRandomness;
        this.enableDepthSort = null;
        this.force = force;
        this.forceCenter = forceCenter;
        this.gravity = gravity;
        this.gridSpacing = gridSpacing;
        this.object = null;
        this.speedRandomness = speedRandomness;
        this.spinning = spinning;
        this.startTime = null;
    }

    /**
     * Creates options for `CreatePixelShatterOptions` with positional values.
     */
    public CreatePixelShatterOptions(Double force, Double gravity, Double spinning, Vector2 forceCenter, Double directionRandomness, Double speedRandomness, Double gridSpacing, Long object) {
        this.directionRandomness = directionRandomness;
        this.enableDepthSort = null;
        this.force = force;
        this.forceCenter = forceCenter;
        this.gravity = gravity;
        this.gridSpacing = gridSpacing;
        this.object = object;
        this.speedRandomness = speedRandomness;
        this.spinning = spinning;
        this.startTime = null;
    }

    /**
     * Creates options for `CreatePixelShatterOptions` with positional values.
     */
    public CreatePixelShatterOptions(Double force, Double gravity, Double spinning, Vector2 forceCenter, Double directionRandomness, Double speedRandomness, Double gridSpacing, Long object, Boolean enableDepthSort) {
        this.directionRandomness = directionRandomness;
        this.enableDepthSort = enableDepthSort;
        this.force = force;
        this.forceCenter = forceCenter;
        this.gravity = gravity;
        this.gridSpacing = gridSpacing;
        this.object = object;
        this.speedRandomness = speedRandomness;
        this.spinning = spinning;
        this.startTime = null;
    }

    /**
     * Creates options for `CreatePixelShatterOptions` with positional values.
     */
    public CreatePixelShatterOptions(Double force, Double gravity, Double spinning, Vector2 forceCenter, Double directionRandomness, Double speedRandomness, Double gridSpacing, Long object, Boolean enableDepthSort, Double startTime) {
        this.directionRandomness = directionRandomness;
        this.enableDepthSort = enableDepthSort;
        this.force = force;
        this.forceCenter = forceCenter;
        this.gravity = gravity;
        this.gridSpacing = gridSpacing;
        this.object = object;
        this.speedRandomness = speedRandomness;
        this.spinning = spinning;
        this.startTime = startTime;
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
     * Builder for {@link CreatePixelShatterOptions}.
     */
    public static final class Builder {
        private Double directionRandomness;
        private Boolean enableDepthSort;
        private Double force;
        private Vector2 forceCenter;
        private Double gravity;
        private Double gridSpacing;
        private Long object;
        private Double speedRandomness;
        private Double spinning;
        private Double startTime;

        /**
         * Direction Randomness [range 0..100].
         */
        public Builder directionRandomness(Double value) {
            this.directionRandomness = value;
            return this;
        }

        /**
         * Enable Depth Sort.
         */
        public Builder enableDepthSort(Boolean value) {
            this.enableDepthSort = value;
            return this;
        }

        /**
         * Force [range -1000..1000].
         */
        public Builder force(Double value) {
            this.force = value;
            return this;
        }

        /**
         * Force Center.
         */
        public Builder forceCenter(Vector2 value) {
            this.forceCenter = value;
            return this;
        }

        /**
         * Gravity [range -20..20].
         */
        public Builder gravity(Double value) {
            this.gravity = value;
            return this;
        }

        /**
         * Grid Spacing [range 1..500].
         */
        public Builder gridSpacing(Double value) {
            this.gridSpacing = value;
            return this;
        }

        /**
         * Object (0: Polygon, 1: Textured Polygon, 2: Square, 3: Textured Square).
         */
        public Builder object(Long value) {
            this.object = value;
            return this;
        }

        /**
         * Speed Randomness [range 0..100].
         */
        public Builder speedRandomness(Double value) {
            this.speedRandomness = value;
            return this;
        }

        /**
         * Spinning.
         */
        public Builder spinning(Double value) {
            this.spinning = value;
            return this;
        }

        /**
         * Start Time (sec) [range -1000..1000].
         */
        public Builder startTime(Double value) {
            this.startTime = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreatePixelShatterOptions build() {
            return new CreatePixelShatterOptions(this);
        }
    }
}
