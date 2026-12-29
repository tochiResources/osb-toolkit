package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ImageColor;
import java.util.List;
import java.util.Map;

/**
 * A request to draw a glow behind an image.
 */
public final class ImageGlowOptions {
    /**
     * The glow colour.
     */
    public final ImageColor color;
    /**
     * The output image path (its extension selects the format).
     */
    public final String output;
    /**
     * The input image path.
     */
    public final String path;
    /**
     * The Gaussian blur radius.
     */
    public final Integer radius;

    private ImageGlowOptions(Builder builder) {
        this.color = builder.color;
        this.output = builder.output;
        this.path = builder.path;
        this.radius = builder.radius;
    }

    /**
     * Creates options for `ImageGlowOptions` with positional values.
     */
    public ImageGlowOptions(String path, String output, Integer radius, ImageColor color) {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(radius, "radius");
        java.util.Objects.requireNonNull(color, "color");
        this.color = color;
        this.output = output;
        this.path = path;
        this.radius = radius;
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
     * Builder for {@link ImageGlowOptions}.
     */
    public static final class Builder {
        private ImageColor color;
        private String output;
        private String path;
        private Integer radius;

        /**
         * The glow colour.
         */
        public Builder color(ImageColor value) {
            this.color = value;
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
         * The Gaussian blur radius.
         */
        public Builder radius(Integer value) {
            this.radius = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ImageGlowOptions build() {
            java.util.Objects.requireNonNull(color, "color");
            java.util.Objects.requireNonNull(output, "output");
            java.util.Objects.requireNonNull(path, "path");
            java.util.Objects.requireNonNull(radius, "radius");
            return new ImageGlowOptions(this);
        }
    }
}
