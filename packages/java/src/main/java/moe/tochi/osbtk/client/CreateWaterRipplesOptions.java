package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Water Ripples` Simulation effect.
 */
public final class CreateWaterRipplesOptions {
    /**
     * Displacement [range 0..100].
     */
    public final Double displacement;
    /**
     * Drip Rate [range 0..200].
     */
    public final Double dripRate;
    /**
     * Light Color.
     */
    public final Color4 lightLightColor;
    /**
     * Light Direction.
     */
    public final Double lightLightDirection;
    /**
     * Light Height [range -100..100].
     */
    public final Double lightLightHeight;
    /**
     * Light Intensity [range 0..400].
     */
    public final Double lightLightIntensity;
    /**
     * Light Position.
     */
    public final Vector2 lightLightPosition;
    /**
     * Light Type (0: Distant Light, 1: Point Light).
     */
    public final Long lightLightType;
    /**
     * Using (0: Effect Light, 1: Comp Lights).
     */
    public final Long lightUsing;
    /**
     * Longevity (sec) [range 0..30].
     */
    public final Double longevity;
    /**
     * Ripple Height [range 0..200].
     */
    public final Double rippleHeight;
    /**
     * Rippling.
     */
    public final Double rippling;
    /**
     * Ambient [range -200..200].
     */
    public final Double shadingAmbient;
    /**
     * Diffuse [range 0..200].
     */
    public final Double shadingDiffuse;
    /**
     * Metal [range 0..100].
     */
    public final Double shadingMetal;
    /**
     * Roughness [range 0.001..1].
     */
    public final Double shadingRoughness;
    /**
     * Specular [range 0..200].
     */
    public final Double shadingSpecular;
    /**
     * Spreading [range 0..1000].
     */
    public final Double spreading;

    private CreateWaterRipplesOptions(Builder builder) {
        this.displacement = builder.displacement;
        this.dripRate = builder.dripRate;
        this.lightLightColor = builder.lightLightColor;
        this.lightLightDirection = builder.lightLightDirection;
        this.lightLightHeight = builder.lightLightHeight;
        this.lightLightIntensity = builder.lightLightIntensity;
        this.lightLightPosition = builder.lightLightPosition;
        this.lightLightType = builder.lightLightType;
        this.lightUsing = builder.lightUsing;
        this.longevity = builder.longevity;
        this.rippleHeight = builder.rippleHeight;
        this.rippling = builder.rippling;
        this.shadingAmbient = builder.shadingAmbient;
        this.shadingDiffuse = builder.shadingDiffuse;
        this.shadingMetal = builder.shadingMetal;
        this.shadingRoughness = builder.shadingRoughness;
        this.shadingSpecular = builder.shadingSpecular;
        this.spreading = builder.spreading;
    }

    /**
     * Creates options for `CreateWaterRipplesOptions` with positional values.
     */
    public CreateWaterRipplesOptions() {
        this.displacement = null;
        this.dripRate = null;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = null;
        this.rippleHeight = null;
        this.rippling = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.spreading = null;
    }

    /**
     * Creates options for `CreateWaterRipplesOptions` with positional values.
     */
    public CreateWaterRipplesOptions(Double dripRate) {
        this.displacement = null;
        this.dripRate = dripRate;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = null;
        this.rippleHeight = null;
        this.rippling = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.spreading = null;
    }

    /**
     * Creates options for `CreateWaterRipplesOptions` with positional values.
     */
    public CreateWaterRipplesOptions(Double dripRate, Double longevity) {
        this.displacement = null;
        this.dripRate = dripRate;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = longevity;
        this.rippleHeight = null;
        this.rippling = null;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.spreading = null;
    }

    /**
     * Creates options for `CreateWaterRipplesOptions` with positional values.
     */
    public CreateWaterRipplesOptions(Double dripRate, Double longevity, Double rippling) {
        this.displacement = null;
        this.dripRate = dripRate;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = longevity;
        this.rippleHeight = null;
        this.rippling = rippling;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.spreading = null;
    }

    /**
     * Creates options for `CreateWaterRipplesOptions` with positional values.
     */
    public CreateWaterRipplesOptions(Double dripRate, Double longevity, Double rippling, Double displacement) {
        this.displacement = displacement;
        this.dripRate = dripRate;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = longevity;
        this.rippleHeight = null;
        this.rippling = rippling;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.spreading = null;
    }

    /**
     * Creates options for `CreateWaterRipplesOptions` with positional values.
     */
    public CreateWaterRipplesOptions(Double dripRate, Double longevity, Double rippling, Double displacement, Double rippleHeight) {
        this.displacement = displacement;
        this.dripRate = dripRate;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = longevity;
        this.rippleHeight = rippleHeight;
        this.rippling = rippling;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.spreading = null;
    }

    /**
     * Creates options for `CreateWaterRipplesOptions` with positional values.
     */
    public CreateWaterRipplesOptions(Double dripRate, Double longevity, Double rippling, Double displacement, Double rippleHeight, Double spreading) {
        this.displacement = displacement;
        this.dripRate = dripRate;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = null;
        this.longevity = longevity;
        this.rippleHeight = rippleHeight;
        this.rippling = rippling;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.spreading = spreading;
    }

    /**
     * Creates options for `CreateWaterRipplesOptions` with positional values.
     */
    public CreateWaterRipplesOptions(Double dripRate, Double longevity, Double rippling, Double displacement, Double rippleHeight, Double spreading, Long lightUsing) {
        this.displacement = displacement;
        this.dripRate = dripRate;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = null;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.rippleHeight = rippleHeight;
        this.rippling = rippling;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.spreading = spreading;
    }

    /**
     * Creates options for `CreateWaterRipplesOptions` with positional values.
     */
    public CreateWaterRipplesOptions(Double dripRate, Double longevity, Double rippling, Double displacement, Double rippleHeight, Double spreading, Long lightUsing, Double lightLightIntensity) {
        this.displacement = displacement;
        this.dripRate = dripRate;
        this.lightLightColor = null;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.rippleHeight = rippleHeight;
        this.rippling = rippling;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.spreading = spreading;
    }

    /**
     * Creates options for `CreateWaterRipplesOptions` with positional values.
     */
    public CreateWaterRipplesOptions(Double dripRate, Double longevity, Double rippling, Double displacement, Double rippleHeight, Double spreading, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor) {
        this.displacement = displacement;
        this.dripRate = dripRate;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = null;
        this.lightLightType = null;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.rippleHeight = rippleHeight;
        this.rippling = rippling;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.spreading = spreading;
    }

    /**
     * Creates options for `CreateWaterRipplesOptions` with positional values.
     */
    public CreateWaterRipplesOptions(Double dripRate, Double longevity, Double rippling, Double displacement, Double rippleHeight, Double spreading, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType) {
        this.displacement = displacement;
        this.dripRate = dripRate;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = null;
        this.lightLightHeight = null;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = null;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.rippleHeight = rippleHeight;
        this.rippling = rippling;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.spreading = spreading;
    }

    /**
     * Creates options for `CreateWaterRipplesOptions` with positional values.
     */
    public CreateWaterRipplesOptions(Double dripRate, Double longevity, Double rippling, Double displacement, Double rippleHeight, Double spreading, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight) {
        this.displacement = displacement;
        this.dripRate = dripRate;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = null;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = null;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.rippleHeight = rippleHeight;
        this.rippling = rippling;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.spreading = spreading;
    }

    /**
     * Creates options for `CreateWaterRipplesOptions` with positional values.
     */
    public CreateWaterRipplesOptions(Double dripRate, Double longevity, Double rippling, Double displacement, Double rippleHeight, Double spreading, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition) {
        this.displacement = displacement;
        this.dripRate = dripRate;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = null;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.rippleHeight = rippleHeight;
        this.rippling = rippling;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.spreading = spreading;
    }

    /**
     * Creates options for `CreateWaterRipplesOptions` with positional values.
     */
    public CreateWaterRipplesOptions(Double dripRate, Double longevity, Double rippling, Double displacement, Double rippleHeight, Double spreading, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection) {
        this.displacement = displacement;
        this.dripRate = dripRate;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = lightLightDirection;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.rippleHeight = rippleHeight;
        this.rippling = rippling;
        this.shadingAmbient = null;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.spreading = spreading;
    }

    /**
     * Creates options for `CreateWaterRipplesOptions` with positional values.
     */
    public CreateWaterRipplesOptions(Double dripRate, Double longevity, Double rippling, Double displacement, Double rippleHeight, Double spreading, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection, Double shadingAmbient) {
        this.displacement = displacement;
        this.dripRate = dripRate;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = lightLightDirection;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.rippleHeight = rippleHeight;
        this.rippling = rippling;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = null;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.spreading = spreading;
    }

    /**
     * Creates options for `CreateWaterRipplesOptions` with positional values.
     */
    public CreateWaterRipplesOptions(Double dripRate, Double longevity, Double rippling, Double displacement, Double rippleHeight, Double spreading, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse) {
        this.displacement = displacement;
        this.dripRate = dripRate;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = lightLightDirection;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.rippleHeight = rippleHeight;
        this.rippling = rippling;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = shadingDiffuse;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = null;
        this.spreading = spreading;
    }

    /**
     * Creates options for `CreateWaterRipplesOptions` with positional values.
     */
    public CreateWaterRipplesOptions(Double dripRate, Double longevity, Double rippling, Double displacement, Double rippleHeight, Double spreading, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse, Double shadingSpecular) {
        this.displacement = displacement;
        this.dripRate = dripRate;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = lightLightDirection;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.rippleHeight = rippleHeight;
        this.rippling = rippling;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = shadingDiffuse;
        this.shadingMetal = null;
        this.shadingRoughness = null;
        this.shadingSpecular = shadingSpecular;
        this.spreading = spreading;
    }

    /**
     * Creates options for `CreateWaterRipplesOptions` with positional values.
     */
    public CreateWaterRipplesOptions(Double dripRate, Double longevity, Double rippling, Double displacement, Double rippleHeight, Double spreading, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse, Double shadingSpecular, Double shadingRoughness) {
        this.displacement = displacement;
        this.dripRate = dripRate;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = lightLightDirection;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.rippleHeight = rippleHeight;
        this.rippling = rippling;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = shadingDiffuse;
        this.shadingMetal = null;
        this.shadingRoughness = shadingRoughness;
        this.shadingSpecular = shadingSpecular;
        this.spreading = spreading;
    }

    /**
     * Creates options for `CreateWaterRipplesOptions` with positional values.
     */
    public CreateWaterRipplesOptions(Double dripRate, Double longevity, Double rippling, Double displacement, Double rippleHeight, Double spreading, Long lightUsing, Double lightLightIntensity, Color4 lightLightColor, Long lightLightType, Double lightLightHeight, Vector2 lightLightPosition, Double lightLightDirection, Double shadingAmbient, Double shadingDiffuse, Double shadingSpecular, Double shadingRoughness, Double shadingMetal) {
        this.displacement = displacement;
        this.dripRate = dripRate;
        this.lightLightColor = lightLightColor;
        this.lightLightDirection = lightLightDirection;
        this.lightLightHeight = lightLightHeight;
        this.lightLightIntensity = lightLightIntensity;
        this.lightLightPosition = lightLightPosition;
        this.lightLightType = lightLightType;
        this.lightUsing = lightUsing;
        this.longevity = longevity;
        this.rippleHeight = rippleHeight;
        this.rippling = rippling;
        this.shadingAmbient = shadingAmbient;
        this.shadingDiffuse = shadingDiffuse;
        this.shadingMetal = shadingMetal;
        this.shadingRoughness = shadingRoughness;
        this.shadingSpecular = shadingSpecular;
        this.spreading = spreading;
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
     * Builder for {@link CreateWaterRipplesOptions}.
     */
    public static final class Builder {
        private Double displacement;
        private Double dripRate;
        private Color4 lightLightColor;
        private Double lightLightDirection;
        private Double lightLightHeight;
        private Double lightLightIntensity;
        private Vector2 lightLightPosition;
        private Long lightLightType;
        private Long lightUsing;
        private Double longevity;
        private Double rippleHeight;
        private Double rippling;
        private Double shadingAmbient;
        private Double shadingDiffuse;
        private Double shadingMetal;
        private Double shadingRoughness;
        private Double shadingSpecular;
        private Double spreading;

        /**
         * Displacement [range 0..100].
         */
        public Builder displacement(Double value) {
            this.displacement = value;
            return this;
        }

        /**
         * Drip Rate [range 0..200].
         */
        public Builder dripRate(Double value) {
            this.dripRate = value;
            return this;
        }

        /**
         * Light Color.
         */
        public Builder lightLightColor(Color4 value) {
            this.lightLightColor = value;
            return this;
        }

        /**
         * Light Direction.
         */
        public Builder lightLightDirection(Double value) {
            this.lightLightDirection = value;
            return this;
        }

        /**
         * Light Height [range -100..100].
         */
        public Builder lightLightHeight(Double value) {
            this.lightLightHeight = value;
            return this;
        }

        /**
         * Light Intensity [range 0..400].
         */
        public Builder lightLightIntensity(Double value) {
            this.lightLightIntensity = value;
            return this;
        }

        /**
         * Light Position.
         */
        public Builder lightLightPosition(Vector2 value) {
            this.lightLightPosition = value;
            return this;
        }

        /**
         * Light Type (0: Distant Light, 1: Point Light).
         */
        public Builder lightLightType(Long value) {
            this.lightLightType = value;
            return this;
        }

        /**
         * Using (0: Effect Light, 1: Comp Lights).
         */
        public Builder lightUsing(Long value) {
            this.lightUsing = value;
            return this;
        }

        /**
         * Longevity (sec) [range 0..30].
         */
        public Builder longevity(Double value) {
            this.longevity = value;
            return this;
        }

        /**
         * Ripple Height [range 0..200].
         */
        public Builder rippleHeight(Double value) {
            this.rippleHeight = value;
            return this;
        }

        /**
         * Rippling.
         */
        public Builder rippling(Double value) {
            this.rippling = value;
            return this;
        }

        /**
         * Ambient [range -200..200].
         */
        public Builder shadingAmbient(Double value) {
            this.shadingAmbient = value;
            return this;
        }

        /**
         * Diffuse [range 0..200].
         */
        public Builder shadingDiffuse(Double value) {
            this.shadingDiffuse = value;
            return this;
        }

        /**
         * Metal [range 0..100].
         */
        public Builder shadingMetal(Double value) {
            this.shadingMetal = value;
            return this;
        }

        /**
         * Roughness [range 0.001..1].
         */
        public Builder shadingRoughness(Double value) {
            this.shadingRoughness = value;
            return this;
        }

        /**
         * Specular [range 0..200].
         */
        public Builder shadingSpecular(Double value) {
            this.shadingSpecular = value;
            return this;
        }

        /**
         * Spreading [range 0..1000].
         */
        public Builder spreading(Double value) {
            this.spreading = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateWaterRipplesOptions build() {
            return new CreateWaterRipplesOptions(this);
        }
    }
}
