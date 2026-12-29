package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ImageColor;
import java.util.List;
import java.util.Map;

/**
 * A request to create a gradient-map effect.
 */
public final class ImageGradientMapCreateOptions {
    /**
     * The colour mapped to black.
     */
    public final ImageColor black;
    /**
     * The colour mapped to white.
     */
    public final ImageColor white;

    private ImageGradientMapCreateOptions(Builder builder) {
        this.black = builder.black;
        this.white = builder.white;
    }

    /**
     * Creates options for `ImageGradientMapCreateOptions` with positional values.
     */
    public ImageGradientMapCreateOptions(ImageColor black, ImageColor white) {
        java.util.Objects.requireNonNull(black, "black");
        java.util.Objects.requireNonNull(white, "white");
        this.black = black;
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
     * Builder for {@link ImageGradientMapCreateOptions}.
     */
    public static final class Builder {
        private ImageColor black;
        private ImageColor white;

        /**
         * The colour mapped to black.
         */
        public Builder black(ImageColor value) {
            this.black = value;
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
        public ImageGradientMapCreateOptions build() {
            java.util.Objects.requireNonNull(black, "black");
            java.util.Objects.requireNonNull(white, "white");
            return new ImageGradientMapCreateOptions(this);
        }
    }
}
