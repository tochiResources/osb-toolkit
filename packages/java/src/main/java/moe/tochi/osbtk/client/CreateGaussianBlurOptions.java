package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Gaussian Blur` Blur & Sharpen effect.
 */
public final class CreateGaussianBlurOptions {
    /**
     * Blurriness [range 0..30000].
     */
    public final Double blurriness;
    /**
     * Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
     */
    public final Long dimensions;
    /**
     * Repeat Edge Pixels.
     */
    public final Boolean repeatEdge;

    private CreateGaussianBlurOptions(Builder builder) {
        this.blurriness = builder.blurriness;
        this.dimensions = builder.dimensions;
        this.repeatEdge = builder.repeatEdge;
    }

    /**
     * Creates options for `CreateGaussianBlurOptions` with positional values.
     */
    public CreateGaussianBlurOptions() {
        this.blurriness = null;
        this.dimensions = null;
        this.repeatEdge = null;
    }

    /**
     * Creates options for `CreateGaussianBlurOptions` with positional values.
     */
    public CreateGaussianBlurOptions(Double blurriness) {
        this.blurriness = blurriness;
        this.dimensions = null;
        this.repeatEdge = null;
    }

    /**
     * Creates options for `CreateGaussianBlurOptions` with positional values.
     */
    public CreateGaussianBlurOptions(Double blurriness, Long dimensions) {
        this.blurriness = blurriness;
        this.dimensions = dimensions;
        this.repeatEdge = null;
    }

    /**
     * Creates options for `CreateGaussianBlurOptions` with positional values.
     */
    public CreateGaussianBlurOptions(Double blurriness, Long dimensions, Boolean repeatEdge) {
        this.blurriness = blurriness;
        this.dimensions = dimensions;
        this.repeatEdge = repeatEdge;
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
     * Builder for {@link CreateGaussianBlurOptions}.
     */
    public static final class Builder {
        private Double blurriness;
        private Long dimensions;
        private Boolean repeatEdge;

        /**
         * Blurriness [range 0..30000].
         */
        public Builder blurriness(Double value) {
            this.blurriness = value;
            return this;
        }

        /**
         * Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
         */
        public Builder dimensions(Long value) {
            this.dimensions = value;
            return this;
        }

        /**
         * Repeat Edge Pixels.
         */
        public Builder repeatEdge(Boolean value) {
            this.repeatEdge = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateGaussianBlurOptions build() {
            return new CreateGaussianBlurOptions(this);
        }
    }
}
