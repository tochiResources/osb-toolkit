package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Variable Radial Blur` Blur & Sharpen effect.
 */
public final class CreateVariableRadialBlurOptions {
    /**
     * Amount [range -100..100].
     */
    public final Double amount;
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Quality [range 1..100].
     */
    public final Double quality;
    /**
     * Type (0: Straight Zoom, 1: Fading Zoom, 2: Centered, 3: Rotate, 4: Rotate Fading).
     */
    public final Long type;

    private CreateVariableRadialBlurOptions(Builder builder) {
        this.amount = builder.amount;
        this.center = builder.center;
        this.quality = builder.quality;
        this.type = builder.type;
    }

    /**
     * Creates options for `CreateVariableRadialBlurOptions` with positional values.
     */
    public CreateVariableRadialBlurOptions() {
        this.amount = null;
        this.center = null;
        this.quality = null;
        this.type = null;
    }

    /**
     * Creates options for `CreateVariableRadialBlurOptions` with positional values.
     */
    public CreateVariableRadialBlurOptions(Long type) {
        this.amount = null;
        this.center = null;
        this.quality = null;
        this.type = type;
    }

    /**
     * Creates options for `CreateVariableRadialBlurOptions` with positional values.
     */
    public CreateVariableRadialBlurOptions(Long type, Double amount) {
        this.amount = amount;
        this.center = null;
        this.quality = null;
        this.type = type;
    }

    /**
     * Creates options for `CreateVariableRadialBlurOptions` with positional values.
     */
    public CreateVariableRadialBlurOptions(Long type, Double amount, Double quality) {
        this.amount = amount;
        this.center = null;
        this.quality = quality;
        this.type = type;
    }

    /**
     * Creates options for `CreateVariableRadialBlurOptions` with positional values.
     */
    public CreateVariableRadialBlurOptions(Long type, Double amount, Double quality, Vector2 center) {
        this.amount = amount;
        this.center = center;
        this.quality = quality;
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
     * Builder for {@link CreateVariableRadialBlurOptions}.
     */
    public static final class Builder {
        private Double amount;
        private Vector2 center;
        private Double quality;
        private Long type;

        /**
         * Amount [range -100..100].
         */
        public Builder amount(Double value) {
            this.amount = value;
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
         * Quality [range 1..100].
         */
        public Builder quality(Double value) {
            this.quality = value;
            return this;
        }

        /**
         * Type (0: Straight Zoom, 1: Fading Zoom, 2: Centered, 3: Rotate, 4: Rotate Fading).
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
        public CreateVariableRadialBlurOptions build() {
            return new CreateVariableRadialBlurOptions(this);
        }
    }
}
