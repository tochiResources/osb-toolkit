package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Paint Bucket` Generate effect.
 */
public final class CreatePaintBucketOptions {
    /**
     * Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Hue, 5: Saturation, 6: Color, 7: Luminosity, 8: Behind, 9: Fill Only).
     */
    public final Long blendingMode;
    /**
     * Color.
     */
    public final Color4 color;
    /**
     * Feather Softness [range 0..100].
     */
    public final Double featherSoftness;
    /**
     * Fill Point.
     */
    public final Vector2 fillPoint;
    /**
     * Fill Selector (0: Color & Alpha, 1: Straight Color, 2: Transparency, 3: Opacity, 4: Alpha Channel).
     */
    public final Long fillSelector;
    /**
     * Invert Fill.
     */
    public final Boolean invertFill;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * Spread Radius [range 0..100].
     */
    public final Double spreadRadius;
    /**
     * Stroke (0: Antialias, 1: Feather, 2: Spread, 3: Choke, 4: Stroke).
     */
    public final Long stroke;
    /**
     * Stroke Width [range 0..100].
     */
    public final Double strokeWidth;
    /**
     * Tolerance [range 0..255].
     */
    public final Double tolerance;
    /**
     * View Threshold.
     */
    public final Boolean viewThreshold;

    private CreatePaintBucketOptions(Builder builder) {
        this.blendingMode = builder.blendingMode;
        this.color = builder.color;
        this.featherSoftness = builder.featherSoftness;
        this.fillPoint = builder.fillPoint;
        this.fillSelector = builder.fillSelector;
        this.invertFill = builder.invertFill;
        this.opacity = builder.opacity;
        this.spreadRadius = builder.spreadRadius;
        this.stroke = builder.stroke;
        this.strokeWidth = builder.strokeWidth;
        this.tolerance = builder.tolerance;
        this.viewThreshold = builder.viewThreshold;
    }

    /**
     * Creates options for `CreatePaintBucketOptions` with positional values.
     */
    public CreatePaintBucketOptions() {
        this.blendingMode = null;
        this.color = null;
        this.featherSoftness = null;
        this.fillPoint = null;
        this.fillSelector = null;
        this.invertFill = null;
        this.opacity = null;
        this.spreadRadius = null;
        this.stroke = null;
        this.strokeWidth = null;
        this.tolerance = null;
        this.viewThreshold = null;
    }

    /**
     * Creates options for `CreatePaintBucketOptions` with positional values.
     */
    public CreatePaintBucketOptions(Vector2 fillPoint) {
        this.blendingMode = null;
        this.color = null;
        this.featherSoftness = null;
        this.fillPoint = fillPoint;
        this.fillSelector = null;
        this.invertFill = null;
        this.opacity = null;
        this.spreadRadius = null;
        this.stroke = null;
        this.strokeWidth = null;
        this.tolerance = null;
        this.viewThreshold = null;
    }

    /**
     * Creates options for `CreatePaintBucketOptions` with positional values.
     */
    public CreatePaintBucketOptions(Vector2 fillPoint, Long fillSelector) {
        this.blendingMode = null;
        this.color = null;
        this.featherSoftness = null;
        this.fillPoint = fillPoint;
        this.fillSelector = fillSelector;
        this.invertFill = null;
        this.opacity = null;
        this.spreadRadius = null;
        this.stroke = null;
        this.strokeWidth = null;
        this.tolerance = null;
        this.viewThreshold = null;
    }

    /**
     * Creates options for `CreatePaintBucketOptions` with positional values.
     */
    public CreatePaintBucketOptions(Vector2 fillPoint, Long fillSelector, Double tolerance) {
        this.blendingMode = null;
        this.color = null;
        this.featherSoftness = null;
        this.fillPoint = fillPoint;
        this.fillSelector = fillSelector;
        this.invertFill = null;
        this.opacity = null;
        this.spreadRadius = null;
        this.stroke = null;
        this.strokeWidth = null;
        this.tolerance = tolerance;
        this.viewThreshold = null;
    }

    /**
     * Creates options for `CreatePaintBucketOptions` with positional values.
     */
    public CreatePaintBucketOptions(Vector2 fillPoint, Long fillSelector, Double tolerance, Boolean viewThreshold) {
        this.blendingMode = null;
        this.color = null;
        this.featherSoftness = null;
        this.fillPoint = fillPoint;
        this.fillSelector = fillSelector;
        this.invertFill = null;
        this.opacity = null;
        this.spreadRadius = null;
        this.stroke = null;
        this.strokeWidth = null;
        this.tolerance = tolerance;
        this.viewThreshold = viewThreshold;
    }

    /**
     * Creates options for `CreatePaintBucketOptions` with positional values.
     */
    public CreatePaintBucketOptions(Vector2 fillPoint, Long fillSelector, Double tolerance, Boolean viewThreshold, Long stroke) {
        this.blendingMode = null;
        this.color = null;
        this.featherSoftness = null;
        this.fillPoint = fillPoint;
        this.fillSelector = fillSelector;
        this.invertFill = null;
        this.opacity = null;
        this.spreadRadius = null;
        this.stroke = stroke;
        this.strokeWidth = null;
        this.tolerance = tolerance;
        this.viewThreshold = viewThreshold;
    }

    /**
     * Creates options for `CreatePaintBucketOptions` with positional values.
     */
    public CreatePaintBucketOptions(Vector2 fillPoint, Long fillSelector, Double tolerance, Boolean viewThreshold, Long stroke, Double featherSoftness) {
        this.blendingMode = null;
        this.color = null;
        this.featherSoftness = featherSoftness;
        this.fillPoint = fillPoint;
        this.fillSelector = fillSelector;
        this.invertFill = null;
        this.opacity = null;
        this.spreadRadius = null;
        this.stroke = stroke;
        this.strokeWidth = null;
        this.tolerance = tolerance;
        this.viewThreshold = viewThreshold;
    }

    /**
     * Creates options for `CreatePaintBucketOptions` with positional values.
     */
    public CreatePaintBucketOptions(Vector2 fillPoint, Long fillSelector, Double tolerance, Boolean viewThreshold, Long stroke, Double featherSoftness, Double spreadRadius) {
        this.blendingMode = null;
        this.color = null;
        this.featherSoftness = featherSoftness;
        this.fillPoint = fillPoint;
        this.fillSelector = fillSelector;
        this.invertFill = null;
        this.opacity = null;
        this.spreadRadius = spreadRadius;
        this.stroke = stroke;
        this.strokeWidth = null;
        this.tolerance = tolerance;
        this.viewThreshold = viewThreshold;
    }

    /**
     * Creates options for `CreatePaintBucketOptions` with positional values.
     */
    public CreatePaintBucketOptions(Vector2 fillPoint, Long fillSelector, Double tolerance, Boolean viewThreshold, Long stroke, Double featherSoftness, Double spreadRadius, Double strokeWidth) {
        this.blendingMode = null;
        this.color = null;
        this.featherSoftness = featherSoftness;
        this.fillPoint = fillPoint;
        this.fillSelector = fillSelector;
        this.invertFill = null;
        this.opacity = null;
        this.spreadRadius = spreadRadius;
        this.stroke = stroke;
        this.strokeWidth = strokeWidth;
        this.tolerance = tolerance;
        this.viewThreshold = viewThreshold;
    }

    /**
     * Creates options for `CreatePaintBucketOptions` with positional values.
     */
    public CreatePaintBucketOptions(Vector2 fillPoint, Long fillSelector, Double tolerance, Boolean viewThreshold, Long stroke, Double featherSoftness, Double spreadRadius, Double strokeWidth, Boolean invertFill) {
        this.blendingMode = null;
        this.color = null;
        this.featherSoftness = featherSoftness;
        this.fillPoint = fillPoint;
        this.fillSelector = fillSelector;
        this.invertFill = invertFill;
        this.opacity = null;
        this.spreadRadius = spreadRadius;
        this.stroke = stroke;
        this.strokeWidth = strokeWidth;
        this.tolerance = tolerance;
        this.viewThreshold = viewThreshold;
    }

    /**
     * Creates options for `CreatePaintBucketOptions` with positional values.
     */
    public CreatePaintBucketOptions(Vector2 fillPoint, Long fillSelector, Double tolerance, Boolean viewThreshold, Long stroke, Double featherSoftness, Double spreadRadius, Double strokeWidth, Boolean invertFill, Color4 color) {
        this.blendingMode = null;
        this.color = color;
        this.featherSoftness = featherSoftness;
        this.fillPoint = fillPoint;
        this.fillSelector = fillSelector;
        this.invertFill = invertFill;
        this.opacity = null;
        this.spreadRadius = spreadRadius;
        this.stroke = stroke;
        this.strokeWidth = strokeWidth;
        this.tolerance = tolerance;
        this.viewThreshold = viewThreshold;
    }

    /**
     * Creates options for `CreatePaintBucketOptions` with positional values.
     */
    public CreatePaintBucketOptions(Vector2 fillPoint, Long fillSelector, Double tolerance, Boolean viewThreshold, Long stroke, Double featherSoftness, Double spreadRadius, Double strokeWidth, Boolean invertFill, Color4 color, Double opacity) {
        this.blendingMode = null;
        this.color = color;
        this.featherSoftness = featherSoftness;
        this.fillPoint = fillPoint;
        this.fillSelector = fillSelector;
        this.invertFill = invertFill;
        this.opacity = opacity;
        this.spreadRadius = spreadRadius;
        this.stroke = stroke;
        this.strokeWidth = strokeWidth;
        this.tolerance = tolerance;
        this.viewThreshold = viewThreshold;
    }

    /**
     * Creates options for `CreatePaintBucketOptions` with positional values.
     */
    public CreatePaintBucketOptions(Vector2 fillPoint, Long fillSelector, Double tolerance, Boolean viewThreshold, Long stroke, Double featherSoftness, Double spreadRadius, Double strokeWidth, Boolean invertFill, Color4 color, Double opacity, Long blendingMode) {
        this.blendingMode = blendingMode;
        this.color = color;
        this.featherSoftness = featherSoftness;
        this.fillPoint = fillPoint;
        this.fillSelector = fillSelector;
        this.invertFill = invertFill;
        this.opacity = opacity;
        this.spreadRadius = spreadRadius;
        this.stroke = stroke;
        this.strokeWidth = strokeWidth;
        this.tolerance = tolerance;
        this.viewThreshold = viewThreshold;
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
     * Builder for {@link CreatePaintBucketOptions}.
     */
    public static final class Builder {
        private Long blendingMode;
        private Color4 color;
        private Double featherSoftness;
        private Vector2 fillPoint;
        private Long fillSelector;
        private Boolean invertFill;
        private Double opacity;
        private Double spreadRadius;
        private Long stroke;
        private Double strokeWidth;
        private Double tolerance;
        private Boolean viewThreshold;

        /**
         * Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Hue, 5: Saturation, 6: Color, 7: Luminosity, 8: Behind, 9: Fill Only).
         */
        public Builder blendingMode(Long value) {
            this.blendingMode = value;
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
         * Feather Softness [range 0..100].
         */
        public Builder featherSoftness(Double value) {
            this.featherSoftness = value;
            return this;
        }

        /**
         * Fill Point.
         */
        public Builder fillPoint(Vector2 value) {
            this.fillPoint = value;
            return this;
        }

        /**
         * Fill Selector (0: Color & Alpha, 1: Straight Color, 2: Transparency, 3: Opacity, 4: Alpha Channel).
         */
        public Builder fillSelector(Long value) {
            this.fillSelector = value;
            return this;
        }

        /**
         * Invert Fill.
         */
        public Builder invertFill(Boolean value) {
            this.invertFill = value;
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
         * Spread Radius [range 0..100].
         */
        public Builder spreadRadius(Double value) {
            this.spreadRadius = value;
            return this;
        }

        /**
         * Stroke (0: Antialias, 1: Feather, 2: Spread, 3: Choke, 4: Stroke).
         */
        public Builder stroke(Long value) {
            this.stroke = value;
            return this;
        }

        /**
         * Stroke Width [range 0..100].
         */
        public Builder strokeWidth(Double value) {
            this.strokeWidth = value;
            return this;
        }

        /**
         * Tolerance [range 0..255].
         */
        public Builder tolerance(Double value) {
            this.tolerance = value;
            return this;
        }

        /**
         * View Threshold.
         */
        public Builder viewThreshold(Boolean value) {
            this.viewThreshold = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreatePaintBucketOptions build() {
            return new CreatePaintBucketOptions(this);
        }
    }
}
