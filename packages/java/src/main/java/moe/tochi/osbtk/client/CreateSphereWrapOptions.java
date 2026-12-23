package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Sphere Wrap` Perspective effect.
 */
public final class CreateSphereWrapOptions {
    /**
     * Ambient [range 0..200].
     */
    public final Double ambient;
    /**
     * Diffuse [range 0..200].
     */
    public final Double diffuse;
    /**
     * Internal Shadows [range 0..100].
     */
    public final Double internalShadows;
    /**
     * Light Color.
     */
    public final Color4 lightColor;
    /**
     * Light Direction.
     */
    public final Double lightDirection;
    /**
     * Light Height [range -90..90].
     */
    public final Double lightHeight;
    /**
     * Light Intensity [range 0..400].
     */
    public final Double lightIntensity;
    /**
     * Metal [range 0..100].
     */
    public final Double metal;
    /**
     * Offset.
     */
    public final Vector2 offset;
    /**
     * Radius [range 0..4000].
     */
    public final Double radius;
    /**
     * Reflection Map.
     */
    public final Integer reflectionMap;
    /**
     * Reflective [range 0..100].
     */
    public final Double reflective;
    /**
     * Render (0: Full, 1: Outside, 2: Inside).
     */
    public final Long render;
    /**
     * Rotation Order (0: X, Y, Z, 1: X, Z, Y, 2: Y, X, Z, 3: Y, Z, X, 4: Z, X, Y, 5: Z, Y, X).
     */
    public final Long rotationOrder;
    /**
     * Rotation X.
     */
    public final Double rotationX;
    /**
     * Rotation Y.
     */
    public final Double rotationY;
    /**
     * Rotation Z.
     */
    public final Double rotationZ;
    /**
     * Roughness [range 0.001..0.5].
     */
    public final Double roughness;
    /**
     * Specular [range 0..200].
     */
    public final Double specular;
    /**
     * Transparency Falloff [range 0..100].
     */
    public final Double transparencyFalloff;

    private CreateSphereWrapOptions(Builder builder) {
        this.ambient = builder.ambient;
        this.diffuse = builder.diffuse;
        this.internalShadows = builder.internalShadows;
        this.lightColor = builder.lightColor;
        this.lightDirection = builder.lightDirection;
        this.lightHeight = builder.lightHeight;
        this.lightIntensity = builder.lightIntensity;
        this.metal = builder.metal;
        this.offset = builder.offset;
        this.radius = builder.radius;
        this.reflectionMap = builder.reflectionMap;
        this.reflective = builder.reflective;
        this.render = builder.render;
        this.rotationOrder = builder.rotationOrder;
        this.rotationX = builder.rotationX;
        this.rotationY = builder.rotationY;
        this.rotationZ = builder.rotationZ;
        this.roughness = builder.roughness;
        this.specular = builder.specular;
        this.transparencyFalloff = builder.transparencyFalloff;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions() {
        this.ambient = null;
        this.diffuse = null;
        this.internalShadows = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.metal = null;
        this.offset = null;
        this.radius = null;
        this.reflectionMap = null;
        this.reflective = null;
        this.render = null;
        this.rotationOrder = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.roughness = null;
        this.specular = null;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius) {
        this.ambient = null;
        this.diffuse = null;
        this.internalShadows = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.metal = null;
        this.offset = null;
        this.radius = radius;
        this.reflectionMap = null;
        this.reflective = null;
        this.render = null;
        this.rotationOrder = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.roughness = null;
        this.specular = null;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius, Vector2 offset) {
        this.ambient = null;
        this.diffuse = null;
        this.internalShadows = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.metal = null;
        this.offset = offset;
        this.radius = radius;
        this.reflectionMap = null;
        this.reflective = null;
        this.render = null;
        this.rotationOrder = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.roughness = null;
        this.specular = null;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius, Vector2 offset, Double rotationX) {
        this.ambient = null;
        this.diffuse = null;
        this.internalShadows = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.metal = null;
        this.offset = offset;
        this.radius = radius;
        this.reflectionMap = null;
        this.reflective = null;
        this.render = null;
        this.rotationOrder = null;
        this.rotationX = rotationX;
        this.rotationY = null;
        this.rotationZ = null;
        this.roughness = null;
        this.specular = null;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius, Vector2 offset, Double rotationX, Double rotationY) {
        this.ambient = null;
        this.diffuse = null;
        this.internalShadows = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.metal = null;
        this.offset = offset;
        this.radius = radius;
        this.reflectionMap = null;
        this.reflective = null;
        this.render = null;
        this.rotationOrder = null;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = null;
        this.roughness = null;
        this.specular = null;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius, Vector2 offset, Double rotationX, Double rotationY, Double rotationZ) {
        this.ambient = null;
        this.diffuse = null;
        this.internalShadows = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.metal = null;
        this.offset = offset;
        this.radius = radius;
        this.reflectionMap = null;
        this.reflective = null;
        this.render = null;
        this.rotationOrder = null;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = null;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius, Vector2 offset, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder) {
        this.ambient = null;
        this.diffuse = null;
        this.internalShadows = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.metal = null;
        this.offset = offset;
        this.radius = radius;
        this.reflectionMap = null;
        this.reflective = null;
        this.render = null;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = null;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius, Vector2 offset, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render) {
        this.ambient = null;
        this.diffuse = null;
        this.internalShadows = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.metal = null;
        this.offset = offset;
        this.radius = radius;
        this.reflectionMap = null;
        this.reflective = null;
        this.render = render;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = null;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius, Vector2 offset, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity) {
        this.ambient = null;
        this.diffuse = null;
        this.internalShadows = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = lightIntensity;
        this.metal = null;
        this.offset = offset;
        this.radius = radius;
        this.reflectionMap = null;
        this.reflective = null;
        this.render = render;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = null;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius, Vector2 offset, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor) {
        this.ambient = null;
        this.diffuse = null;
        this.internalShadows = null;
        this.lightColor = lightColor;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = lightIntensity;
        this.metal = null;
        this.offset = offset;
        this.radius = radius;
        this.reflectionMap = null;
        this.reflective = null;
        this.render = render;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = null;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius, Vector2 offset, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight) {
        this.ambient = null;
        this.diffuse = null;
        this.internalShadows = null;
        this.lightColor = lightColor;
        this.lightDirection = null;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.metal = null;
        this.offset = offset;
        this.radius = radius;
        this.reflectionMap = null;
        this.reflective = null;
        this.render = render;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = null;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius, Vector2 offset, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight, Double lightDirection) {
        this.ambient = null;
        this.diffuse = null;
        this.internalShadows = null;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.metal = null;
        this.offset = offset;
        this.radius = radius;
        this.reflectionMap = null;
        this.reflective = null;
        this.render = render;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = null;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius, Vector2 offset, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight, Double lightDirection, Double ambient) {
        this.ambient = ambient;
        this.diffuse = null;
        this.internalShadows = null;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.metal = null;
        this.offset = offset;
        this.radius = radius;
        this.reflectionMap = null;
        this.reflective = null;
        this.render = render;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = null;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius, Vector2 offset, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight, Double lightDirection, Double ambient, Double diffuse) {
        this.ambient = ambient;
        this.diffuse = diffuse;
        this.internalShadows = null;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.metal = null;
        this.offset = offset;
        this.radius = radius;
        this.reflectionMap = null;
        this.reflective = null;
        this.render = render;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = null;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius, Vector2 offset, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight, Double lightDirection, Double ambient, Double diffuse, Double specular) {
        this.ambient = ambient;
        this.diffuse = diffuse;
        this.internalShadows = null;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.metal = null;
        this.offset = offset;
        this.radius = radius;
        this.reflectionMap = null;
        this.reflective = null;
        this.render = render;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = specular;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius, Vector2 offset, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight, Double lightDirection, Double ambient, Double diffuse, Double specular, Double roughness) {
        this.ambient = ambient;
        this.diffuse = diffuse;
        this.internalShadows = null;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.metal = null;
        this.offset = offset;
        this.radius = radius;
        this.reflectionMap = null;
        this.reflective = null;
        this.render = render;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = roughness;
        this.specular = specular;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius, Vector2 offset, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight, Double lightDirection, Double ambient, Double diffuse, Double specular, Double roughness, Double metal) {
        this.ambient = ambient;
        this.diffuse = diffuse;
        this.internalShadows = null;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.metal = metal;
        this.offset = offset;
        this.radius = radius;
        this.reflectionMap = null;
        this.reflective = null;
        this.render = render;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = roughness;
        this.specular = specular;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius, Vector2 offset, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight, Double lightDirection, Double ambient, Double diffuse, Double specular, Double roughness, Double metal, Double reflective) {
        this.ambient = ambient;
        this.diffuse = diffuse;
        this.internalShadows = null;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.metal = metal;
        this.offset = offset;
        this.radius = radius;
        this.reflectionMap = null;
        this.reflective = reflective;
        this.render = render;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = roughness;
        this.specular = specular;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius, Vector2 offset, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight, Double lightDirection, Double ambient, Double diffuse, Double specular, Double roughness, Double metal, Double reflective, Integer reflectionMap) {
        this.ambient = ambient;
        this.diffuse = diffuse;
        this.internalShadows = null;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.metal = metal;
        this.offset = offset;
        this.radius = radius;
        this.reflectionMap = reflectionMap;
        this.reflective = reflective;
        this.render = render;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = roughness;
        this.specular = specular;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius, Vector2 offset, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight, Double lightDirection, Double ambient, Double diffuse, Double specular, Double roughness, Double metal, Double reflective, Integer reflectionMap, Double internalShadows) {
        this.ambient = ambient;
        this.diffuse = diffuse;
        this.internalShadows = internalShadows;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.metal = metal;
        this.offset = offset;
        this.radius = radius;
        this.reflectionMap = reflectionMap;
        this.reflective = reflective;
        this.render = render;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = roughness;
        this.specular = specular;
        this.transparencyFalloff = null;
    }

    /**
     * Creates options for `CreateSphereWrapOptions` with positional values.
     */
    public CreateSphereWrapOptions(Double radius, Vector2 offset, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight, Double lightDirection, Double ambient, Double diffuse, Double specular, Double roughness, Double metal, Double reflective, Integer reflectionMap, Double internalShadows, Double transparencyFalloff) {
        this.ambient = ambient;
        this.diffuse = diffuse;
        this.internalShadows = internalShadows;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.metal = metal;
        this.offset = offset;
        this.radius = radius;
        this.reflectionMap = reflectionMap;
        this.reflective = reflective;
        this.render = render;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = roughness;
        this.specular = specular;
        this.transparencyFalloff = transparencyFalloff;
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
     * Builder for {@link CreateSphereWrapOptions}.
     */
    public static final class Builder {
        private Double ambient;
        private Double diffuse;
        private Double internalShadows;
        private Color4 lightColor;
        private Double lightDirection;
        private Double lightHeight;
        private Double lightIntensity;
        private Double metal;
        private Vector2 offset;
        private Double radius;
        private Integer reflectionMap;
        private Double reflective;
        private Long render;
        private Long rotationOrder;
        private Double rotationX;
        private Double rotationY;
        private Double rotationZ;
        private Double roughness;
        private Double specular;
        private Double transparencyFalloff;

        /**
         * Ambient [range 0..200].
         */
        public Builder ambient(Double value) {
            this.ambient = value;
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
         * Internal Shadows [range 0..100].
         */
        public Builder internalShadows(Double value) {
            this.internalShadows = value;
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
         * Light Height [range -90..90].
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
         * Metal [range 0..100].
         */
        public Builder metal(Double value) {
            this.metal = value;
            return this;
        }

        /**
         * Offset.
         */
        public Builder offset(Vector2 value) {
            this.offset = value;
            return this;
        }

        /**
         * Radius [range 0..4000].
         */
        public Builder radius(Double value) {
            this.radius = value;
            return this;
        }

        /**
         * Reflection Map.
         */
        public Builder reflectionMap(Integer value) {
            this.reflectionMap = value;
            return this;
        }

        /**
         * Reflective [range 0..100].
         */
        public Builder reflective(Double value) {
            this.reflective = value;
            return this;
        }

        /**
         * Render (0: Full, 1: Outside, 2: Inside).
         */
        public Builder render(Long value) {
            this.render = value;
            return this;
        }

        /**
         * Rotation Order (0: X, Y, Z, 1: X, Z, Y, 2: Y, X, Z, 3: Y, Z, X, 4: Z, X, Y, 5: Z, Y, X).
         */
        public Builder rotationOrder(Long value) {
            this.rotationOrder = value;
            return this;
        }

        /**
         * Rotation X.
         */
        public Builder rotationX(Double value) {
            this.rotationX = value;
            return this;
        }

        /**
         * Rotation Y.
         */
        public Builder rotationY(Double value) {
            this.rotationY = value;
            return this;
        }

        /**
         * Rotation Z.
         */
        public Builder rotationZ(Double value) {
            this.rotationZ = value;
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
         * Specular [range 0..200].
         */
        public Builder specular(Double value) {
            this.specular = value;
            return this;
        }

        /**
         * Transparency Falloff [range 0..100].
         */
        public Builder transparencyFalloff(Double value) {
            this.transparencyFalloff = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateSphereWrapOptions build() {
            return new CreateSphereWrapOptions(this);
        }
    }
}
