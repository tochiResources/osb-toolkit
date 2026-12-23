package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Cylinder Wrap` Perspective effect.
 */
public final class CreateCylinderWrapOptions {
    /**
     * Ambient [range 0..200].
     */
    public final Double ambient;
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
     * Position.
     */
    public final Vector2 position;
    /**
     * Position Z [range -10000..10000].
     */
    public final Double positionZ;
    /**
     * Radius [range 0..30000].
     */
    public final Double radius;
    /**
     * Render (0: Full, 1: Outside, 2: Inside).
     */
    public final Long render;
    /**
     * Rotation.
     */
    public final Double rotation;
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

    private CreateCylinderWrapOptions(Builder builder) {
        this.ambient = builder.ambient;
        this.diffuse = builder.diffuse;
        this.lightColor = builder.lightColor;
        this.lightDirection = builder.lightDirection;
        this.lightHeight = builder.lightHeight;
        this.lightIntensity = builder.lightIntensity;
        this.metal = builder.metal;
        this.position = builder.position;
        this.positionZ = builder.positionZ;
        this.radius = builder.radius;
        this.render = builder.render;
        this.rotation = builder.rotation;
        this.rotationOrder = builder.rotationOrder;
        this.rotationX = builder.rotationX;
        this.rotationY = builder.rotationY;
        this.rotationZ = builder.rotationZ;
        this.roughness = builder.roughness;
        this.specular = builder.specular;
    }

    /**
     * Creates options for `CreateCylinderWrapOptions` with positional values.
     */
    public CreateCylinderWrapOptions() {
        this.ambient = null;
        this.diffuse = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.metal = null;
        this.position = null;
        this.positionZ = null;
        this.radius = null;
        this.render = null;
        this.rotation = null;
        this.rotationOrder = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.roughness = null;
        this.specular = null;
    }

    /**
     * Creates options for `CreateCylinderWrapOptions` with positional values.
     */
    public CreateCylinderWrapOptions(Double radius) {
        this.ambient = null;
        this.diffuse = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.metal = null;
        this.position = null;
        this.positionZ = null;
        this.radius = radius;
        this.render = null;
        this.rotation = null;
        this.rotationOrder = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.roughness = null;
        this.specular = null;
    }

    /**
     * Creates options for `CreateCylinderWrapOptions` with positional values.
     */
    public CreateCylinderWrapOptions(Double radius, Vector2 position) {
        this.ambient = null;
        this.diffuse = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.metal = null;
        this.position = position;
        this.positionZ = null;
        this.radius = radius;
        this.render = null;
        this.rotation = null;
        this.rotationOrder = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.roughness = null;
        this.specular = null;
    }

    /**
     * Creates options for `CreateCylinderWrapOptions` with positional values.
     */
    public CreateCylinderWrapOptions(Double radius, Vector2 position, Double positionZ) {
        this.ambient = null;
        this.diffuse = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.metal = null;
        this.position = position;
        this.positionZ = positionZ;
        this.radius = radius;
        this.render = null;
        this.rotation = null;
        this.rotationOrder = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.roughness = null;
        this.specular = null;
    }

    /**
     * Creates options for `CreateCylinderWrapOptions` with positional values.
     */
    public CreateCylinderWrapOptions(Double radius, Vector2 position, Double positionZ, Double rotation) {
        this.ambient = null;
        this.diffuse = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.metal = null;
        this.position = position;
        this.positionZ = positionZ;
        this.radius = radius;
        this.render = null;
        this.rotation = rotation;
        this.rotationOrder = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.roughness = null;
        this.specular = null;
    }

    /**
     * Creates options for `CreateCylinderWrapOptions` with positional values.
     */
    public CreateCylinderWrapOptions(Double radius, Vector2 position, Double positionZ, Double rotation, Double rotationX) {
        this.ambient = null;
        this.diffuse = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.metal = null;
        this.position = position;
        this.positionZ = positionZ;
        this.radius = radius;
        this.render = null;
        this.rotation = rotation;
        this.rotationOrder = null;
        this.rotationX = rotationX;
        this.rotationY = null;
        this.rotationZ = null;
        this.roughness = null;
        this.specular = null;
    }

    /**
     * Creates options for `CreateCylinderWrapOptions` with positional values.
     */
    public CreateCylinderWrapOptions(Double radius, Vector2 position, Double positionZ, Double rotation, Double rotationX, Double rotationY) {
        this.ambient = null;
        this.diffuse = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.metal = null;
        this.position = position;
        this.positionZ = positionZ;
        this.radius = radius;
        this.render = null;
        this.rotation = rotation;
        this.rotationOrder = null;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = null;
        this.roughness = null;
        this.specular = null;
    }

    /**
     * Creates options for `CreateCylinderWrapOptions` with positional values.
     */
    public CreateCylinderWrapOptions(Double radius, Vector2 position, Double positionZ, Double rotation, Double rotationX, Double rotationY, Double rotationZ) {
        this.ambient = null;
        this.diffuse = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.metal = null;
        this.position = position;
        this.positionZ = positionZ;
        this.radius = radius;
        this.render = null;
        this.rotation = rotation;
        this.rotationOrder = null;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = null;
    }

    /**
     * Creates options for `CreateCylinderWrapOptions` with positional values.
     */
    public CreateCylinderWrapOptions(Double radius, Vector2 position, Double positionZ, Double rotation, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder) {
        this.ambient = null;
        this.diffuse = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.metal = null;
        this.position = position;
        this.positionZ = positionZ;
        this.radius = radius;
        this.render = null;
        this.rotation = rotation;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = null;
    }

    /**
     * Creates options for `CreateCylinderWrapOptions` with positional values.
     */
    public CreateCylinderWrapOptions(Double radius, Vector2 position, Double positionZ, Double rotation, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render) {
        this.ambient = null;
        this.diffuse = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = null;
        this.metal = null;
        this.position = position;
        this.positionZ = positionZ;
        this.radius = radius;
        this.render = render;
        this.rotation = rotation;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = null;
    }

    /**
     * Creates options for `CreateCylinderWrapOptions` with positional values.
     */
    public CreateCylinderWrapOptions(Double radius, Vector2 position, Double positionZ, Double rotation, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity) {
        this.ambient = null;
        this.diffuse = null;
        this.lightColor = null;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = lightIntensity;
        this.metal = null;
        this.position = position;
        this.positionZ = positionZ;
        this.radius = radius;
        this.render = render;
        this.rotation = rotation;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = null;
    }

    /**
     * Creates options for `CreateCylinderWrapOptions` with positional values.
     */
    public CreateCylinderWrapOptions(Double radius, Vector2 position, Double positionZ, Double rotation, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor) {
        this.ambient = null;
        this.diffuse = null;
        this.lightColor = lightColor;
        this.lightDirection = null;
        this.lightHeight = null;
        this.lightIntensity = lightIntensity;
        this.metal = null;
        this.position = position;
        this.positionZ = positionZ;
        this.radius = radius;
        this.render = render;
        this.rotation = rotation;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = null;
    }

    /**
     * Creates options for `CreateCylinderWrapOptions` with positional values.
     */
    public CreateCylinderWrapOptions(Double radius, Vector2 position, Double positionZ, Double rotation, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight) {
        this.ambient = null;
        this.diffuse = null;
        this.lightColor = lightColor;
        this.lightDirection = null;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.metal = null;
        this.position = position;
        this.positionZ = positionZ;
        this.radius = radius;
        this.render = render;
        this.rotation = rotation;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = null;
    }

    /**
     * Creates options for `CreateCylinderWrapOptions` with positional values.
     */
    public CreateCylinderWrapOptions(Double radius, Vector2 position, Double positionZ, Double rotation, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight, Double lightDirection) {
        this.ambient = null;
        this.diffuse = null;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.metal = null;
        this.position = position;
        this.positionZ = positionZ;
        this.radius = radius;
        this.render = render;
        this.rotation = rotation;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = null;
    }

    /**
     * Creates options for `CreateCylinderWrapOptions` with positional values.
     */
    public CreateCylinderWrapOptions(Double radius, Vector2 position, Double positionZ, Double rotation, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight, Double lightDirection, Double ambient) {
        this.ambient = ambient;
        this.diffuse = null;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.metal = null;
        this.position = position;
        this.positionZ = positionZ;
        this.radius = radius;
        this.render = render;
        this.rotation = rotation;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = null;
    }

    /**
     * Creates options for `CreateCylinderWrapOptions` with positional values.
     */
    public CreateCylinderWrapOptions(Double radius, Vector2 position, Double positionZ, Double rotation, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight, Double lightDirection, Double ambient, Double diffuse) {
        this.ambient = ambient;
        this.diffuse = diffuse;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.metal = null;
        this.position = position;
        this.positionZ = positionZ;
        this.radius = radius;
        this.render = render;
        this.rotation = rotation;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = null;
    }

    /**
     * Creates options for `CreateCylinderWrapOptions` with positional values.
     */
    public CreateCylinderWrapOptions(Double radius, Vector2 position, Double positionZ, Double rotation, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight, Double lightDirection, Double ambient, Double diffuse, Double specular) {
        this.ambient = ambient;
        this.diffuse = diffuse;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.metal = null;
        this.position = position;
        this.positionZ = positionZ;
        this.radius = radius;
        this.render = render;
        this.rotation = rotation;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = null;
        this.specular = specular;
    }

    /**
     * Creates options for `CreateCylinderWrapOptions` with positional values.
     */
    public CreateCylinderWrapOptions(Double radius, Vector2 position, Double positionZ, Double rotation, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight, Double lightDirection, Double ambient, Double diffuse, Double specular, Double roughness) {
        this.ambient = ambient;
        this.diffuse = diffuse;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.metal = null;
        this.position = position;
        this.positionZ = positionZ;
        this.radius = radius;
        this.render = render;
        this.rotation = rotation;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = roughness;
        this.specular = specular;
    }

    /**
     * Creates options for `CreateCylinderWrapOptions` with positional values.
     */
    public CreateCylinderWrapOptions(Double radius, Vector2 position, Double positionZ, Double rotation, Double rotationX, Double rotationY, Double rotationZ, Long rotationOrder, Long render, Double lightIntensity, Color4 lightColor, Double lightHeight, Double lightDirection, Double ambient, Double diffuse, Double specular, Double roughness, Double metal) {
        this.ambient = ambient;
        this.diffuse = diffuse;
        this.lightColor = lightColor;
        this.lightDirection = lightDirection;
        this.lightHeight = lightHeight;
        this.lightIntensity = lightIntensity;
        this.metal = metal;
        this.position = position;
        this.positionZ = positionZ;
        this.radius = radius;
        this.render = render;
        this.rotation = rotation;
        this.rotationOrder = rotationOrder;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.roughness = roughness;
        this.specular = specular;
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
     * Builder for {@link CreateCylinderWrapOptions}.
     */
    public static final class Builder {
        private Double ambient;
        private Double diffuse;
        private Color4 lightColor;
        private Double lightDirection;
        private Double lightHeight;
        private Double lightIntensity;
        private Double metal;
        private Vector2 position;
        private Double positionZ;
        private Double radius;
        private Long render;
        private Double rotation;
        private Long rotationOrder;
        private Double rotationX;
        private Double rotationY;
        private Double rotationZ;
        private Double roughness;
        private Double specular;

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
         * Position.
         */
        public Builder position(Vector2 value) {
            this.position = value;
            return this;
        }

        /**
         * Position Z [range -10000..10000].
         */
        public Builder positionZ(Double value) {
            this.positionZ = value;
            return this;
        }

        /**
         * Radius [range 0..30000].
         */
        public Builder radius(Double value) {
            this.radius = value;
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
         * Rotation.
         */
        public Builder rotation(Double value) {
            this.rotation = value;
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
         * Builds the options.
         *
         * @return the built options
         */
        public CreateCylinderWrapOptions build() {
            return new CreateCylinderWrapOptions(this);
        }
    }
}
