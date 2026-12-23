package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Gaussian Blur (Legacy)` Obsolete effect.
 */
public final class CreateGaussianBlurLegacyOptions {
    /**
     * Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
     */
    public final Long blurDimensions;
    /**
     * Blurriness [range 0..1000].
     */
    public final Double blurriness;

    private CreateGaussianBlurLegacyOptions(Builder builder) {
        this.blurDimensions = builder.blurDimensions;
        this.blurriness = builder.blurriness;
    }

    /**
     * Creates options for `CreateGaussianBlurLegacyOptions` with positional values.
     */
    public CreateGaussianBlurLegacyOptions() {
        this.blurDimensions = null;
        this.blurriness = null;
    }

    /**
     * Creates options for `CreateGaussianBlurLegacyOptions` with positional values.
     */
    public CreateGaussianBlurLegacyOptions(Double blurriness) {
        this.blurDimensions = null;
        this.blurriness = blurriness;
    }

    /**
     * Creates options for `CreateGaussianBlurLegacyOptions` with positional values.
     */
    public CreateGaussianBlurLegacyOptions(Double blurriness, Long blurDimensions) {
        this.blurDimensions = blurDimensions;
        this.blurriness = blurriness;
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
     * Builder for {@link CreateGaussianBlurLegacyOptions}.
     */
    public static final class Builder {
        private Long blurDimensions;
        private Double blurriness;

        /**
         * Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
         */
        public Builder blurDimensions(Long value) {
            this.blurDimensions = value;
            return this;
        }

        /**
         * Blurriness [range 0..1000].
         */
        public Builder blurriness(Double value) {
            this.blurriness = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateGaussianBlurLegacyOptions build() {
            return new CreateGaussianBlurLegacyOptions(this);
        }
    }
}
