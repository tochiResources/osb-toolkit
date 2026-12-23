package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Fog 3D` 3D Channel effect.
 */
public final class CreateFog3DOptions {
    /**
     * Fog Color.
     */
    public final Color4 fogColor;
    /**
     * Fog End Depth [range -1000000..1000000].
     */
    public final Double fogEndDepth;
    /**
     * Foggy Background.
     */
    public final Boolean foggyBackground;
    /**
     * Fog Opacity [range 0..100].
     */
    public final Double fogOpacity;
    /**
     * Fog Start Depth [range -1000000..1000000].
     */
    public final Double fogStartDepth;
    /**
     * Gradient Layer.
     */
    public final Integer gradientLayer;
    /**
     * Layer Contribution [range 0..100].
     */
    public final Double layerContribution;
    /**
     * Scattering Density [range 0..100].
     */
    public final Double scatteringDensity;

    private CreateFog3DOptions(Builder builder) {
        this.fogColor = builder.fogColor;
        this.fogEndDepth = builder.fogEndDepth;
        this.foggyBackground = builder.foggyBackground;
        this.fogOpacity = builder.fogOpacity;
        this.fogStartDepth = builder.fogStartDepth;
        this.gradientLayer = builder.gradientLayer;
        this.layerContribution = builder.layerContribution;
        this.scatteringDensity = builder.scatteringDensity;
    }

    /**
     * Creates options for `CreateFog3DOptions` with positional values.
     */
    public CreateFog3DOptions() {
        this.fogColor = null;
        this.fogEndDepth = null;
        this.foggyBackground = null;
        this.fogOpacity = null;
        this.fogStartDepth = null;
        this.gradientLayer = null;
        this.layerContribution = null;
        this.scatteringDensity = null;
    }

    /**
     * Creates options for `CreateFog3DOptions` with positional values.
     */
    public CreateFog3DOptions(Color4 fogColor) {
        this.fogColor = fogColor;
        this.fogEndDepth = null;
        this.foggyBackground = null;
        this.fogOpacity = null;
        this.fogStartDepth = null;
        this.gradientLayer = null;
        this.layerContribution = null;
        this.scatteringDensity = null;
    }

    /**
     * Creates options for `CreateFog3DOptions` with positional values.
     */
    public CreateFog3DOptions(Color4 fogColor, Double fogStartDepth) {
        this.fogColor = fogColor;
        this.fogEndDepth = null;
        this.foggyBackground = null;
        this.fogOpacity = null;
        this.fogStartDepth = fogStartDepth;
        this.gradientLayer = null;
        this.layerContribution = null;
        this.scatteringDensity = null;
    }

    /**
     * Creates options for `CreateFog3DOptions` with positional values.
     */
    public CreateFog3DOptions(Color4 fogColor, Double fogStartDepth, Double fogEndDepth) {
        this.fogColor = fogColor;
        this.fogEndDepth = fogEndDepth;
        this.foggyBackground = null;
        this.fogOpacity = null;
        this.fogStartDepth = fogStartDepth;
        this.gradientLayer = null;
        this.layerContribution = null;
        this.scatteringDensity = null;
    }

    /**
     * Creates options for `CreateFog3DOptions` with positional values.
     */
    public CreateFog3DOptions(Color4 fogColor, Double fogStartDepth, Double fogEndDepth, Double fogOpacity) {
        this.fogColor = fogColor;
        this.fogEndDepth = fogEndDepth;
        this.foggyBackground = null;
        this.fogOpacity = fogOpacity;
        this.fogStartDepth = fogStartDepth;
        this.gradientLayer = null;
        this.layerContribution = null;
        this.scatteringDensity = null;
    }

    /**
     * Creates options for `CreateFog3DOptions` with positional values.
     */
    public CreateFog3DOptions(Color4 fogColor, Double fogStartDepth, Double fogEndDepth, Double fogOpacity, Double scatteringDensity) {
        this.fogColor = fogColor;
        this.fogEndDepth = fogEndDepth;
        this.foggyBackground = null;
        this.fogOpacity = fogOpacity;
        this.fogStartDepth = fogStartDepth;
        this.gradientLayer = null;
        this.layerContribution = null;
        this.scatteringDensity = scatteringDensity;
    }

    /**
     * Creates options for `CreateFog3DOptions` with positional values.
     */
    public CreateFog3DOptions(Color4 fogColor, Double fogStartDepth, Double fogEndDepth, Double fogOpacity, Double scatteringDensity, Boolean foggyBackground) {
        this.fogColor = fogColor;
        this.fogEndDepth = fogEndDepth;
        this.foggyBackground = foggyBackground;
        this.fogOpacity = fogOpacity;
        this.fogStartDepth = fogStartDepth;
        this.gradientLayer = null;
        this.layerContribution = null;
        this.scatteringDensity = scatteringDensity;
    }

    /**
     * Creates options for `CreateFog3DOptions` with positional values.
     */
    public CreateFog3DOptions(Color4 fogColor, Double fogStartDepth, Double fogEndDepth, Double fogOpacity, Double scatteringDensity, Boolean foggyBackground, Integer gradientLayer) {
        this.fogColor = fogColor;
        this.fogEndDepth = fogEndDepth;
        this.foggyBackground = foggyBackground;
        this.fogOpacity = fogOpacity;
        this.fogStartDepth = fogStartDepth;
        this.gradientLayer = gradientLayer;
        this.layerContribution = null;
        this.scatteringDensity = scatteringDensity;
    }

    /**
     * Creates options for `CreateFog3DOptions` with positional values.
     */
    public CreateFog3DOptions(Color4 fogColor, Double fogStartDepth, Double fogEndDepth, Double fogOpacity, Double scatteringDensity, Boolean foggyBackground, Integer gradientLayer, Double layerContribution) {
        this.fogColor = fogColor;
        this.fogEndDepth = fogEndDepth;
        this.foggyBackground = foggyBackground;
        this.fogOpacity = fogOpacity;
        this.fogStartDepth = fogStartDepth;
        this.gradientLayer = gradientLayer;
        this.layerContribution = layerContribution;
        this.scatteringDensity = scatteringDensity;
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
     * Builder for {@link CreateFog3DOptions}.
     */
    public static final class Builder {
        private Color4 fogColor;
        private Double fogEndDepth;
        private Boolean foggyBackground;
        private Double fogOpacity;
        private Double fogStartDepth;
        private Integer gradientLayer;
        private Double layerContribution;
        private Double scatteringDensity;

        /**
         * Fog Color.
         */
        public Builder fogColor(Color4 value) {
            this.fogColor = value;
            return this;
        }

        /**
         * Fog End Depth [range -1000000..1000000].
         */
        public Builder fogEndDepth(Double value) {
            this.fogEndDepth = value;
            return this;
        }

        /**
         * Foggy Background.
         */
        public Builder foggyBackground(Boolean value) {
            this.foggyBackground = value;
            return this;
        }

        /**
         * Fog Opacity [range 0..100].
         */
        public Builder fogOpacity(Double value) {
            this.fogOpacity = value;
            return this;
        }

        /**
         * Fog Start Depth [range -1000000..1000000].
         */
        public Builder fogStartDepth(Double value) {
            this.fogStartDepth = value;
            return this;
        }

        /**
         * Gradient Layer.
         */
        public Builder gradientLayer(Integer value) {
            this.gradientLayer = value;
            return this;
        }

        /**
         * Layer Contribution [range 0..100].
         */
        public Builder layerContribution(Double value) {
            this.layerContribution = value;
            return this;
        }

        /**
         * Scattering Density [range 0..100].
         */
        public Builder scatteringDensity(Double value) {
            this.scatteringDensity = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateFog3DOptions build() {
            return new CreateFog3DOptions(this);
        }
    }
}
