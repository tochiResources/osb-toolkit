package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Circle` Generate effect.
 */
public final class CreateCircleOptions {
    /**
     * Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).
     */
    public final Long blendingMode;
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Color.
     */
    public final Color4 color;
    /**
     * Edge (0: None, 1: Edge Radius, 2: Thickness, 3: Thickness * Radius, 4: Thickness & Feather * Radius).
     */
    public final Long edge;
    /**
     * Edge Radius [range 0..4000].
     */
    public final Double edgeRadius;
    /**
     * Feather Outer Edge [range 0..1000].
     */
    public final Double featherFeather;
    /**
     * Feather Inner Edge [range 0..1000].
     */
    public final Double featherFeatherInner;
    /**
     * Invert Circle.
     */
    public final Boolean invert;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * Radius [range 0..4000].
     */
    public final Double radius;
    /**
     * Thickness [range 0..4000].
     */
    public final Double thickness;

    private CreateCircleOptions(Builder builder) {
        this.blendingMode = builder.blendingMode;
        this.center = builder.center;
        this.color = builder.color;
        this.edge = builder.edge;
        this.edgeRadius = builder.edgeRadius;
        this.featherFeather = builder.featherFeather;
        this.featherFeatherInner = builder.featherFeatherInner;
        this.invert = builder.invert;
        this.opacity = builder.opacity;
        this.radius = builder.radius;
        this.thickness = builder.thickness;
    }

    /**
     * Creates options for `CreateCircleOptions` with positional values.
     */
    public CreateCircleOptions() {
        this.blendingMode = null;
        this.center = null;
        this.color = null;
        this.edge = null;
        this.edgeRadius = null;
        this.featherFeather = null;
        this.featherFeatherInner = null;
        this.invert = null;
        this.opacity = null;
        this.radius = null;
        this.thickness = null;
    }

    /**
     * Creates options for `CreateCircleOptions` with positional values.
     */
    public CreateCircleOptions(Vector2 center) {
        this.blendingMode = null;
        this.center = center;
        this.color = null;
        this.edge = null;
        this.edgeRadius = null;
        this.featherFeather = null;
        this.featherFeatherInner = null;
        this.invert = null;
        this.opacity = null;
        this.radius = null;
        this.thickness = null;
    }

    /**
     * Creates options for `CreateCircleOptions` with positional values.
     */
    public CreateCircleOptions(Vector2 center, Double radius) {
        this.blendingMode = null;
        this.center = center;
        this.color = null;
        this.edge = null;
        this.edgeRadius = null;
        this.featherFeather = null;
        this.featherFeatherInner = null;
        this.invert = null;
        this.opacity = null;
        this.radius = radius;
        this.thickness = null;
    }

    /**
     * Creates options for `CreateCircleOptions` with positional values.
     */
    public CreateCircleOptions(Vector2 center, Double radius, Long edge) {
        this.blendingMode = null;
        this.center = center;
        this.color = null;
        this.edge = edge;
        this.edgeRadius = null;
        this.featherFeather = null;
        this.featherFeatherInner = null;
        this.invert = null;
        this.opacity = null;
        this.radius = radius;
        this.thickness = null;
    }

    /**
     * Creates options for `CreateCircleOptions` with positional values.
     */
    public CreateCircleOptions(Vector2 center, Double radius, Long edge, Double edgeRadius) {
        this.blendingMode = null;
        this.center = center;
        this.color = null;
        this.edge = edge;
        this.edgeRadius = edgeRadius;
        this.featherFeather = null;
        this.featherFeatherInner = null;
        this.invert = null;
        this.opacity = null;
        this.radius = radius;
        this.thickness = null;
    }

    /**
     * Creates options for `CreateCircleOptions` with positional values.
     */
    public CreateCircleOptions(Vector2 center, Double radius, Long edge, Double edgeRadius, Double thickness) {
        this.blendingMode = null;
        this.center = center;
        this.color = null;
        this.edge = edge;
        this.edgeRadius = edgeRadius;
        this.featherFeather = null;
        this.featherFeatherInner = null;
        this.invert = null;
        this.opacity = null;
        this.radius = radius;
        this.thickness = thickness;
    }

    /**
     * Creates options for `CreateCircleOptions` with positional values.
     */
    public CreateCircleOptions(Vector2 center, Double radius, Long edge, Double edgeRadius, Double thickness, Double featherFeather) {
        this.blendingMode = null;
        this.center = center;
        this.color = null;
        this.edge = edge;
        this.edgeRadius = edgeRadius;
        this.featherFeather = featherFeather;
        this.featherFeatherInner = null;
        this.invert = null;
        this.opacity = null;
        this.radius = radius;
        this.thickness = thickness;
    }

    /**
     * Creates options for `CreateCircleOptions` with positional values.
     */
    public CreateCircleOptions(Vector2 center, Double radius, Long edge, Double edgeRadius, Double thickness, Double featherFeather, Double featherFeatherInner) {
        this.blendingMode = null;
        this.center = center;
        this.color = null;
        this.edge = edge;
        this.edgeRadius = edgeRadius;
        this.featherFeather = featherFeather;
        this.featherFeatherInner = featherFeatherInner;
        this.invert = null;
        this.opacity = null;
        this.radius = radius;
        this.thickness = thickness;
    }

    /**
     * Creates options for `CreateCircleOptions` with positional values.
     */
    public CreateCircleOptions(Vector2 center, Double radius, Long edge, Double edgeRadius, Double thickness, Double featherFeather, Double featherFeatherInner, Boolean invert) {
        this.blendingMode = null;
        this.center = center;
        this.color = null;
        this.edge = edge;
        this.edgeRadius = edgeRadius;
        this.featherFeather = featherFeather;
        this.featherFeatherInner = featherFeatherInner;
        this.invert = invert;
        this.opacity = null;
        this.radius = radius;
        this.thickness = thickness;
    }

    /**
     * Creates options for `CreateCircleOptions` with positional values.
     */
    public CreateCircleOptions(Vector2 center, Double radius, Long edge, Double edgeRadius, Double thickness, Double featherFeather, Double featherFeatherInner, Boolean invert, Color4 color) {
        this.blendingMode = null;
        this.center = center;
        this.color = color;
        this.edge = edge;
        this.edgeRadius = edgeRadius;
        this.featherFeather = featherFeather;
        this.featherFeatherInner = featherFeatherInner;
        this.invert = invert;
        this.opacity = null;
        this.radius = radius;
        this.thickness = thickness;
    }

    /**
     * Creates options for `CreateCircleOptions` with positional values.
     */
    public CreateCircleOptions(Vector2 center, Double radius, Long edge, Double edgeRadius, Double thickness, Double featherFeather, Double featherFeatherInner, Boolean invert, Color4 color, Double opacity) {
        this.blendingMode = null;
        this.center = center;
        this.color = color;
        this.edge = edge;
        this.edgeRadius = edgeRadius;
        this.featherFeather = featherFeather;
        this.featherFeatherInner = featherFeatherInner;
        this.invert = invert;
        this.opacity = opacity;
        this.radius = radius;
        this.thickness = thickness;
    }

    /**
     * Creates options for `CreateCircleOptions` with positional values.
     */
    public CreateCircleOptions(Vector2 center, Double radius, Long edge, Double edgeRadius, Double thickness, Double featherFeather, Double featherFeatherInner, Boolean invert, Color4 color, Double opacity, Long blendingMode) {
        this.blendingMode = blendingMode;
        this.center = center;
        this.color = color;
        this.edge = edge;
        this.edgeRadius = edgeRadius;
        this.featherFeather = featherFeather;
        this.featherFeatherInner = featherFeatherInner;
        this.invert = invert;
        this.opacity = opacity;
        this.radius = radius;
        this.thickness = thickness;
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
     * Builder for {@link CreateCircleOptions}.
     */
    public static final class Builder {
        private Long blendingMode;
        private Vector2 center;
        private Color4 color;
        private Long edge;
        private Double edgeRadius;
        private Double featherFeather;
        private Double featherFeatherInner;
        private Boolean invert;
        private Double opacity;
        private Double radius;
        private Double thickness;

        /**
         * Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).
         */
        public Builder blendingMode(Long value) {
            this.blendingMode = value;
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
         * Edge (0: None, 1: Edge Radius, 2: Thickness, 3: Thickness * Radius, 4: Thickness & Feather * Radius).
         */
        public Builder edge(Long value) {
            this.edge = value;
            return this;
        }

        /**
         * Edge Radius [range 0..4000].
         */
        public Builder edgeRadius(Double value) {
            this.edgeRadius = value;
            return this;
        }

        /**
         * Feather Outer Edge [range 0..1000].
         */
        public Builder featherFeather(Double value) {
            this.featherFeather = value;
            return this;
        }

        /**
         * Feather Inner Edge [range 0..1000].
         */
        public Builder featherFeatherInner(Double value) {
            this.featherFeatherInner = value;
            return this;
        }

        /**
         * Invert Circle.
         */
        public Builder invert(Boolean value) {
            this.invert = value;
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
         * Radius [range 0..4000].
         */
        public Builder radius(Double value) {
            this.radius = value;
            return this;
        }

        /**
         * Thickness [range 0..4000].
         */
        public Builder thickness(Double value) {
            this.thickness = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateCircleOptions build() {
            return new CreateCircleOptions(this);
        }
    }
}
