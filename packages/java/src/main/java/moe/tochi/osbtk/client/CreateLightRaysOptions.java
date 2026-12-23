package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Light Rays` Generate effect.
 */
public final class CreateLightRaysOptions {
    /**
     * Allow Brightening.
     */
    public final Boolean allowBrightening;
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Color.
     */
    public final Color4 color;
    /**
     * Color from Source.
     */
    public final Boolean colorFromSource;
    /**
     * Direction (0: Away From Center, 1: Toward Center).
     */
    public final Long direction;
    /**
     * Intensity [range 0..600].
     */
    public final Double intensity;
    /**
     * Radius [range 0..4000].
     */
    public final Double radius;
    /**
     * Shape (0: Round, 1: Square).
     */
    public final Long shape;
    /**
     * Transfer Mode (0: Add, 1: Lighten, 2: Screen, 3: None).
     */
    public final Long transferMode;
    /**
     * Warp Softness [range 0..400].
     */
    public final Double warpSoftness;

    private CreateLightRaysOptions(Builder builder) {
        this.allowBrightening = builder.allowBrightening;
        this.center = builder.center;
        this.color = builder.color;
        this.colorFromSource = builder.colorFromSource;
        this.direction = builder.direction;
        this.intensity = builder.intensity;
        this.radius = builder.radius;
        this.shape = builder.shape;
        this.transferMode = builder.transferMode;
        this.warpSoftness = builder.warpSoftness;
    }

    /**
     * Creates options for `CreateLightRaysOptions` with positional values.
     */
    public CreateLightRaysOptions() {
        this.allowBrightening = null;
        this.center = null;
        this.color = null;
        this.colorFromSource = null;
        this.direction = null;
        this.intensity = null;
        this.radius = null;
        this.shape = null;
        this.transferMode = null;
        this.warpSoftness = null;
    }

    /**
     * Creates options for `CreateLightRaysOptions` with positional values.
     */
    public CreateLightRaysOptions(Double intensity) {
        this.allowBrightening = null;
        this.center = null;
        this.color = null;
        this.colorFromSource = null;
        this.direction = null;
        this.intensity = intensity;
        this.radius = null;
        this.shape = null;
        this.transferMode = null;
        this.warpSoftness = null;
    }

    /**
     * Creates options for `CreateLightRaysOptions` with positional values.
     */
    public CreateLightRaysOptions(Double intensity, Vector2 center) {
        this.allowBrightening = null;
        this.center = center;
        this.color = null;
        this.colorFromSource = null;
        this.direction = null;
        this.intensity = intensity;
        this.radius = null;
        this.shape = null;
        this.transferMode = null;
        this.warpSoftness = null;
    }

    /**
     * Creates options for `CreateLightRaysOptions` with positional values.
     */
    public CreateLightRaysOptions(Double intensity, Vector2 center, Double radius) {
        this.allowBrightening = null;
        this.center = center;
        this.color = null;
        this.colorFromSource = null;
        this.direction = null;
        this.intensity = intensity;
        this.radius = radius;
        this.shape = null;
        this.transferMode = null;
        this.warpSoftness = null;
    }

    /**
     * Creates options for `CreateLightRaysOptions` with positional values.
     */
    public CreateLightRaysOptions(Double intensity, Vector2 center, Double radius, Double warpSoftness) {
        this.allowBrightening = null;
        this.center = center;
        this.color = null;
        this.colorFromSource = null;
        this.direction = null;
        this.intensity = intensity;
        this.radius = radius;
        this.shape = null;
        this.transferMode = null;
        this.warpSoftness = warpSoftness;
    }

    /**
     * Creates options for `CreateLightRaysOptions` with positional values.
     */
    public CreateLightRaysOptions(Double intensity, Vector2 center, Double radius, Double warpSoftness, Long shape) {
        this.allowBrightening = null;
        this.center = center;
        this.color = null;
        this.colorFromSource = null;
        this.direction = null;
        this.intensity = intensity;
        this.radius = radius;
        this.shape = shape;
        this.transferMode = null;
        this.warpSoftness = warpSoftness;
    }

    /**
     * Creates options for `CreateLightRaysOptions` with positional values.
     */
    public CreateLightRaysOptions(Double intensity, Vector2 center, Double radius, Double warpSoftness, Long shape, Long direction) {
        this.allowBrightening = null;
        this.center = center;
        this.color = null;
        this.colorFromSource = null;
        this.direction = direction;
        this.intensity = intensity;
        this.radius = radius;
        this.shape = shape;
        this.transferMode = null;
        this.warpSoftness = warpSoftness;
    }

    /**
     * Creates options for `CreateLightRaysOptions` with positional values.
     */
    public CreateLightRaysOptions(Double intensity, Vector2 center, Double radius, Double warpSoftness, Long shape, Long direction, Boolean colorFromSource) {
        this.allowBrightening = null;
        this.center = center;
        this.color = null;
        this.colorFromSource = colorFromSource;
        this.direction = direction;
        this.intensity = intensity;
        this.radius = radius;
        this.shape = shape;
        this.transferMode = null;
        this.warpSoftness = warpSoftness;
    }

    /**
     * Creates options for `CreateLightRaysOptions` with positional values.
     */
    public CreateLightRaysOptions(Double intensity, Vector2 center, Double radius, Double warpSoftness, Long shape, Long direction, Boolean colorFromSource, Boolean allowBrightening) {
        this.allowBrightening = allowBrightening;
        this.center = center;
        this.color = null;
        this.colorFromSource = colorFromSource;
        this.direction = direction;
        this.intensity = intensity;
        this.radius = radius;
        this.shape = shape;
        this.transferMode = null;
        this.warpSoftness = warpSoftness;
    }

    /**
     * Creates options for `CreateLightRaysOptions` with positional values.
     */
    public CreateLightRaysOptions(Double intensity, Vector2 center, Double radius, Double warpSoftness, Long shape, Long direction, Boolean colorFromSource, Boolean allowBrightening, Color4 color) {
        this.allowBrightening = allowBrightening;
        this.center = center;
        this.color = color;
        this.colorFromSource = colorFromSource;
        this.direction = direction;
        this.intensity = intensity;
        this.radius = radius;
        this.shape = shape;
        this.transferMode = null;
        this.warpSoftness = warpSoftness;
    }

    /**
     * Creates options for `CreateLightRaysOptions` with positional values.
     */
    public CreateLightRaysOptions(Double intensity, Vector2 center, Double radius, Double warpSoftness, Long shape, Long direction, Boolean colorFromSource, Boolean allowBrightening, Color4 color, Long transferMode) {
        this.allowBrightening = allowBrightening;
        this.center = center;
        this.color = color;
        this.colorFromSource = colorFromSource;
        this.direction = direction;
        this.intensity = intensity;
        this.radius = radius;
        this.shape = shape;
        this.transferMode = transferMode;
        this.warpSoftness = warpSoftness;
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
     * Builder for {@link CreateLightRaysOptions}.
     */
    public static final class Builder {
        private Boolean allowBrightening;
        private Vector2 center;
        private Color4 color;
        private Boolean colorFromSource;
        private Long direction;
        private Double intensity;
        private Double radius;
        private Long shape;
        private Long transferMode;
        private Double warpSoftness;

        /**
         * Allow Brightening.
         */
        public Builder allowBrightening(Boolean value) {
            this.allowBrightening = value;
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
         * Color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * Color from Source.
         */
        public Builder colorFromSource(Boolean value) {
            this.colorFromSource = value;
            return this;
        }

        /**
         * Direction (0: Away From Center, 1: Toward Center).
         */
        public Builder direction(Long value) {
            this.direction = value;
            return this;
        }

        /**
         * Intensity [range 0..600].
         */
        public Builder intensity(Double value) {
            this.intensity = value;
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
         * Shape (0: Round, 1: Square).
         */
        public Builder shape(Long value) {
            this.shape = value;
            return this;
        }

        /**
         * Transfer Mode (0: Add, 1: Lighten, 2: Screen, 3: None).
         */
        public Builder transferMode(Long value) {
            this.transferMode = value;
            return this;
        }

        /**
         * Warp Softness [range 0..400].
         */
        public Builder warpSoftness(Double value) {
            this.warpSoftness = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateLightRaysOptions build() {
            return new CreateLightRaysOptions(this);
        }
    }
}
