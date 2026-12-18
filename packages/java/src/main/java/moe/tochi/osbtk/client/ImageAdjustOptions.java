package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request to apply one scalar adjustment to an image.
 */
public final class ImageAdjustOptions {
    /**
     * The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
     */
    public final Double amount;
    /**
     * The output image path (its extension selects the format).
     */
    public final String output;
    /**
     * The input image path.
     */
    public final String path;

    private ImageAdjustOptions(Builder builder) {
        this.amount = builder.amount;
        this.output = builder.output;
        this.path = builder.path;
    }

    /**
     * Creates options for `ImageAdjustOptions` with positional values.
     */
    public ImageAdjustOptions(String path, String output, Double amount) {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(amount, "amount");
        this.amount = amount;
        this.output = output;
        this.path = path;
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
     * Builder for {@link ImageAdjustOptions}.
     */
    public static final class Builder {
        private Double amount;
        private String output;
        private String path;

        /**
         * The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * The output image path (its extension selects the format).
         */
        public Builder output(String value) {
            this.output = value;
            return this;
        }

        /**
         * The input image path.
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ImageAdjustOptions build() {
            java.util.Objects.requireNonNull(amount, "amount");
            java.util.Objects.requireNonNull(output, "output");
            java.util.Objects.requireNonNull(path, "path");
            return new ImageAdjustOptions(this);
        }
    }
}
