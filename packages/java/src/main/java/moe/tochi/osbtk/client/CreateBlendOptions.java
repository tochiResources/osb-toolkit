package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Blend` Channel effect.
 */
public final class CreateBlendOptions {
    /**
     * Blend With Layer.
     */
    public final Integer blendWithLayer;
    /**
     * Blend With Original [range 0..100].
     */
    public final Double blendWithOriginal;
    /**
     * If Layer Sizes Differ (0: Center, 1: Stretch to Fit).
     */
    public final Long ifLayerSizesDiffer;
    /**
     * Mode (0: Crossfade, 1: Color Only, 2: Tint Only, 3: Darken Only, 4: Lighten Only).
     */
    public final Long mode;

    private CreateBlendOptions(Builder builder) {
        this.blendWithLayer = builder.blendWithLayer;
        this.blendWithOriginal = builder.blendWithOriginal;
        this.ifLayerSizesDiffer = builder.ifLayerSizesDiffer;
        this.mode = builder.mode;
    }

    /**
     * Creates options for `CreateBlendOptions` with positional values.
     */
    public CreateBlendOptions() {
        this.blendWithLayer = null;
        this.blendWithOriginal = null;
        this.ifLayerSizesDiffer = null;
        this.mode = null;
    }

    /**
     * Creates options for `CreateBlendOptions` with positional values.
     */
    public CreateBlendOptions(Integer blendWithLayer) {
        this.blendWithLayer = blendWithLayer;
        this.blendWithOriginal = null;
        this.ifLayerSizesDiffer = null;
        this.mode = null;
    }

    /**
     * Creates options for `CreateBlendOptions` with positional values.
     */
    public CreateBlendOptions(Integer blendWithLayer, Long mode) {
        this.blendWithLayer = blendWithLayer;
        this.blendWithOriginal = null;
        this.ifLayerSizesDiffer = null;
        this.mode = mode;
    }

    /**
     * Creates options for `CreateBlendOptions` with positional values.
     */
    public CreateBlendOptions(Integer blendWithLayer, Long mode, Double blendWithOriginal) {
        this.blendWithLayer = blendWithLayer;
        this.blendWithOriginal = blendWithOriginal;
        this.ifLayerSizesDiffer = null;
        this.mode = mode;
    }

    /**
     * Creates options for `CreateBlendOptions` with positional values.
     */
    public CreateBlendOptions(Integer blendWithLayer, Long mode, Double blendWithOriginal, Long ifLayerSizesDiffer) {
        this.blendWithLayer = blendWithLayer;
        this.blendWithOriginal = blendWithOriginal;
        this.ifLayerSizesDiffer = ifLayerSizesDiffer;
        this.mode = mode;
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
     * Builder for {@link CreateBlendOptions}.
     */
    public static final class Builder {
        private Integer blendWithLayer;
        private Double blendWithOriginal;
        private Long ifLayerSizesDiffer;
        private Long mode;

        /**
         * Blend With Layer.
         */
        public Builder blendWithLayer(Integer value) {
            this.blendWithLayer = value;
            return this;
        }

        /**
         * Blend With Original [range 0..100].
         */
        public Builder blendWithOriginal(Double value) {
            this.blendWithOriginal = value;
            return this;
        }

        /**
         * If Layer Sizes Differ (0: Center, 1: Stretch to Fit).
         */
        public Builder ifLayerSizesDiffer(Long value) {
            this.ifLayerSizesDiffer = value;
            return this;
        }

        /**
         * Mode (0: Crossfade, 1: Color Only, 2: Tint Only, 3: Darken Only, 4: Lighten Only).
         */
        public Builder mode(Long value) {
            this.mode = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateBlendOptions build() {
            return new CreateBlendOptions(this);
        }
    }
}
