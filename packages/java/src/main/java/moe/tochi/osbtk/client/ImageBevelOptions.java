package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ImageColor;
import java.util.List;
import java.util.Map;

/**
 * A request to bevel an image's alpha edges.
 */
public final class ImageBevelOptions {
    /**
     * The highlight colour (lit from the top-left).
     */
    public final ImageColor highlight;
    /**
     * The output image path (its extension selects the format).
     */
    public final String output;
    /**
     * The input image path.
     */
    public final String path;
    /**
     * The shadow colour (away from the light).
     */
    public final ImageColor shadow;
    /**
     * The bevel strength in `0..=255`.
     */
    public final Integer strength;

    private ImageBevelOptions(Builder builder) {
        this.highlight = builder.highlight;
        this.output = builder.output;
        this.path = builder.path;
        this.shadow = builder.shadow;
        this.strength = builder.strength;
    }

    /**
     * Creates options for `ImageBevelOptions` with positional values.
     */
    public ImageBevelOptions(String path, String output, Integer strength, ImageColor highlight, ImageColor shadow) {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(strength, "strength");
        java.util.Objects.requireNonNull(highlight, "highlight");
        java.util.Objects.requireNonNull(shadow, "shadow");
        this.highlight = highlight;
        this.output = output;
        this.path = path;
        this.shadow = shadow;
        this.strength = strength;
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
     * Builder for {@link ImageBevelOptions}.
     */
    public static final class Builder {
        private ImageColor highlight;
        private String output;
        private String path;
        private ImageColor shadow;
        private Integer strength;

        /**
         * The highlight colour (lit from the top-left).
         */
        public Builder highlight(ImageColor value) {
            this.highlight = value;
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
         * The shadow colour (away from the light).
         */
        public Builder shadow(ImageColor value) {
            this.shadow = value;
            return this;
        }

        /**
         * The bevel strength in `0..=255`.
         */
        public Builder strength(Integer value) {
            this.strength = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ImageBevelOptions build() {
            java.util.Objects.requireNonNull(highlight, "highlight");
            java.util.Objects.requireNonNull(output, "output");
            java.util.Objects.requireNonNull(path, "path");
            java.util.Objects.requireNonNull(shadow, "shadow");
            java.util.Objects.requireNonNull(strength, "strength");
            return new ImageBevelOptions(this);
        }
    }
}
