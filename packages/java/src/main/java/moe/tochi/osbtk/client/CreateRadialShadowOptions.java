package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Radial Shadow` Perspective effect.
 */
public final class CreateRadialShadowOptions {
    /**
     * Shadow Color.
     */
    public final Color4 color;
    /**
     * Color Influence [range 0..100].
     */
    public final Double colorInfluence;
    /**
     * Light Source.
     */
    public final Vector2 lightSource;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * Projection Distance [range 0..1000].
     */
    public final Double projectionDistance;
    /**
     * Render (0: Regular, 1: Glass Edge).
     */
    public final Long render;
    /**
     * Resize Layer.
     */
    public final Boolean resizeLayer;
    /**
     * Shadow Only.
     */
    public final Boolean shadowOnly;
    /**
     * Softness [range 0..1000].
     */
    public final Double softness;

    private CreateRadialShadowOptions(Builder builder) {
        this.color = builder.color;
        this.colorInfluence = builder.colorInfluence;
        this.lightSource = builder.lightSource;
        this.opacity = builder.opacity;
        this.projectionDistance = builder.projectionDistance;
        this.render = builder.render;
        this.resizeLayer = builder.resizeLayer;
        this.shadowOnly = builder.shadowOnly;
        this.softness = builder.softness;
    }

    /**
     * Creates options for `CreateRadialShadowOptions` with positional values.
     */
    public CreateRadialShadowOptions() {
        this.color = null;
        this.colorInfluence = null;
        this.lightSource = null;
        this.opacity = null;
        this.projectionDistance = null;
        this.render = null;
        this.resizeLayer = null;
        this.shadowOnly = null;
        this.softness = null;
    }

    /**
     * Creates options for `CreateRadialShadowOptions` with positional values.
     */
    public CreateRadialShadowOptions(Color4 color) {
        this.color = color;
        this.colorInfluence = null;
        this.lightSource = null;
        this.opacity = null;
        this.projectionDistance = null;
        this.render = null;
        this.resizeLayer = null;
        this.shadowOnly = null;
        this.softness = null;
    }

    /**
     * Creates options for `CreateRadialShadowOptions` with positional values.
     */
    public CreateRadialShadowOptions(Color4 color, Double opacity) {
        this.color = color;
        this.colorInfluence = null;
        this.lightSource = null;
        this.opacity = opacity;
        this.projectionDistance = null;
        this.render = null;
        this.resizeLayer = null;
        this.shadowOnly = null;
        this.softness = null;
    }

    /**
     * Creates options for `CreateRadialShadowOptions` with positional values.
     */
    public CreateRadialShadowOptions(Color4 color, Double opacity, Vector2 lightSource) {
        this.color = color;
        this.colorInfluence = null;
        this.lightSource = lightSource;
        this.opacity = opacity;
        this.projectionDistance = null;
        this.render = null;
        this.resizeLayer = null;
        this.shadowOnly = null;
        this.softness = null;
    }

    /**
     * Creates options for `CreateRadialShadowOptions` with positional values.
     */
    public CreateRadialShadowOptions(Color4 color, Double opacity, Vector2 lightSource, Double projectionDistance) {
        this.color = color;
        this.colorInfluence = null;
        this.lightSource = lightSource;
        this.opacity = opacity;
        this.projectionDistance = projectionDistance;
        this.render = null;
        this.resizeLayer = null;
        this.shadowOnly = null;
        this.softness = null;
    }

    /**
     * Creates options for `CreateRadialShadowOptions` with positional values.
     */
    public CreateRadialShadowOptions(Color4 color, Double opacity, Vector2 lightSource, Double projectionDistance, Double softness) {
        this.color = color;
        this.colorInfluence = null;
        this.lightSource = lightSource;
        this.opacity = opacity;
        this.projectionDistance = projectionDistance;
        this.render = null;
        this.resizeLayer = null;
        this.shadowOnly = null;
        this.softness = softness;
    }

    /**
     * Creates options for `CreateRadialShadowOptions` with positional values.
     */
    public CreateRadialShadowOptions(Color4 color, Double opacity, Vector2 lightSource, Double projectionDistance, Double softness, Long render) {
        this.color = color;
        this.colorInfluence = null;
        this.lightSource = lightSource;
        this.opacity = opacity;
        this.projectionDistance = projectionDistance;
        this.render = render;
        this.resizeLayer = null;
        this.shadowOnly = null;
        this.softness = softness;
    }

    /**
     * Creates options for `CreateRadialShadowOptions` with positional values.
     */
    public CreateRadialShadowOptions(Color4 color, Double opacity, Vector2 lightSource, Double projectionDistance, Double softness, Long render, Double colorInfluence) {
        this.color = color;
        this.colorInfluence = colorInfluence;
        this.lightSource = lightSource;
        this.opacity = opacity;
        this.projectionDistance = projectionDistance;
        this.render = render;
        this.resizeLayer = null;
        this.shadowOnly = null;
        this.softness = softness;
    }

    /**
     * Creates options for `CreateRadialShadowOptions` with positional values.
     */
    public CreateRadialShadowOptions(Color4 color, Double opacity, Vector2 lightSource, Double projectionDistance, Double softness, Long render, Double colorInfluence, Boolean shadowOnly) {
        this.color = color;
        this.colorInfluence = colorInfluence;
        this.lightSource = lightSource;
        this.opacity = opacity;
        this.projectionDistance = projectionDistance;
        this.render = render;
        this.resizeLayer = null;
        this.shadowOnly = shadowOnly;
        this.softness = softness;
    }

    /**
     * Creates options for `CreateRadialShadowOptions` with positional values.
     */
    public CreateRadialShadowOptions(Color4 color, Double opacity, Vector2 lightSource, Double projectionDistance, Double softness, Long render, Double colorInfluence, Boolean shadowOnly, Boolean resizeLayer) {
        this.color = color;
        this.colorInfluence = colorInfluence;
        this.lightSource = lightSource;
        this.opacity = opacity;
        this.projectionDistance = projectionDistance;
        this.render = render;
        this.resizeLayer = resizeLayer;
        this.shadowOnly = shadowOnly;
        this.softness = softness;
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
     * Builder for {@link CreateRadialShadowOptions}.
     */
    public static final class Builder {
        private Color4 color;
        private Double colorInfluence;
        private Vector2 lightSource;
        private Double opacity;
        private Double projectionDistance;
        private Long render;
        private Boolean resizeLayer;
        private Boolean shadowOnly;
        private Double softness;

        /**
         * Shadow Color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * Color Influence [range 0..100].
         */
        public Builder colorInfluence(Double value) {
            this.colorInfluence = value;
            return this;
        }

        /**
         * Light Source.
         */
        public Builder lightSource(Vector2 value) {
            this.lightSource = value;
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
         * Projection Distance [range 0..1000].
         */
        public Builder projectionDistance(Double value) {
            this.projectionDistance = value;
            return this;
        }

        /**
         * Render (0: Regular, 1: Glass Edge).
         */
        public Builder render(Long value) {
            this.render = value;
            return this;
        }

        /**
         * Resize Layer.
         */
        public Builder resizeLayer(Boolean value) {
            this.resizeLayer = value;
            return this;
        }

        /**
         * Shadow Only.
         */
        public Builder shadowOnly(Boolean value) {
            this.shadowOnly = value;
            return this;
        }

        /**
         * Softness [range 0..1000].
         */
        public Builder softness(Double value) {
            this.softness = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateRadialShadowOptions build() {
            return new CreateRadialShadowOptions(this);
        }
    }
}
