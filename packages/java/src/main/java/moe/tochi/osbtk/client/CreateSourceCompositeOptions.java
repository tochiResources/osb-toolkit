package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Source Composite` Channel effect.
 */
public final class CreateSourceCompositeOptions {
    /**
     * Composite Original (0: In Front, 1: In Back, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Darken, 9: Lighten, 10: Difference, 11: Hue, 12: Saturation, 13: Color, 14: Luminosity, 15: Stencil Alpha).
     */
    public final Long compositeOriginal;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * RGB Only.
     */
    public final Boolean rgbOnly;
    /**
     * Top Layer.
     */
    public final Integer topLayer;

    private CreateSourceCompositeOptions(Builder builder) {
        this.compositeOriginal = builder.compositeOriginal;
        this.opacity = builder.opacity;
        this.rgbOnly = builder.rgbOnly;
        this.topLayer = builder.topLayer;
    }

    /**
     * Creates options for `CreateSourceCompositeOptions` with positional values.
     */
    public CreateSourceCompositeOptions() {
        this.compositeOriginal = null;
        this.opacity = null;
        this.rgbOnly = null;
        this.topLayer = null;
    }

    /**
     * Creates options for `CreateSourceCompositeOptions` with positional values.
     */
    public CreateSourceCompositeOptions(Integer topLayer) {
        this.compositeOriginal = null;
        this.opacity = null;
        this.rgbOnly = null;
        this.topLayer = topLayer;
    }

    /**
     * Creates options for `CreateSourceCompositeOptions` with positional values.
     */
    public CreateSourceCompositeOptions(Integer topLayer, Double opacity) {
        this.compositeOriginal = null;
        this.opacity = opacity;
        this.rgbOnly = null;
        this.topLayer = topLayer;
    }

    /**
     * Creates options for `CreateSourceCompositeOptions` with positional values.
     */
    public CreateSourceCompositeOptions(Integer topLayer, Double opacity, Long compositeOriginal) {
        this.compositeOriginal = compositeOriginal;
        this.opacity = opacity;
        this.rgbOnly = null;
        this.topLayer = topLayer;
    }

    /**
     * Creates options for `CreateSourceCompositeOptions` with positional values.
     */
    public CreateSourceCompositeOptions(Integer topLayer, Double opacity, Long compositeOriginal, Boolean rgbOnly) {
        this.compositeOriginal = compositeOriginal;
        this.opacity = opacity;
        this.rgbOnly = rgbOnly;
        this.topLayer = topLayer;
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
     * Builder for {@link CreateSourceCompositeOptions}.
     */
    public static final class Builder {
        private Long compositeOriginal;
        private Double opacity;
        private Boolean rgbOnly;
        private Integer topLayer;

        /**
         * Composite Original (0: In Front, 1: In Back, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Darken, 9: Lighten, 10: Difference, 11: Hue, 12: Saturation, 13: Color, 14: Luminosity, 15: Stencil Alpha).
         */
        public Builder compositeOriginal(Long value) {
            this.compositeOriginal = value;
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
         * RGB Only.
         */
        public Builder rgbOnly(Boolean value) {
            this.rgbOnly = value;
            return this;
        }

        /**
         * Top Layer.
         */
        public Builder topLayer(Integer value) {
            this.topLayer = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateSourceCompositeOptions build() {
            return new CreateSourceCompositeOptions(this);
        }
    }
}
