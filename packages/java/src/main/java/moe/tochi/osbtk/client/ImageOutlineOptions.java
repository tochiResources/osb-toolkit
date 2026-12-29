package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ImageColor;
import java.util.List;
import java.util.Map;

/**
 * A request to draw an outline behind an image.
 */
public final class ImageOutlineOptions {
    /**
     * The outline colour.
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
     * The outline width in pixels.
     */
    public final Integer width;

    private ImageOutlineOptions(Builder builder) {
        this.color = builder.color;
        this.output = builder.output;
        this.path = builder.path;
        this.width = builder.width;
    }

    /**
     * Creates options for `ImageOutlineOptions` with positional values.
     */
    public ImageOutlineOptions(String path, String output, Integer width, ImageColor color) {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(color, "color");
        this.color = color;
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
     * Builder for {@link ImageOutlineOptions}.
     */
    public static final class Builder {
        private ImageColor color;
        private String output;
        private String path;
        private Integer width;

        /**
         * The outline colour.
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
         * The outline width in pixels.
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
        public ImageOutlineOptions build() {
            java.util.Objects.requireNonNull(color, "color");
            java.util.Objects.requireNonNull(output, "output");
            java.util.Objects.requireNonNull(path, "path");
            java.util.Objects.requireNonNull(width, "width");
            return new ImageOutlineOptions(this);
        }
    }
}
