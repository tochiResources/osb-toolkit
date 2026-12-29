package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Detail-preserving Upscale` Distort effect.
 */
public final class CreateDetailPreservingUpscaleOptions {
    /**
     * Alpha (0: Bilinear, 1: Bicubic).
     */
    public final Long alpha;
    /**
     * Detail [range 0..100].
     */
    public final Double detail;
    /**
     * Reduce Noise [range 0..100].
     */
    public final Double reduceNoise;
    /**
     * Scale [range 100..1000].
     */
    public final Double scale;

    private CreateDetailPreservingUpscaleOptions(Builder builder) {
        this.alpha = builder.alpha;
        this.detail = builder.detail;
        this.reduceNoise = builder.reduceNoise;
        this.scale = builder.scale;
    }

    /**
     * Creates options for `CreateDetailPreservingUpscaleOptions` with positional values.
     */
    public CreateDetailPreservingUpscaleOptions() {
        this.alpha = null;
        this.detail = null;
        this.reduceNoise = null;
        this.scale = null;
    }

    /**
     * Creates options for `CreateDetailPreservingUpscaleOptions` with positional values.
     */
    public CreateDetailPreservingUpscaleOptions(Double scale) {
        this.alpha = null;
        this.detail = null;
        this.reduceNoise = null;
        this.scale = scale;
    }

    /**
     * Creates options for `CreateDetailPreservingUpscaleOptions` with positional values.
     */
    public CreateDetailPreservingUpscaleOptions(Double scale, Double reduceNoise) {
        this.alpha = null;
        this.detail = null;
        this.reduceNoise = reduceNoise;
        this.scale = scale;
    }

    /**
     * Creates options for `CreateDetailPreservingUpscaleOptions` with positional values.
     */
    public CreateDetailPreservingUpscaleOptions(Double scale, Double reduceNoise, Double detail) {
        this.alpha = null;
        this.detail = detail;
        this.reduceNoise = reduceNoise;
        this.scale = scale;
    }

    /**
     * Creates options for `CreateDetailPreservingUpscaleOptions` with positional values.
     */
    public CreateDetailPreservingUpscaleOptions(Double scale, Double reduceNoise, Double detail, Long alpha) {
        this.alpha = alpha;
        this.detail = detail;
        this.reduceNoise = reduceNoise;
        this.scale = scale;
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
     * Builder for {@link CreateDetailPreservingUpscaleOptions}.
     */
    public static final class Builder {
        private Long alpha;
        private Double detail;
        private Double reduceNoise;
        private Double scale;

        /**
         * Alpha (0: Bilinear, 1: Bicubic).
         */
        public Builder alpha(Long value) {
            this.alpha = value;
            return this;
        }

        /**
         * Detail [range 0..100].
         */
        public Builder detail(Double value) {
            this.detail = value;
            return this;
        }

        /**
         * Reduce Noise [range 0..100].
         */
        public Builder reduceNoise(Double value) {
            this.reduceNoise = value;
            return this;
        }

        /**
         * Scale [range 100..1000].
         */
        public Builder scale(Double value) {
            this.scale = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateDetailPreservingUpscaleOptions build() {
            return new CreateDetailPreservingUpscaleOptions(this);
        }
    }
}
