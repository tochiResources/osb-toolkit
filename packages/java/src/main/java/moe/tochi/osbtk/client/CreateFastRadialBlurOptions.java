package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Fast Radial Blur` Blur & Sharpen effect.
 */
public final class CreateFastRadialBlurOptions {
    /**
     * Amount [range 0..100].
     */
    public final Double amount;
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Zoom (0: Standard, 1: Brightest, 2: Darkest).
     */
    public final Long zoom;

    private CreateFastRadialBlurOptions(Builder builder) {
        this.amount = builder.amount;
        this.center = builder.center;
        this.zoom = builder.zoom;
    }

    /**
     * Creates options for `CreateFastRadialBlurOptions` with positional values.
     */
    public CreateFastRadialBlurOptions() {
        this.amount = null;
        this.center = null;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFastRadialBlurOptions` with positional values.
     */
    public CreateFastRadialBlurOptions(Vector2 center) {
        this.amount = null;
        this.center = center;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFastRadialBlurOptions` with positional values.
     */
    public CreateFastRadialBlurOptions(Vector2 center, Double amount) {
        this.amount = amount;
        this.center = center;
        this.zoom = null;
    }

    /**
     * Creates options for `CreateFastRadialBlurOptions` with positional values.
     */
    public CreateFastRadialBlurOptions(Vector2 center, Double amount, Long zoom) {
        this.amount = amount;
        this.center = center;
        this.zoom = zoom;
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
     * Builder for {@link CreateFastRadialBlurOptions}.
     */
    public static final class Builder {
        private Double amount;
        private Vector2 center;
        private Long zoom;

        /**
         * Amount [range 0..100].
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
         * Zoom (0: Standard, 1: Brightest, 2: Darkest).
         */
        public Builder zoom(Long value) {
            this.zoom = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateFastRadialBlurOptions build() {
            return new CreateFastRadialBlurOptions(this);
        }
    }
}
