package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ImageColor;
import moe.tochi.osbtk.model.ImagePatternKind;
import java.util.List;
import java.util.Map;

/**
 * A request to create a pattern effect.
 */
public final class ImagePatternCreateOptions {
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
     * The cell size in pixels.
     */
    public final Integer size;

    private ImagePatternCreateOptions(Builder builder) {
        this.color = builder.color;
        this.kind = builder.kind;
        this.opacity = builder.opacity;
        this.size = builder.size;
    }

    /**
     * Creates options for `ImagePatternCreateOptions` with positional values.
     */
    public ImagePatternCreateOptions(ImagePatternKind kind, Integer size, ImageColor color, Double opacity) {
        java.util.Objects.requireNonNull(kind, "kind");
        java.util.Objects.requireNonNull(size, "size");
        java.util.Objects.requireNonNull(color, "color");
        java.util.Objects.requireNonNull(opacity, "opacity");
        this.color = color;
        this.kind = kind;
        this.opacity = opacity;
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
     * Builder for {@link ImagePatternCreateOptions}.
     */
    public static final class Builder {
        private ImageColor color;
        private ImagePatternKind kind;
        private Double opacity;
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
        public ImagePatternCreateOptions build() {
            java.util.Objects.requireNonNull(color, "color");
            java.util.Objects.requireNonNull(kind, "kind");
            java.util.Objects.requireNonNull(opacity, "opacity");
            java.util.Objects.requireNonNull(size, "size");
            return new ImagePatternCreateOptions(this);
        }
    }
}
