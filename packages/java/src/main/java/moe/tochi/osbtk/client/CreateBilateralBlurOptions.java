package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Bilateral Blur` Blur & Sharpen effect.
 */
public final class CreateBilateralBlurOptions {
    /**
     * Colorize.
     */
    public final Boolean colorize;
    /**
     * Radius [range 0..200].
     */
    public final Double radius;
    /**
     * Threshold [range 0..100].
     */
    public final Double threshold;

    private CreateBilateralBlurOptions(Builder builder) {
        this.colorize = builder.colorize;
        this.radius = builder.radius;
        this.threshold = builder.threshold;
    }

    /**
     * Creates options for `CreateBilateralBlurOptions` with positional values.
     */
    public CreateBilateralBlurOptions() {
        this.colorize = null;
        this.radius = null;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateBilateralBlurOptions` with positional values.
     */
    public CreateBilateralBlurOptions(Double radius) {
        this.colorize = null;
        this.radius = radius;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateBilateralBlurOptions` with positional values.
     */
    public CreateBilateralBlurOptions(Double radius, Double threshold) {
        this.colorize = null;
        this.radius = radius;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateBilateralBlurOptions` with positional values.
     */
    public CreateBilateralBlurOptions(Double radius, Double threshold, Boolean colorize) {
        this.colorize = colorize;
        this.radius = radius;
        this.threshold = threshold;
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
     * Builder for {@link CreateBilateralBlurOptions}.
     */
    public static final class Builder {
        private Boolean colorize;
        private Double radius;
        private Double threshold;

        /**
         * Colorize.
         */
        public Builder colorize(Boolean value) {
            this.colorize = value;
            return this;
        }

        /**
         * Radius [range 0..200].
         */
        public Builder radius(Double value) {
            this.radius = value;
            return this;
        }

        /**
         * Threshold [range 0..100].
         */
        public Builder threshold(Double value) {
            this.threshold = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateBilateralBlurOptions build() {
            return new CreateBilateralBlurOptions(this);
        }
    }
}
