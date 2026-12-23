package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Organic Displacement` Distort effect.
 */
public final class CreateOrganicDisplacementOptions {
    /**
     * Ambient [range 0..200].
     */
    public final Double ambient;
    /**
     * Blob Layer.
     */
    public final Integer blobLayer;
    /**
     * Cut Away [range 0..100].
     */
    public final Double cutAway;
    /**
     * Diffuse [range 0..200].
     */
    public final Double diffuse;
    /**
     * Light Color.
     */
    public final Color4 lightColor;
    /**
     * Light Direction.
     */
    public final Double lightDirection;
    /**
     * Light Height [range 0..100].
     */
    public final Double lightHeight;
    /**
     * Light Intensity [range 0..1000].
     */
    public final Double lightIntensity;
    /**
     * Light Position.
     */
    public final Vector2 lightPosition;
    /**
     * Light Type (0: Distant Light, 1: Point Light).
     */
    public final Long lightType;
    /**
     * Metal [range 0..100].
     */
    public final Double metal;
    /**
     * Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
     */
    public final Long property;
    /**
     * Roughness [range 0.001..1].
     */
    public final Double roughness;
    /**
     * Softness [range 0..500].
     */
    public final Double softness;
    /**
     * Specular [range 0..200].
     */
    public final Double specular;
    /**
     * Using (0: Effect Light, 1: AE Lights).
     */
    public final Long using;

    private CreateOrganicDisplacementOptions(Builder builder) {
        this.ambient = builder.ambient;
        this.blobLayer = builder.blobLayer;
        this.cutAway = builder.cutAway;
        this.diffuse = builder.diffuse;
        this.lightColor = builder.lightColor;
        this.lightDirection = builder.lightDirection;
        this.lightHeight = builder.lightHeight;
        this.lightIntensity = builder.lightIntensity;
        this.lightPosition = builder.lightPosition;
        this.lightType = builder.lightType;
        this.metal = builder.metal;
        this.property = builder.property;
        this.roughness = builder.roughness;
        this.softness = builder.softness;
        this.specular = builder.specular;
        this.using = builder.using;
    }

    /**
     * Creates options for `CreateOrganicDisplacementOptions` with positional values.
     */
    public CreateOrganicDisplacementOptions() {
        this.ambient = null;
        this.blobLayer = null;
        this.cutAway = null;
        this.diffuse = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.lightPosition = null;
        this.lightType = null;
        this.metal = null;
        this.property = null;
        this.roughness = null;
        this.softness = null;
        this.specular = null;
        this.using = null;
    }

    /**
     * Creates options for `CreateOrganicDisplacementOptions` with positional values.
     */
    public CreateOrganicDisplacementOptions(Integer blobLayer) {
        this.ambient = null;
        this.blobLayer = blobLayer;
        this.cutAway = null;
        this.diffuse = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.lightPosition = null;
        this.lightType = null;
        this.metal = null;
        this.property = null;
        this.roughness = null;
        this.softness = null;
        this.specular = null;
        this.using = null;
    }

    /**
     * Creates options for `CreateOrganicDisplacementOptions` with positional values.
     */
    public CreateOrganicDisplacementOptions(Integer blobLayer, Long property) {
        this.ambient = null;
        this.blobLayer = blobLayer;
        this.cutAway = null;
        this.diffuse = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.lightPosition = null;
        this.lightType = null;
        this.metal = null;
        this.property = property;
        this.roughness = null;
        this.softness = null;
        this.specular = null;
        this.using = null;
    }

    /**
     * Creates options for `CreateOrganicDisplacementOptions` with positional values.
     */
    public CreateOrganicDisplacementOptions(Integer blobLayer, Long property, Double softness) {
        this.ambient = null;
        this.blobLayer = blobLayer;
        this.cutAway = null;
        this.diffuse = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.lightPosition = null;
        this.lightType = null;
        this.metal = null;
        this.property = property;
        this.roughness = null;
        this.softness = softness;
        this.specular = null;
        this.using = null;
    }

    /**
     * Creates options for `CreateOrganicDisplacementOptions` with positional values.
     */
    public CreateOrganicDisplacementOptions(Integer blobLayer, Long property, Double softness, Double cutAway) {
        this.ambient = null;
        this.blobLayer = blobLayer;
        this.cutAway = cutAway;
        this.diffuse = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.lightPosition = null;
        this.lightType = null;
        this.metal = null;
        this.property = property;
        this.roughness = null;
        this.softness = softness;
        this.specular = null;
        this.using = null;
    }

    /**
     * Creates options for `CreateOrganicDisplacementOptions` with positional values.
     */
    public CreateOrganicDisplacementOptions(Integer blobLayer, Long property, Double softness, Double cutAway, Long using) {
        this.ambient = null;
        this.blobLayer = blobLayer;
        this.cutAway = cutAway;
        this.diffuse = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.lightPosition = null;
        this.lightType = null;
        this.metal = null;
        this.property = property;
        this.roughness = null;
        this.softness = softness;
        this.specular = null;
        this.using = using;
    }

    /**
     * Creates options for `CreateOrganicDisplacementOptions` with positional values.
     */
    public CreateOrganicDisplacementOptions(Integer blobLayer, Long property, Double softness, Double cutAway, Long using, Double lightIntensity) {
        this.ambient = null;
        this.blobLayer = blobLayer;
        this.cutAway = cutAway;
        this.diffuse = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = lightIntensity;
        this.lightPosition = null;
        this.lightType = null;
        this.metal = null;
        this.property = property;
        this.roughness = null;
        this.softness = softness;
        this.specular = null;
        this.using = using;
    }

    /**
     * Creates options for `CreateOrganicDisplacementOptions` with positional values.
     */
    public CreateOrganicDisplacementOptions(Integer blobLayer, Long property, Double softness, Double cutAway, Long using, Double lightIntensity, Color4 lightColor) {
        this.ambient = null;
        this.blobLayer = blobLayer;
        this.cutAway = cutAway;
        this.diffuse = null;
        this.lightColor = lightColor;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = lightIntensity;
        this.lightPosition = null;
        this.lightType = null;
        this.metal = null;
        this.property = property;
        this.roughness = null;
        this.softness = softness;
        this.specular = null;
        this.using = using;
    }

    /**
     * Creates options for `CreateOrganicDisplacementOptions` with positional values.
     */
    public CreateOrganicDisplacementOptions(Integer blobLayer, Long property, Double softness, Double cutAway, Long using, Double lightIntensity, Color4 lightColor, Long lightType) {
        this.ambient = null;
        this.blobLayer = blobLayer;
        this.cutAway = cutAway;
        this.diffuse = null;
        this.lightColor = lightColor;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = lightIntensity;
        this.lightPosition = null;
        this.lightType = lightType;
        this.metal = null;
        this.property = property;
        this.roughness = null;
        this.softness = softness;
        this.specular = null;
        this.using = using;
    }

    /**
     * Creates options for `CreateOrganicDisplacementOptions` with positional values.
     */
    public CreateOrganicDisplacementOptions(Integer blobLayer, Long property, Double softness, Double cutAway, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight) {
        this.ambient = null;
        this.blobLayer = blobLayer;
        this.cutAway = cutAway;
        this.diffuse = null;
        this.lightColor = lightColor;
        this.lightDirection = null;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.lightPosition = null;
        this.lightType = lightType;
        this.metal = null;
        this.property = property;
        this.roughness = null;
        this.softness = softness;
        this.specular = null;
        this.using = using;
    }

    /**
     * Creates options for `CreateOrganicDisplacementOptions` with positional values.
     */
    public CreateOrganicDisplacementOptions(Integer blobLayer, Long property, Double softness, Double cutAway, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight, Vector2 lightPosition) {
        this.ambient = null;
        this.blobLayer = blobLayer;
        this.cutAway = cutAway;
        this.diffuse = null;
        this.lightColor = lightColor;
        this.lightDirection = null;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.lightPosition = lightPosition;
        this.lightType = lightType;
        this.metal = null;
        this.property = property;
        this.roughness = null;
        this.softness = softness;
        this.specular = null;
        this.using = using;
    }

    /**
     * Creates options for `CreateOrganicDisplacementOptions` with positional values.
     */
    public CreateOrganicDisplacementOptions(Integer blobLayer, Long property, Double softness, Double cutAway, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight, Vector2 lightPosition, Double lightDirection) {
        this.ambient = null;
        this.blobLayer = blobLayer;
        this.cutAway = cutAway;
        this.diffuse = null;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.lightPosition = lightPosition;
        this.lightType = lightType;
        this.metal = null;
        this.property = property;
        this.roughness = null;
        this.softness = softness;
        this.specular = null;
        this.using = using;
    }

    /**
     * Creates options for `CreateOrganicDisplacementOptions` with positional values.
     */
    public CreateOrganicDisplacementOptions(Integer blobLayer, Long property, Double softness, Double cutAway, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight, Vector2 lightPosition, Double lightDirection, Double ambient) {
        this.ambient = ambient;
        this.blobLayer = blobLayer;
        this.cutAway = cutAway;
        this.diffuse = null;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.lightPosition = lightPosition;
        this.lightType = lightType;
        this.metal = null;
        this.property = property;
        this.roughness = null;
        this.softness = softness;
        this.specular = null;
        this.using = using;
    }

    /**
     * Creates options for `CreateOrganicDisplacementOptions` with positional values.
     */
    public CreateOrganicDisplacementOptions(Integer blobLayer, Long property, Double softness, Double cutAway, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight, Vector2 lightPosition, Double lightDirection, Double ambient, Double diffuse) {
        this.ambient = ambient;
        this.blobLayer = blobLayer;
        this.cutAway = cutAway;
        this.diffuse = diffuse;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.lightPosition = lightPosition;
        this.lightType = lightType;
        this.metal = null;
        this.property = property;
        this.roughness = null;
        this.softness = softness;
        this.specular = null;
        this.using = using;
    }

    /**
     * Creates options for `CreateOrganicDisplacementOptions` with positional values.
     */
    public CreateOrganicDisplacementOptions(Integer blobLayer, Long property, Double softness, Double cutAway, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight, Vector2 lightPosition, Double lightDirection, Double ambient, Double diffuse, Double specular) {
        this.ambient = ambient;
        this.blobLayer = blobLayer;
        this.cutAway = cutAway;
        this.diffuse = diffuse;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.lightPosition = lightPosition;
        this.lightType = lightType;
        this.metal = null;
        this.property = property;
        this.roughness = null;
        this.softness = softness;
        this.specular = specular;
        this.using = using;
    }

    /**
     * Creates options for `CreateOrganicDisplacementOptions` with positional values.
     */
    public CreateOrganicDisplacementOptions(Integer blobLayer, Long property, Double softness, Double cutAway, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight, Vector2 lightPosition, Double lightDirection, Double ambient, Double diffuse, Double specular, Double roughness) {
        this.ambient = ambient;
        this.blobLayer = blobLayer;
        this.cutAway = cutAway;
        this.diffuse = diffuse;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.lightPosition = lightPosition;
        this.lightType = lightType;
        this.metal = null;
        this.property = property;
        this.roughness = roughness;
        this.softness = softness;
        this.specular = specular;
        this.using = using;
    }

    /**
     * Creates options for `CreateOrganicDisplacementOptions` with positional values.
     */
    public CreateOrganicDisplacementOptions(Integer blobLayer, Long property, Double softness, Double cutAway, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight, Vector2 lightPosition, Double lightDirection, Double ambient, Double diffuse, Double specular, Double roughness, Double metal) {
        this.ambient = ambient;
        this.blobLayer = blobLayer;
        this.cutAway = cutAway;
        this.diffuse = diffuse;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.lightPosition = lightPosition;
        this.lightType = lightType;
        this.metal = metal;
        this.property = property;
        this.roughness = roughness;
        this.softness = softness;
        this.specular = specular;
        this.using = using;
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
     * Builder for {@link CreateOrganicDisplacementOptions}.
     */
    public static final class Builder {
        private Double ambient;
        private Integer blobLayer;
        private Double cutAway;
        private Double diffuse;
        private Color4 lightColor;
        private Double lightDirection;
        private Double lightHeight;
        private Double lightIntensity;
        private Vector2 lightPosition;
        private Long lightType;
        private Double metal;
        private Long property;
        private Double roughness;
        private Double softness;
        private Double specular;
        private Long using;

        /**
         * Ambient [range 0..200].
         */
        public Builder ambient(Double value) {
            this.ambient = value;
            return this;
        }

        /**
         * Blob Layer.
         */
        public Builder blobLayer(Integer value) {
            this.blobLayer = value;
            return this;
        }

        /**
         * Cut Away [range 0..100].
         */
        public Builder cutAway(Double value) {
            this.cutAway = value;
            return this;
        }

        /**
         * Diffuse [range 0..200].
         */
        public Builder diffuse(Double value) {
            this.diffuse = value;
            return this;
        }

        /**
         * Light Color.
         */
        public Builder lightColor(Color4 value) {
            this.lightColor = value;
            return this;
        }

        /**
         * Light Direction.
         */
        public Builder lightDirection(Double value) {
            this.lightDirection = value;
            return this;
        }

        /**
         * Light Height [range 0..100].
         */
        public Builder lightHeight(Double value) {
            this.lightHeight = value;
            return this;
        }

        /**
         * Light Intensity [range 0..1000].
         */
        public Builder lightIntensity(Double value) {
            this.lightIntensity = value;
            return this;
        }

        /**
         * Light Position.
         */
        public Builder lightPosition(Vector2 value) {
            this.lightPosition = value;
            return this;
        }

        /**
         * Light Type (0: Distant Light, 1: Point Light).
         */
        public Builder lightType(Long value) {
            this.lightType = value;
            return this;
        }

        /**
         * Metal [range 0..100].
         */
        public Builder metal(Double value) {
            this.metal = value;
            return this;
        }

        /**
         * Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
         */
        public Builder property(Long value) {
            this.property = value;
            return this;
        }

        /**
         * Roughness [range 0.001..1].
         */
        public Builder roughness(Double value) {
            this.roughness = value;
            return this;
        }

        /**
         * Softness [range 0..500].
         */
        public Builder softness(Double value) {
            this.softness = value;
            return this;
        }

        /**
         * Specular [range 0..200].
         */
        public Builder specular(Double value) {
            this.specular = value;
            return this;
        }

        /**
         * Using (0: Effect Light, 1: AE Lights).
         */
        public Builder using(Long value) {
            this.using = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateOrganicDisplacementOptions build() {
            return new CreateOrganicDisplacementOptions(this);
        }
    }
}
