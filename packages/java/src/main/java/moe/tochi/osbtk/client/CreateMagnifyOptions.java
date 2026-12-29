package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Magnify` Distort effect.
 */
public final class CreateMagnifyOptions {
    /**
     * Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity).
     */
    public final Long blendingMode;
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Feather [range 0..4000].
     */
    public final Double feather;
    /**
     * Link (0: None, 1: Size To Magnification, 2: Size & Feather To Magnification).
     */
    public final Long link;
    /**
     * Magnification [range 1..10000].
     */
    public final Double magnification;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * Resize Layer.
     */
    public final Boolean resizeLayer;
    /**
     * Scaling (0: Standard, 1: Soft, 2: Scatter).
     */
    public final Long scaling;
    /**
     * Shape (0: Circle, 1: Square).
     */
    public final Long shape;
    /**
     * Size [range 0..4000].
     */
    public final Double size;

    private CreateMagnifyOptions(Builder builder) {
        this.blendingMode = builder.blendingMode;
        this.center = builder.center;
        this.feather = builder.feather;
        this.link = builder.link;
        this.magnification = builder.magnification;
        this.opacity = builder.opacity;
        this.resizeLayer = builder.resizeLayer;
        this.scaling = builder.scaling;
        this.shape = builder.shape;
        this.size = builder.size;
    }

    /**
     * Creates options for `CreateMagnifyOptions` with positional values.
     */
    public CreateMagnifyOptions() {
        this.blendingMode = null;
        this.center = null;
        this.feather = null;
        this.link = null;
        this.magnification = null;
        this.opacity = null;
        this.resizeLayer = null;
        this.scaling = null;
        this.shape = null;
        this.size = null;
    }

    /**
     * Creates options for `CreateMagnifyOptions` with positional values.
     */
    public CreateMagnifyOptions(Long shape) {
        this.blendingMode = null;
        this.center = null;
        this.feather = null;
        this.link = null;
        this.magnification = null;
        this.opacity = null;
        this.resizeLayer = null;
        this.scaling = null;
        this.shape = shape;
        this.size = null;
    }

    /**
     * Creates options for `CreateMagnifyOptions` with positional values.
     */
    public CreateMagnifyOptions(Long shape, Vector2 center) {
        this.blendingMode = null;
        this.center = center;
        this.feather = null;
        this.link = null;
        this.magnification = null;
        this.opacity = null;
        this.resizeLayer = null;
        this.scaling = null;
        this.shape = shape;
        this.size = null;
    }

    /**
     * Creates options for `CreateMagnifyOptions` with positional values.
     */
    public CreateMagnifyOptions(Long shape, Vector2 center, Double magnification) {
        this.blendingMode = null;
        this.center = center;
        this.feather = null;
        this.link = null;
        this.magnification = magnification;
        this.opacity = null;
        this.resizeLayer = null;
        this.scaling = null;
        this.shape = shape;
        this.size = null;
    }

    /**
     * Creates options for `CreateMagnifyOptions` with positional values.
     */
    public CreateMagnifyOptions(Long shape, Vector2 center, Double magnification, Long link) {
        this.blendingMode = null;
        this.center = center;
        this.feather = null;
        this.link = link;
        this.magnification = magnification;
        this.opacity = null;
        this.resizeLayer = null;
        this.scaling = null;
        this.shape = shape;
        this.size = null;
    }

    /**
     * Creates options for `CreateMagnifyOptions` with positional values.
     */
    public CreateMagnifyOptions(Long shape, Vector2 center, Double magnification, Long link, Double size) {
        this.blendingMode = null;
        this.center = center;
        this.feather = null;
        this.link = link;
        this.magnification = magnification;
        this.opacity = null;
        this.resizeLayer = null;
        this.scaling = null;
        this.shape = shape;
        this.size = size;
    }

    /**
     * Creates options for `CreateMagnifyOptions` with positional values.
     */
    public CreateMagnifyOptions(Long shape, Vector2 center, Double magnification, Long link, Double size, Double feather) {
        this.blendingMode = null;
        this.center = center;
        this.feather = feather;
        this.link = link;
        this.magnification = magnification;
        this.opacity = null;
        this.resizeLayer = null;
        this.scaling = null;
        this.shape = shape;
        this.size = size;
    }

    /**
     * Creates options for `CreateMagnifyOptions` with positional values.
     */
    public CreateMagnifyOptions(Long shape, Vector2 center, Double magnification, Long link, Double size, Double feather, Double opacity) {
        this.blendingMode = null;
        this.center = center;
        this.feather = feather;
        this.link = link;
        this.magnification = magnification;
        this.opacity = opacity;
        this.resizeLayer = null;
        this.scaling = null;
        this.shape = shape;
        this.size = size;
    }

    /**
     * Creates options for `CreateMagnifyOptions` with positional values.
     */
    public CreateMagnifyOptions(Long shape, Vector2 center, Double magnification, Long link, Double size, Double feather, Double opacity, Long scaling) {
        this.blendingMode = null;
        this.center = center;
        this.feather = feather;
        this.link = link;
        this.magnification = magnification;
        this.opacity = opacity;
        this.resizeLayer = null;
        this.scaling = scaling;
        this.shape = shape;
        this.size = size;
    }

    /**
     * Creates options for `CreateMagnifyOptions` with positional values.
     */
    public CreateMagnifyOptions(Long shape, Vector2 center, Double magnification, Long link, Double size, Double feather, Double opacity, Long scaling, Long blendingMode) {
        this.blendingMode = blendingMode;
        this.center = center;
        this.feather = feather;
        this.link = link;
        this.magnification = magnification;
        this.opacity = opacity;
        this.resizeLayer = null;
        this.scaling = scaling;
        this.shape = shape;
        this.size = size;
    }

    /**
     * Creates options for `CreateMagnifyOptions` with positional values.
     */
    public CreateMagnifyOptions(Long shape, Vector2 center, Double magnification, Long link, Double size, Double feather, Double opacity, Long scaling, Long blendingMode, Boolean resizeLayer) {
        this.blendingMode = blendingMode;
        this.center = center;
        this.feather = feather;
        this.link = link;
        this.magnification = magnification;
        this.opacity = opacity;
        this.resizeLayer = resizeLayer;
        this.scaling = scaling;
        this.shape = shape;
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
     * Builder for {@link CreateMagnifyOptions}.
     */
    public static final class Builder {
        private Long blendingMode;
        private Vector2 center;
        private Double feather;
        private Long link;
        private Double magnification;
        private Double opacity;
        private Boolean resizeLayer;
        private Long scaling;
        private Long shape;
        private Double size;

        /**
         * Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity).
         */
        public Builder blendingMode(Long value) {
            this.blendingMode = value;
            return this;
        }

        /**
         * Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Feather [range 0..4000].
         */
        public Builder feather(Double value) {
            this.feather = value;
            return this;
        }

        /**
         * Link (0: None, 1: Size To Magnification, 2: Size & Feather To Magnification).
         */
        public Builder link(Long value) {
            this.link = value;
            return this;
        }

        /**
         * Magnification [range 1..10000].
         */
        public Builder magnification(Double value) {
            this.magnification = value;
            return this;
        }

        /**
         * Opacity [range 0..100].
         */
        public Builder opacity(Double value) {
            this.opacity = value;
            return this;
        }

        /**
         * Resize Layer.
         */
        public Builder resizeLayer(Boolean value) {
            this.resizeLayer = value;
            return this;
        }

        /**
         * Scaling (0: Standard, 1: Soft, 2: Scatter).
         */
        public Builder scaling(Long value) {
            this.scaling = value;
            return this;
        }

        /**
         * Shape (0: Circle, 1: Square).
         */
        public Builder shape(Long value) {
            this.shape = value;
            return this;
        }

        /**
         * Size [range 0..4000].
         */
        public Builder size(Double value) {
            this.size = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateMagnifyOptions build() {
            return new CreateMagnifyOptions(this);
        }
    }
}
