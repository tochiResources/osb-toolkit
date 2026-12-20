package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ImageColor;
import java.util.List;
import java.util.Map;

/**
 * A request to create a drop-shadow effect.
 */
public final class ImageDropShadowCreateOptions {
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

    private ImageDropShadowCreateOptions(Builder builder) {
        this.blur = builder.blur;
        this.color = builder.color;
        this.offsetX = builder.offsetX;
        this.offsetY = builder.offsetY;
    }

    /**
     * Creates options for `ImageDropShadowCreateOptions` with positional values.
     */
    public ImageDropShadowCreateOptions(Integer offsetX, Integer offsetY, Integer blur, ImageColor color) {
        java.util.Objects.requireNonNull(offsetX, "offsetX");
        java.util.Objects.requireNonNull(offsetY, "offsetY");
        java.util.Objects.requireNonNull(blur, "blur");
        java.util.Objects.requireNonNull(color, "color");
        this.blur = blur;
        this.color = color;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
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
     * Builder for {@link ImageDropShadowCreateOptions}.
     */
    public static final class Builder {
        private Integer blur;
        private ImageColor color;
        private Integer offsetX;
        private Integer offsetY;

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
         * Builds the options.
         *
         * @return the built options
         */
        public ImageDropShadowCreateOptions build() {
            java.util.Objects.requireNonNull(blur, "blur");
            java.util.Objects.requireNonNull(color, "color");
            java.util.Objects.requireNonNull(offsetX, "offsetX");
            java.util.Objects.requireNonNull(offsetY, "offsetY");
            return new ImageDropShadowCreateOptions(this);
        }
    }
}
