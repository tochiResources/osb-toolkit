package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ImageColor;
import java.util.List;
import java.util.Map;

/**
 * A request to create an outline effect.
 */
public final class ImageOutlineCreateOptions {
    /**
     * The outline colour.
     */
    public final ImageColor color;
    /**
     * The outline width in pixels.
     */
    public final Integer width;

    private ImageOutlineCreateOptions(Builder builder) {
        this.color = builder.color;
        this.width = builder.width;
    }

    /**
     * Creates options for `ImageOutlineCreateOptions` with positional values.
     */
    public ImageOutlineCreateOptions(Integer width, ImageColor color) {
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(color, "color");
        this.color = color;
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
     * Builder for {@link ImageOutlineCreateOptions}.
     */
    public static final class Builder {
        private ImageColor color;
        private Integer width;

        /**
         * The outline colour.
         */
        public Builder color(ImageColor value) {
            this.color = value;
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
        public ImageOutlineCreateOptions build() {
            java.util.Objects.requireNonNull(color, "color");
            java.util.Objects.requireNonNull(width, "width");
            return new ImageOutlineCreateOptions(this);
        }
    }
}
