package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ImageColor;
import moe.tochi.osbtk.model.ImagePatternKind;
import java.util.List;
import java.util.Map;

/**
 * A request to overlay a repeating pattern on an image.
 */
public final class ImagePatternOptions {
    /**
     * The pattern colour.
     */
    public final ImageColor color;
    /**
     * The pattern kind.
     */
    public final ImagePatternKind kind;
    /**
     * The pattern opacity in `0.0..=1.0`.
     */
    public final Double opacity;
    /**
     * The output image path (its extension selects the format).
     */
    public final String output;
    /**
     * The input image path.
     */
    public final String path;
    /**
     * The cell size in pixels.
     */
    public final Integer size;

    private ImagePatternOptions(Builder builder) {
        this.color = builder.color;
        this.kind = builder.kind;
        this.opacity = builder.opacity;
        this.output = builder.output;
        this.path = builder.path;
        this.size = builder.size;
    }

    /**
     * Creates options for `ImagePatternOptions` with positional values.
     */
    public ImagePatternOptions(String path, String output, ImagePatternKind kind, Integer size, ImageColor color, Double opacity) {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(size, "size");
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(opacity, "opacity");
        this.color = color;
        this.kind = kind;
        this.opacity = opacity;
        this.output = output;
        this.path = path;
        this.size = size;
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
     * Builder for {@link ImagePatternOptions}.
     */
    public static final class Builder {
        private ImageColor color;
        private ImagePatternKind kind;
        private Double opacity;
        private String output;
        private String path;
        private Integer size;

        /**
         * The pattern colour.
         */
        public Builder color(ImageColor value) {
            this.color = value;
            return this;
        }

        /**
         * The pattern kind.
         */
        public Builder kind(ImagePatternKind value) {
            this.kind = value;
            return this;
        }

        /**
         * The pattern opacity in `0.0..=1.0`.
         */
        public Builder opacity(Double value) {
            this.opacity = value;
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
         * The cell size in pixels.
         */
        public Builder size(Integer value) {
            this.size = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ImagePatternOptions build() {
            java.util.Objects.requireNonNull(color, "color");
            java.util.Objects.requireNonNull(kind, "kind");
            java.util.Objects.requireNonNull(opacity, "opacity");
            java.util.Objects.requireNonNull(output, "output");
            java.util.Objects.requireNonNull(path, "path");
            java.util.Objects.requireNonNull(size, "size");
            return new ImagePatternOptions(this);
        }
    }
}
