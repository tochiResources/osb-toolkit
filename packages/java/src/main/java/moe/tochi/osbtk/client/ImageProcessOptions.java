package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ImageOptions;
import java.util.List;
import java.util.Map;

/**
 * An image processing request: read `path`, apply `options`, write `output`.
 */
public final class ImageProcessOptions {
    /**
     * The processing options.
     */
    public final ImageOptions options;
    /**
     * The output file path (its extension selects the format).
     */
    public final String output;
    /**
     * The input file path.
     */
    public final String path;

    private ImageProcessOptions(Builder builder) {
        this.options = builder.options;
        this.output = builder.output;
        this.path = builder.path;
    }

    /**
     * Creates options for `ImageProcessOptions` with positional values.
     */
    public ImageProcessOptions(ImageOptions options, String output, String path) {
        java.util.Objects.requireNonNull(options, "options");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(path, "path");
        this.options = options;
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
     * Builder for {@link ImageProcessOptions}.
     */
    public static final class Builder {
        private ImageOptions options;
        private String output;
        private String path;

        /**
         * The processing options.
         */
        public Builder options(ImageOptions value) {
            this.options = value;
            return this;
        }

        /**
         * The output file path (its extension selects the format).
         */
        public Builder output(String value) {
            this.output = value;
            return this;
        }

        /**
         * The input file path.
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
        public ImageProcessOptions build() {
            java.util.Objects.requireNonNull(options, "options");
            java.util.Objects.requireNonNull(output, "output");
            java.util.Objects.requireNonNull(path, "path");
            return new ImageProcessOptions(this);
        }
    }
}
