package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ImageColor;
import java.util.List;
import java.util.Map;

/**
 * A request to draw a drop shadow behind an image.
 */
public final class ImageDropShadowOptions {
    /**
     * The Gaussian blur radius.
     */
    public final Integer blur;
    /**
     * The shadow colour.
     */
    public final ImageColor color;
    /**
     * The horizontal offset in pixels.
     */
    public final Integer offsetX;
    /**
     * The vertical offset in pixels.
     */
    public final Integer offsetY;
    /**
     * The output image path (its extension selects the format).
     */
    public final String output;
    /**
     * The input image path.
     */
    public final String path;

    private ImageDropShadowOptions(Builder builder) {
        this.blur = builder.blur;
        this.color = builder.color;
        this.offsetX = builder.offsetX;
        this.offsetY = builder.offsetY;
        this.output = builder.output;
        this.path = builder.path;
    }

    /**
     * Creates options for `ImageDropShadowOptions` with positional values.
     */
    public ImageDropShadowOptions(String path, String output, Integer offsetX, Integer offsetY, Integer blur, ImageColor color) {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(offsetX, "offsetX");
        java.util.Objects.requireNonNull(offsetY, "offsetY");
        java.util.Objects.requireNonNull(blur, "blur");
        java.util.Objects.requireNonNull(color, "color");
        this.blur = blur;
        this.color = color;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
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
     * Builder for {@link ImageDropShadowOptions}.
     */
    public static final class Builder {
        private Integer blur;
        private ImageColor color;
        private Integer offsetX;
        private Integer offsetY;
        private String output;
        private String path;

        /**
         * The Gaussian blur radius.
         */
        public Builder blur(Integer value) {
            this.blur = value;
            return this;
        }

        /**
         * The shadow colour.
         */
        public Builder color(ImageColor value) {
            this.color = value;
            return this;
        }

        /**
         * The horizontal offset in pixels.
         */
        public Builder offsetX(Integer value) {
            this.offsetX = value;
            return this;
        }

        /**
         * The vertical offset in pixels.
         */
        public Builder offsetY(Integer value) {
            this.offsetY = value;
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
        public ImageDropShadowOptions build() {
            java.util.Objects.requireNonNull(blur, "blur");
            java.util.Objects.requireNonNull(color, "color");
            java.util.Objects.requireNonNull(offsetX, "offsetX");
            java.util.Objects.requireNonNull(offsetY, "offsetY");
            java.util.Objects.requireNonNull(output, "output");
            java.util.Objects.requireNonNull(path, "path");
            return new ImageDropShadowOptions(this);
        }
    }
}
