package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ImageColor;
import java.util.List;
import java.util.Map;

/**
 * A request to create a glow effect.
 */
public final class ImageGlowCreateOptions {
    /**
     * The glow colour.
     */
    public final ImageColor color;
    /**
     * The Gaussian blur radius.
     */
    public final Integer radius;

    private ImageGlowCreateOptions(Builder builder) {
        this.color = builder.color;
        this.radius = builder.radius;
    }

    /**
     * Creates options for `ImageGlowCreateOptions` with positional values.
     */
    public ImageGlowCreateOptions(Integer radius, ImageColor color) {
        java.util.Objects.requireNonNull(radius, "radius");
        java.util.Objects.requireNonNull(color, "color");
        this.color = color;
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
     * Builder for {@link ImageGlowCreateOptions}.
     */
    public static final class Builder {
        private ImageColor color;
        private Integer radius;

        /**
         * The glow colour.
         */
        public Builder color(ImageColor value) {
            this.color = value;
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
        public ImageGlowCreateOptions build() {
            java.util.Objects.requireNonNull(color, "color");
            java.util.Objects.requireNonNull(radius, "radius");
            return new ImageGlowCreateOptions(this);
        }
    }
}
