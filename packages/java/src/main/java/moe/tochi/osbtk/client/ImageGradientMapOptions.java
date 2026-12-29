package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ImageColor;
import java.util.List;
import java.util.Map;

/**
 * A request to remap an image's luminance between two colors.
 */
public final class ImageGradientMapOptions {
    /**
     * The colour mapped to black.
     */
    public final ImageColor black;
    /**
     * The output image path (its extension selects the format).
     */
    public final String output;
    /**
     * The input image path.
     */
    public final String path;
    /**
     * The colour mapped to white.
     */
    public final ImageColor white;

    private ImageGradientMapOptions(Builder builder) {
        this.black = builder.black;
        this.output = builder.output;
        this.path = builder.path;
        this.white = builder.white;
    }

    /**
     * Creates options for `ImageGradientMapOptions` with positional values.
     */
    public ImageGradientMapOptions(String path, String output, ImageColor black, ImageColor white) {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(black, "black");
        java.util.Objects.requireNonNull(white, "white");
        this.black = black;
        this.output = output;
        this.path = path;
        this.white = white;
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
     * Builder for {@link ImageGradientMapOptions}.
     */
    public static final class Builder {
        private ImageColor black;
        private String output;
        private String path;
        private ImageColor white;

        /**
         * The colour mapped to black.
         */
        public Builder black(ImageColor value) {
            this.black = value;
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
         * The colour mapped to white.
         */
        public Builder white(ImageColor value) {
            this.white = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ImageGradientMapOptions build() {
            java.util.Objects.requireNonNull(black, "black");
            java.util.Objects.requireNonNull(output, "output");
            java.util.Objects.requireNonNull(path, "path");
            java.util.Objects.requireNonNull(white, "white");
            return new ImageGradientMapOptions(this);
        }
    }
}
