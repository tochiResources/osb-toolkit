package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Radial Blur` Blur & Sharpen effect.
 */
public final class CreateRadialBlurOptions {
    /**
     * Amount [range 0..1000].
     */
    public final Double amount;
    /**
     * Antialiasing (Best Quality) (0: Low, 1: High).
     */
    public final Long antialiasing;
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Random Seed [range 0..100000].
     */
    public final Double randomSeed;
    /**
     * Type (0: Spin, 1: Zoom).
     */
    public final Long type;

    private CreateRadialBlurOptions(Builder builder) {
        this.amount = builder.amount;
        this.antialiasing = builder.antialiasing;
        this.center = builder.center;
        this.randomSeed = builder.randomSeed;
        this.type = builder.type;
    }

    /**
     * Creates options for `CreateRadialBlurOptions` with positional values.
     */
    public CreateRadialBlurOptions() {
        this.amount = null;
        this.antialiasing = null;
        this.center = null;
        this.randomSeed = null;
        this.type = null;
    }

    /**
     * Creates options for `CreateRadialBlurOptions` with positional values.
     */
    public CreateRadialBlurOptions(Double amount) {
        this.amount = amount;
        this.antialiasing = null;
        this.center = null;
        this.randomSeed = null;
        this.type = null;
    }

    /**
     * Creates options for `CreateRadialBlurOptions` with positional values.
     */
    public CreateRadialBlurOptions(Double amount, Vector2 center) {
        this.amount = amount;
        this.antialiasing = null;
        this.center = center;
        this.randomSeed = null;
        this.type = null;
    }

    /**
     * Creates options for `CreateRadialBlurOptions` with positional values.
     */
    public CreateRadialBlurOptions(Double amount, Vector2 center, Long type) {
        this.amount = amount;
        this.antialiasing = null;
        this.center = center;
        this.randomSeed = null;
        this.type = type;
    }

    /**
     * Creates options for `CreateRadialBlurOptions` with positional values.
     */
    public CreateRadialBlurOptions(Double amount, Vector2 center, Long type, Long antialiasing) {
        this.amount = amount;
        this.antialiasing = antialiasing;
        this.center = center;
        this.randomSeed = null;
        this.type = type;
    }

    /**
     * Creates options for `CreateRadialBlurOptions` with positional values.
     */
    public CreateRadialBlurOptions(Double amount, Vector2 center, Long type, Long antialiasing, Double randomSeed) {
        this.amount = amount;
        this.antialiasing = antialiasing;
        this.center = center;
        this.randomSeed = randomSeed;
        this.type = type;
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
     * Builder for {@link CreateRadialBlurOptions}.
     */
    public static final class Builder {
        private Double amount;
        private Long antialiasing;
        private Vector2 center;
        private Double randomSeed;
        private Long type;

        /**
         * Amount [range 0..1000].
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * Antialiasing (Best Quality) (0: Low, 1: High).
         */
        public Builder antialiasing(Long value) {
            this.antialiasing = value;
            return this;
        }

        /**
         * Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Random Seed [range 0..100000].
         */
        public Builder randomSeed(Double value) {
            this.randomSeed = value;
            return this;
        }

        /**
         * Type (0: Spin, 1: Zoom).
         */
        public Builder type(Long value) {
            this.type = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateRadialBlurOptions build() {
            return new CreateRadialBlurOptions(this);
        }
    }
}
