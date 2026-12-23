package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Surface Spotlight` Perspective effect.
 */
public final class CreateSurfaceSpotlightOptions {
    /**
     * Color.
     */
    public final Color4 color;
    /**
     * Cone Angle [range 0.1..89.9].
     */
    public final Double coneAngle;
    /**
     * Edge Softness [range 0..100].
     */
    public final Double edgeSoftness;
    /**
     * From.
     */
    public final Vector2 from;
    /**
     * Gel Layer.
     */
    public final Integer gelLayer;
    /**
     * Height [range 0..1000].
     */
    public final Double height;
    /**
     * Intensity [range 0..400].
     */
    public final Double intensity;
    /**
     * Render (0: Light, 1: Light Only).
     */
    public final Long render;
    /**
     * To.
     */
    public final Vector2 to;

    private CreateSurfaceSpotlightOptions(Builder builder) {
        this.color = builder.color;
        this.coneAngle = builder.coneAngle;
        this.edgeSoftness = builder.edgeSoftness;
        this.from = builder.from;
        this.gelLayer = builder.gelLayer;
        this.height = builder.height;
        this.intensity = builder.intensity;
        this.render = builder.render;
        this.to = builder.to;
    }

    /**
     * Creates options for `CreateSurfaceSpotlightOptions` with positional values.
     */
    public CreateSurfaceSpotlightOptions() {
        this.color = null;
        this.coneAngle = null;
        this.edgeSoftness = null;
        this.from = null;
        this.gelLayer = null;
        this.height = null;
        this.intensity = null;
        this.render = null;
        this.to = null;
    }

    /**
     * Creates options for `CreateSurfaceSpotlightOptions` with positional values.
     */
    public CreateSurfaceSpotlightOptions(Vector2 from) {
        this.color = null;
        this.coneAngle = null;
        this.edgeSoftness = null;
        this.from = from;
        this.gelLayer = null;
        this.height = null;
        this.intensity = null;
        this.render = null;
        this.to = null;
    }

    /**
     * Creates options for `CreateSurfaceSpotlightOptions` with positional values.
     */
    public CreateSurfaceSpotlightOptions(Vector2 from, Vector2 to) {
        this.color = null;
        this.coneAngle = null;
        this.edgeSoftness = null;
        this.from = from;
        this.gelLayer = null;
        this.height = null;
        this.intensity = null;
        this.render = null;
        this.to = to;
    }

    /**
     * Creates options for `CreateSurfaceSpotlightOptions` with positional values.
     */
    public CreateSurfaceSpotlightOptions(Vector2 from, Vector2 to, Double height) {
        this.color = null;
        this.coneAngle = null;
        this.edgeSoftness = null;
        this.from = from;
        this.gelLayer = null;
        this.height = height;
        this.intensity = null;
        this.render = null;
        this.to = to;
    }

    /**
     * Creates options for `CreateSurfaceSpotlightOptions` with positional values.
     */
    public CreateSurfaceSpotlightOptions(Vector2 from, Vector2 to, Double height, Double coneAngle) {
        this.color = null;
        this.coneAngle = coneAngle;
        this.edgeSoftness = null;
        this.from = from;
        this.gelLayer = null;
        this.height = height;
        this.intensity = null;
        this.render = null;
        this.to = to;
    }

    /**
     * Creates options for `CreateSurfaceSpotlightOptions` with positional values.
     */
    public CreateSurfaceSpotlightOptions(Vector2 from, Vector2 to, Double height, Double coneAngle, Double edgeSoftness) {
        this.color = null;
        this.coneAngle = coneAngle;
        this.edgeSoftness = edgeSoftness;
        this.from = from;
        this.gelLayer = null;
        this.height = height;
        this.intensity = null;
        this.render = null;
        this.to = to;
    }

    /**
     * Creates options for `CreateSurfaceSpotlightOptions` with positional values.
     */
    public CreateSurfaceSpotlightOptions(Vector2 from, Vector2 to, Double height, Double coneAngle, Double edgeSoftness, Color4 color) {
        this.color = color;
        this.coneAngle = coneAngle;
        this.edgeSoftness = edgeSoftness;
        this.from = from;
        this.gelLayer = null;
        this.height = height;
        this.intensity = null;
        this.render = null;
        this.to = to;
    }

    /**
     * Creates options for `CreateSurfaceSpotlightOptions` with positional values.
     */
    public CreateSurfaceSpotlightOptions(Vector2 from, Vector2 to, Double height, Double coneAngle, Double edgeSoftness, Color4 color, Double intensity) {
        this.color = color;
        this.coneAngle = coneAngle;
        this.edgeSoftness = edgeSoftness;
        this.from = from;
        this.gelLayer = null;
        this.height = height;
        this.intensity = intensity;
        this.render = null;
        this.to = to;
    }

    /**
     * Creates options for `CreateSurfaceSpotlightOptions` with positional values.
     */
    public CreateSurfaceSpotlightOptions(Vector2 from, Vector2 to, Double height, Double coneAngle, Double edgeSoftness, Color4 color, Double intensity, Long render) {
        this.color = color;
        this.coneAngle = coneAngle;
        this.edgeSoftness = edgeSoftness;
        this.from = from;
        this.gelLayer = null;
        this.height = height;
        this.intensity = intensity;
        this.render = render;
        this.to = to;
    }

    /**
     * Creates options for `CreateSurfaceSpotlightOptions` with positional values.
     */
    public CreateSurfaceSpotlightOptions(Vector2 from, Vector2 to, Double height, Double coneAngle, Double edgeSoftness, Color4 color, Double intensity, Long render, Integer gelLayer) {
        this.color = color;
        this.coneAngle = coneAngle;
        this.edgeSoftness = edgeSoftness;
        this.from = from;
        this.gelLayer = gelLayer;
        this.height = height;
        this.intensity = intensity;
        this.render = render;
        this.to = to;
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
     * Builder for {@link CreateSurfaceSpotlightOptions}.
     */
    public static final class Builder {
        private Color4 color;
        private Double coneAngle;
        private Double edgeSoftness;
        private Vector2 from;
        private Integer gelLayer;
        private Double height;
        private Double intensity;
        private Long render;
        private Vector2 to;

        /**
         * Color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * Cone Angle [range 0.1..89.9].
         */
        public Builder coneAngle(Double value) {
            this.coneAngle = value;
            return this;
        }

        /**
         * Edge Softness [range 0..100].
         */
        public Builder edgeSoftness(Double value) {
            this.edgeSoftness = value;
            return this;
        }

        /**
         * From.
         */
        public Builder from(Vector2 value) {
            this.from = value;
            return this;
        }

        /**
         * Gel Layer.
         */
        public Builder gelLayer(Integer value) {
            this.gelLayer = value;
            return this;
        }

        /**
         * Height [range 0..1000].
         */
        public Builder height(Double value) {
            this.height = value;
            return this;
        }

        /**
         * Intensity [range 0..400].
         */
        public Builder intensity(Double value) {
            this.intensity = value;
            return this;
        }

        /**
         * Render (0: Light, 1: Light Only).
         */
        public Builder render(Long value) {
            this.render = value;
            return this;
        }

        /**
         * To.
         */
        public Builder to(Vector2 value) {
            this.to = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateSurfaceSpotlightOptions build() {
            return new CreateSurfaceSpotlightOptions(this);
        }
    }
}
