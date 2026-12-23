package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Unsharp Mask` Blur & Sharpen effect.
 */
public final class CreateUnsharpMaskOptions {
    /**
     * Amount [range 0..500].
     */
    public final Double amount;
    /**
     * Radius [range 0.1..500].
     */
    public final Double radius;
    /**
     * Threshold [range 0..255].
     */
    public final Double threshold;

    private CreateUnsharpMaskOptions(Builder builder) {
        this.amount = builder.amount;
        this.radius = builder.radius;
        this.threshold = builder.threshold;
    }

    /**
     * Creates options for `CreateUnsharpMaskOptions` with positional values.
     */
    public CreateUnsharpMaskOptions() {
        this.amount = null;
        this.radius = null;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateUnsharpMaskOptions` with positional values.
     */
    public CreateUnsharpMaskOptions(Double amount) {
        this.amount = amount;
        this.radius = null;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateUnsharpMaskOptions` with positional values.
     */
    public CreateUnsharpMaskOptions(Double amount, Double radius) {
        this.amount = amount;
        this.radius = radius;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateUnsharpMaskOptions` with positional values.
     */
    public CreateUnsharpMaskOptions(Double amount, Double radius, Double threshold) {
        this.amount = amount;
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
     * Builder for {@link CreateUnsharpMaskOptions}.
     */
    public static final class Builder {
        private Double amount;
        private Double radius;
        private Double threshold;

        /**
         * Amount [range 0..500].
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * Radius [range 0.1..500].
         */
        public Builder radius(Double value) {
            this.radius = value;
            return this;
        }

        /**
         * Threshold [range 0..255].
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
        public CreateUnsharpMaskOptions build() {
            return new CreateUnsharpMaskOptions(this);
        }
    }
}
