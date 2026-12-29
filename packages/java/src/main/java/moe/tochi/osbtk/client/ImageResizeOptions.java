package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request to resize an image (a missing side keeps the aspect ratio).
 */
public final class ImageResizeOptions {
    /**
     * The target height in pixels.
     */
    public final Integer height;
    /**
     * The output image path (its extension selects the format).
     */
    public final String output;
    /**
     * The input image path.
     */
    public final String path;
    /**
     * The target width in pixels.
     */
    public final Integer width;

    private ImageResizeOptions(Builder builder) {
        this.height = builder.height;
        this.output = builder.output;
        this.path = builder.path;
        this.width = builder.width;
    }

    /**
     * Creates options for `ImageResizeOptions` with positional values.
     */
    public ImageResizeOptions(String path, String output) {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(output, "output");
        this.height = null;
        this.output = output;
        this.path = path;
        this.width = null;
    }

    /**
     * Creates options for `ImageResizeOptions` with positional values.
     */
    public ImageResizeOptions(String path, String output, Integer width) {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(output, "output");
        this.height = null;
        this.output = output;
        this.path = path;
        this.width = width;
    }

    /**
     * Creates options for `ImageResizeOptions` with positional values.
     */
    public ImageResizeOptions(String path, String output, Integer width, Integer height) {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(output, "output");
        this.height = height;
        this.output = output;
        this.path = path;
        this.width = width;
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
     * Builder for {@link ImageResizeOptions}.
     */
    public static final class Builder {
        private Integer height;
        private String output;
        private String path;
        private Integer width;

        /**
         * The target height in pixels.
         */
        public Builder height(Integer value) {
            this.height = value;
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
         * The target width in pixels.
         */
        public Builder width(Integer value) {
            this.width = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ImageResizeOptions build() {
            java.util.Objects.requireNonNull(output, "output");
            java.util.Objects.requireNonNull(path, "path");
            return new ImageResizeOptions(this);
        }
    }
}
