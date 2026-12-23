package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Plastic Shading` Stylize effect.
 */
public final class CreatePlasticShadingOptions {
    /**
     * Ambient [range 0..200].
     */
    public final Double ambient;
    /**
     * Ambient Light Color.
     */
    public final Color4 ambientLightColor;
    /**
     * Bump Layer.
     */
    public final Integer bumpLayer;
    /**
     * Cut Max [range 0..100].
     */
    public final Double cutMax;
    /**
     * Cut Min [range 0..100].
     */
    public final Double cutMin;
    /**
     * Diffuse [range 0..200].
     */
    public final Double diffuse;
    /**
     * Dust [range 0..100].
     */
    public final Double dust;
    /**
     * Height [range -100..100].
     */
    public final Double height;
    /**
     * Light Color.
     */
    public final Color4 lightColor;
    /**
     * Light Direction.
     */
    public final Double lightDirection;
    /**
     * Light Height [range -100..100].
     */
    public final Double lightHeight;
    /**
     * Light Intensity [range 0..400].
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
     * Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness).
     */
    public final Long property;
    /**
     * Roughness [range 0.001..0.5].
     */
    public final Double roughness;
    /**
     * Softness [range 0..200].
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

    private CreatePlasticShadingOptions(Builder builder) {
        this.ambient = builder.ambient;
        this.ambientLightColor = builder.ambientLightColor;
        this.bumpLayer = builder.bumpLayer;
        this.cutMax = builder.cutMax;
        this.cutMin = builder.cutMin;
        this.diffuse = builder.diffuse;
        this.dust = builder.dust;
        this.height = builder.height;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions() {
        this.ambient = null;
        this.ambientLightColor = null;
        this.bumpLayer = null;
        this.cutMax = null;
        this.cutMin = null;
        this.diffuse = null;
        this.dust = null;
        this.height = null;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer) {
        this.ambient = null;
        this.ambientLightColor = null;
        this.bumpLayer = bumpLayer;
        this.cutMax = null;
        this.cutMin = null;
        this.diffuse = null;
        this.dust = null;
        this.height = null;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer, Long property) {
        this.ambient = null;
        this.ambientLightColor = null;
        this.bumpLayer = bumpLayer;
        this.cutMax = null;
        this.cutMin = null;
        this.diffuse = null;
        this.dust = null;
        this.height = null;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer, Long property, Double softness) {
        this.ambient = null;
        this.ambientLightColor = null;
        this.bumpLayer = bumpLayer;
        this.cutMax = null;
        this.cutMin = null;
        this.diffuse = null;
        this.dust = null;
        this.height = null;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer, Long property, Double softness, Double height) {
        this.ambient = null;
        this.ambientLightColor = null;
        this.bumpLayer = bumpLayer;
        this.cutMax = null;
        this.cutMin = null;
        this.diffuse = null;
        this.dust = null;
        this.height = height;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer, Long property, Double softness, Double height, Double cutMin) {
        this.ambient = null;
        this.ambientLightColor = null;
        this.bumpLayer = bumpLayer;
        this.cutMax = null;
        this.cutMin = cutMin;
        this.diffuse = null;
        this.dust = null;
        this.height = height;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer, Long property, Double softness, Double height, Double cutMin, Double cutMax) {
        this.ambient = null;
        this.ambientLightColor = null;
        this.bumpLayer = bumpLayer;
        this.cutMax = cutMax;
        this.cutMin = cutMin;
        this.diffuse = null;
        this.dust = null;
        this.height = height;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer, Long property, Double softness, Double height, Double cutMin, Double cutMax, Long using) {
        this.ambient = null;
        this.ambientLightColor = null;
        this.bumpLayer = bumpLayer;
        this.cutMax = cutMax;
        this.cutMin = cutMin;
        this.diffuse = null;
        this.dust = null;
        this.height = height;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer, Long property, Double softness, Double height, Double cutMin, Double cutMax, Long using, Double lightIntensity) {
        this.ambient = null;
        this.ambientLightColor = null;
        this.bumpLayer = bumpLayer;
        this.cutMax = cutMax;
        this.cutMin = cutMin;
        this.diffuse = null;
        this.dust = null;
        this.height = height;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer, Long property, Double softness, Double height, Double cutMin, Double cutMax, Long using, Double lightIntensity, Color4 lightColor) {
        this.ambient = null;
        this.ambientLightColor = null;
        this.bumpLayer = bumpLayer;
        this.cutMax = cutMax;
        this.cutMin = cutMin;
        this.diffuse = null;
        this.dust = null;
        this.height = height;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer, Long property, Double softness, Double height, Double cutMin, Double cutMax, Long using, Double lightIntensity, Color4 lightColor, Long lightType) {
        this.ambient = null;
        this.ambientLightColor = null;
        this.bumpLayer = bumpLayer;
        this.cutMax = cutMax;
        this.cutMin = cutMin;
        this.diffuse = null;
        this.dust = null;
        this.height = height;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer, Long property, Double softness, Double height, Double cutMin, Double cutMax, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight) {
        this.ambient = null;
        this.ambientLightColor = null;
        this.bumpLayer = bumpLayer;
        this.cutMax = cutMax;
        this.cutMin = cutMin;
        this.diffuse = null;
        this.dust = null;
        this.height = height;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer, Long property, Double softness, Double height, Double cutMin, Double cutMax, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight, Vector2 lightPosition) {
        this.ambient = null;
        this.ambientLightColor = null;
        this.bumpLayer = bumpLayer;
        this.cutMax = cutMax;
        this.cutMin = cutMin;
        this.diffuse = null;
        this.dust = null;
        this.height = height;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer, Long property, Double softness, Double height, Double cutMin, Double cutMax, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight, Vector2 lightPosition, Double lightDirection) {
        this.ambient = null;
        this.ambientLightColor = null;
        this.bumpLayer = bumpLayer;
        this.cutMax = cutMax;
        this.cutMin = cutMin;
        this.diffuse = null;
        this.dust = null;
        this.height = height;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer, Long property, Double softness, Double height, Double cutMin, Double cutMax, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight, Vector2 lightPosition, Double lightDirection, Color4 ambientLightColor) {
        this.ambient = null;
        this.ambientLightColor = ambientLightColor;
        this.bumpLayer = bumpLayer;
        this.cutMax = cutMax;
        this.cutMin = cutMin;
        this.diffuse = null;
        this.dust = null;
        this.height = height;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer, Long property, Double softness, Double height, Double cutMin, Double cutMax, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight, Vector2 lightPosition, Double lightDirection, Color4 ambientLightColor, Double ambient) {
        this.ambient = ambient;
        this.ambientLightColor = ambientLightColor;
        this.bumpLayer = bumpLayer;
        this.cutMax = cutMax;
        this.cutMin = cutMin;
        this.diffuse = null;
        this.dust = null;
        this.height = height;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer, Long property, Double softness, Double height, Double cutMin, Double cutMax, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight, Vector2 lightPosition, Double lightDirection, Color4 ambientLightColor, Double ambient, Double diffuse) {
        this.ambient = ambient;
        this.ambientLightColor = ambientLightColor;
        this.bumpLayer = bumpLayer;
        this.cutMax = cutMax;
        this.cutMin = cutMin;
        this.diffuse = diffuse;
        this.dust = null;
        this.height = height;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer, Long property, Double softness, Double height, Double cutMin, Double cutMax, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight, Vector2 lightPosition, Double lightDirection, Color4 ambientLightColor, Double ambient, Double diffuse, Double dust) {
        this.ambient = ambient;
        this.ambientLightColor = ambientLightColor;
        this.bumpLayer = bumpLayer;
        this.cutMax = cutMax;
        this.cutMin = cutMin;
        this.diffuse = diffuse;
        this.dust = dust;
        this.height = height;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer, Long property, Double softness, Double height, Double cutMin, Double cutMax, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight, Vector2 lightPosition, Double lightDirection, Color4 ambientLightColor, Double ambient, Double diffuse, Double dust, Double specular) {
        this.ambient = ambient;
        this.ambientLightColor = ambientLightColor;
        this.bumpLayer = bumpLayer;
        this.cutMax = cutMax;
        this.cutMin = cutMin;
        this.diffuse = diffuse;
        this.dust = dust;
        this.height = height;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer, Long property, Double softness, Double height, Double cutMin, Double cutMax, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight, Vector2 lightPosition, Double lightDirection, Color4 ambientLightColor, Double ambient, Double diffuse, Double dust, Double specular, Double roughness) {
        this.ambient = ambient;
        this.ambientLightColor = ambientLightColor;
        this.bumpLayer = bumpLayer;
        this.cutMax = cutMax;
        this.cutMin = cutMin;
        this.diffuse = diffuse;
        this.dust = dust;
        this.height = height;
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
     * Creates options for `CreatePlasticShadingOptions` with positional values.
     */
    public CreatePlasticShadingOptions(Integer bumpLayer, Long property, Double softness, Double height, Double cutMin, Double cutMax, Long using, Double lightIntensity, Color4 lightColor, Long lightType, Double lightHeight, Vector2 lightPosition, Double lightDirection, Color4 ambientLightColor, Double ambient, Double diffuse, Double dust, Double specular, Double roughness, Double metal) {
        this.ambient = ambient;
        this.ambientLightColor = ambientLightColor;
        this.bumpLayer = bumpLayer;
        this.cutMax = cutMax;
        this.cutMin = cutMin;
        this.diffuse = diffuse;
        this.dust = dust;
        this.height = height;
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
     * Builder for {@link CreatePlasticShadingOptions}.
     */
    public static final class Builder {
        private Double ambient;
        private Color4 ambientLightColor;
        private Integer bumpLayer;
        private Double cutMax;
        private Double cutMin;
        private Double diffuse;
        private Double dust;
        private Double height;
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
         * Ambient Light Color.
         */
        public Builder ambientLightColor(Color4 value) {
            this.ambientLightColor = value;
            return this;
        }

        /**
         * Bump Layer.
         */
        public Builder bumpLayer(Integer value) {
            this.bumpLayer = value;
            return this;
        }

        /**
         * Cut Max [range 0..100].
         */
        public Builder cutMax(Double value) {
            this.cutMax = value;
            return this;
        }

        /**
         * Cut Min [range 0..100].
         */
        public Builder cutMin(Double value) {
            this.cutMin = value;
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
         * Dust [range 0..100].
         */
        public Builder dust(Double value) {
            this.dust = value;
            return this;
        }

        /**
         * Height [range -100..100].
         */
        public Builder height(Double value) {
            this.height = value;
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
         * Light Height [range -100..100].
         */
        public Builder lightHeight(Double value) {
            this.lightHeight = value;
            return this;
        }

        /**
         * Light Intensity [range 0..400].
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
         * Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness).
         */
        public Builder property(Long value) {
            this.property = value;
            return this;
        }

        /**
         * Roughness [range 0.001..0.5].
         */
        public Builder roughness(Double value) {
            this.roughness = value;
            return this;
        }

        /**
         * Softness [range 0..200].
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
        public CreatePlasticShadingOptions build() {
            return new CreatePlasticShadingOptions(this);
        }
    }
}
