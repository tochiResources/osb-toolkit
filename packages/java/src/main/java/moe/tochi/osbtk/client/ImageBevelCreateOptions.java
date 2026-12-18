package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ImageColor;
import java.util.List;
import java.util.Map;

/**
 * A request to create a bevel effect.
 */
public final class ImageBevelCreateOptions {
    /**
     * The highlight colour (lit from the top-left).
     */
    public final ImageColor highlight;
    /**
     * The shadow colour (away from the light).
     */
    public final ImageColor shadow;
    /**
     * The bevel strength in `0..=255`.
     */
    public final Integer strength;

    private ImageBevelCreateOptions(Builder builder) {
        this.highlight = builder.highlight;
        this.shadow = builder.shadow;
        this.strength = builder.strength;
    }

    /**
     * Creates options for `ImageBevelCreateOptions` with positional values.
     */
    public ImageBevelCreateOptions(Integer strength, ImageColor highlight, ImageColor shadow) {
        java.util.Objects.requireNonNull(strength, "strength");
        java.util.Objects.requireNonNull(highlight, "highlight");
        java.util.Objects.requireNonNull(shadow, "shadow");
        this.highlight = highlight;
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
     * Builder for {@link ImageBevelCreateOptions}.
     */
    public static final class Builder {
        private ImageColor highlight;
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
        public ImageBevelCreateOptions build() {
            java.util.Objects.requireNonNull(highlight, "highlight");
            java.util.Objects.requireNonNull(shadow, "shadow");
            java.util.Objects.requireNonNull(strength, "strength");
            return new ImageBevelCreateOptions(this);
        }
    }
}
