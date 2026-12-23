package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `4-Color Gradient` Generate effect.
 */
public final class Create4ColorGradientOptions {
    /**
     * Blend [range 1..10000].
     */
    public final Double blend;
    /**
     * Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity).
     */
    public final Long blendingMode;
    /**
     * Jitter [range 0..500].
     */
    public final Double jitter;
    /**
     * Opacity [range 0..100].
     */
    public final Double opacity;
    /**
     * Color 1.
     */
    public final Color4 positionsColorsColor1;
    /**
     * Color 2.
     */
    public final Color4 positionsColorsColor2;
    /**
     * Color 3.
     */
    public final Color4 positionsColorsColor3;
    /**
     * Color 4.
     */
    public final Color4 positionsColorsColor4;
    /**
     * Point 1.
     */
    public final Vector2 positionsColorsPoint1;
    /**
     * Point 2.
     */
    public final Vector2 positionsColorsPoint2;
    /**
     * Point 3.
     */
    public final Vector2 positionsColorsPoint3;
    /**
     * Point 4.
     */
    public final Vector2 positionsColorsPoint4;

    private Create4ColorGradientOptions(Builder builder) {
        this.blend = builder.blend;
        this.blendingMode = builder.blendingMode;
        this.jitter = builder.jitter;
        this.opacity = builder.opacity;
        this.positionsColorsColor1 = builder.positionsColorsColor1;
        this.positionsColorsColor2 = builder.positionsColorsColor2;
        this.positionsColorsColor3 = builder.positionsColorsColor3;
        this.positionsColorsColor4 = builder.positionsColorsColor4;
        this.positionsColorsPoint1 = builder.positionsColorsPoint1;
        this.positionsColorsPoint2 = builder.positionsColorsPoint2;
        this.positionsColorsPoint3 = builder.positionsColorsPoint3;
        this.positionsColorsPoint4 = builder.positionsColorsPoint4;
    }

    /**
     * Creates options for `Create4ColorGradientOptions` with positional values.
     */
    public Create4ColorGradientOptions() {
        this.blend = null;
        this.blendingMode = null;
        this.jitter = null;
        this.opacity = null;
        this.positionsColorsColor1 = null;
        this.positionsColorsColor2 = null;
        this.positionsColorsColor3 = null;
        this.positionsColorsColor4 = null;
        this.positionsColorsPoint1 = null;
        this.positionsColorsPoint2 = null;
        this.positionsColorsPoint3 = null;
        this.positionsColorsPoint4 = null;
    }

    /**
     * Creates options for `Create4ColorGradientOptions` with positional values.
     */
    public Create4ColorGradientOptions(Vector2 positionsColorsPoint1) {
        this.blend = null;
        this.blendingMode = null;
        this.jitter = null;
        this.opacity = null;
        this.positionsColorsColor1 = null;
        this.positionsColorsColor2 = null;
        this.positionsColorsColor3 = null;
        this.positionsColorsColor4 = null;
        this.positionsColorsPoint1 = positionsColorsPoint1;
        this.positionsColorsPoint2 = null;
        this.positionsColorsPoint3 = null;
        this.positionsColorsPoint4 = null;
    }

    /**
     * Creates options for `Create4ColorGradientOptions` with positional values.
     */
    public Create4ColorGradientOptions(Vector2 positionsColorsPoint1, Color4 positionsColorsColor1) {
        this.blend = null;
        this.blendingMode = null;
        this.jitter = null;
        this.opacity = null;
        this.positionsColorsColor1 = positionsColorsColor1;
        this.positionsColorsColor2 = null;
        this.positionsColorsColor3 = null;
        this.positionsColorsColor4 = null;
        this.positionsColorsPoint1 = positionsColorsPoint1;
        this.positionsColorsPoint2 = null;
        this.positionsColorsPoint3 = null;
        this.positionsColorsPoint4 = null;
    }

    /**
     * Creates options for `Create4ColorGradientOptions` with positional values.
     */
    public Create4ColorGradientOptions(Vector2 positionsColorsPoint1, Color4 positionsColorsColor1, Vector2 positionsColorsPoint2) {
        this.blend = null;
        this.blendingMode = null;
        this.jitter = null;
        this.opacity = null;
        this.positionsColorsColor1 = positionsColorsColor1;
        this.positionsColorsColor2 = null;
        this.positionsColorsColor3 = null;
        this.positionsColorsColor4 = null;
        this.positionsColorsPoint1 = positionsColorsPoint1;
        this.positionsColorsPoint2 = positionsColorsPoint2;
        this.positionsColorsPoint3 = null;
        this.positionsColorsPoint4 = null;
    }

    /**
     * Creates options for `Create4ColorGradientOptions` with positional values.
     */
    public Create4ColorGradientOptions(Vector2 positionsColorsPoint1, Color4 positionsColorsColor1, Vector2 positionsColorsPoint2, Color4 positionsColorsColor2) {
        this.blend = null;
        this.blendingMode = null;
        this.jitter = null;
        this.opacity = null;
        this.positionsColorsColor1 = positionsColorsColor1;
        this.positionsColorsColor2 = positionsColorsColor2;
        this.positionsColorsColor3 = null;
        this.positionsColorsColor4 = null;
        this.positionsColorsPoint1 = positionsColorsPoint1;
        this.positionsColorsPoint2 = positionsColorsPoint2;
        this.positionsColorsPoint3 = null;
        this.positionsColorsPoint4 = null;
    }

    /**
     * Creates options for `Create4ColorGradientOptions` with positional values.
     */
    public Create4ColorGradientOptions(Vector2 positionsColorsPoint1, Color4 positionsColorsColor1, Vector2 positionsColorsPoint2, Color4 positionsColorsColor2, Vector2 positionsColorsPoint3) {
        this.blend = null;
        this.blendingMode = null;
        this.jitter = null;
        this.opacity = null;
        this.positionsColorsColor1 = positionsColorsColor1;
        this.positionsColorsColor2 = positionsColorsColor2;
        this.positionsColorsColor3 = null;
        this.positionsColorsColor4 = null;
        this.positionsColorsPoint1 = positionsColorsPoint1;
        this.positionsColorsPoint2 = positionsColorsPoint2;
        this.positionsColorsPoint3 = positionsColorsPoint3;
        this.positionsColorsPoint4 = null;
    }

    /**
     * Creates options for `Create4ColorGradientOptions` with positional values.
     */
    public Create4ColorGradientOptions(Vector2 positionsColorsPoint1, Color4 positionsColorsColor1, Vector2 positionsColorsPoint2, Color4 positionsColorsColor2, Vector2 positionsColorsPoint3, Color4 positionsColorsColor3) {
        this.blend = null;
        this.blendingMode = null;
        this.jitter = null;
        this.opacity = null;
        this.positionsColorsColor1 = positionsColorsColor1;
        this.positionsColorsColor2 = positionsColorsColor2;
        this.positionsColorsColor3 = positionsColorsColor3;
        this.positionsColorsColor4 = null;
        this.positionsColorsPoint1 = positionsColorsPoint1;
        this.positionsColorsPoint2 = positionsColorsPoint2;
        this.positionsColorsPoint3 = positionsColorsPoint3;
        this.positionsColorsPoint4 = null;
    }

    /**
     * Creates options for `Create4ColorGradientOptions` with positional values.
     */
    public Create4ColorGradientOptions(Vector2 positionsColorsPoint1, Color4 positionsColorsColor1, Vector2 positionsColorsPoint2, Color4 positionsColorsColor2, Vector2 positionsColorsPoint3, Color4 positionsColorsColor3, Vector2 positionsColorsPoint4) {
        this.blend = null;
        this.blendingMode = null;
        this.jitter = null;
        this.opacity = null;
        this.positionsColorsColor1 = positionsColorsColor1;
        this.positionsColorsColor2 = positionsColorsColor2;
        this.positionsColorsColor3 = positionsColorsColor3;
        this.positionsColorsColor4 = null;
        this.positionsColorsPoint1 = positionsColorsPoint1;
        this.positionsColorsPoint2 = positionsColorsPoint2;
        this.positionsColorsPoint3 = positionsColorsPoint3;
        this.positionsColorsPoint4 = positionsColorsPoint4;
    }

    /**
     * Creates options for `Create4ColorGradientOptions` with positional values.
     */
    public Create4ColorGradientOptions(Vector2 positionsColorsPoint1, Color4 positionsColorsColor1, Vector2 positionsColorsPoint2, Color4 positionsColorsColor2, Vector2 positionsColorsPoint3, Color4 positionsColorsColor3, Vector2 positionsColorsPoint4, Color4 positionsColorsColor4) {
        this.blend = null;
        this.blendingMode = null;
        this.jitter = null;
        this.opacity = null;
        this.positionsColorsColor1 = positionsColorsColor1;
        this.positionsColorsColor2 = positionsColorsColor2;
        this.positionsColorsColor3 = positionsColorsColor3;
        this.positionsColorsColor4 = positionsColorsColor4;
        this.positionsColorsPoint1 = positionsColorsPoint1;
        this.positionsColorsPoint2 = positionsColorsPoint2;
        this.positionsColorsPoint3 = positionsColorsPoint3;
        this.positionsColorsPoint4 = positionsColorsPoint4;
    }

    /**
     * Creates options for `Create4ColorGradientOptions` with positional values.
     */
    public Create4ColorGradientOptions(Vector2 positionsColorsPoint1, Color4 positionsColorsColor1, Vector2 positionsColorsPoint2, Color4 positionsColorsColor2, Vector2 positionsColorsPoint3, Color4 positionsColorsColor3, Vector2 positionsColorsPoint4, Color4 positionsColorsColor4, Double blend) {
        this.blend = blend;
        this.blendingMode = null;
        this.jitter = null;
        this.opacity = null;
        this.positionsColorsColor1 = positionsColorsColor1;
        this.positionsColorsColor2 = positionsColorsColor2;
        this.positionsColorsColor3 = positionsColorsColor3;
        this.positionsColorsColor4 = positionsColorsColor4;
        this.positionsColorsPoint1 = positionsColorsPoint1;
        this.positionsColorsPoint2 = positionsColorsPoint2;
        this.positionsColorsPoint3 = positionsColorsPoint3;
        this.positionsColorsPoint4 = positionsColorsPoint4;
    }

    /**
     * Creates options for `Create4ColorGradientOptions` with positional values.
     */
    public Create4ColorGradientOptions(Vector2 positionsColorsPoint1, Color4 positionsColorsColor1, Vector2 positionsColorsPoint2, Color4 positionsColorsColor2, Vector2 positionsColorsPoint3, Color4 positionsColorsColor3, Vector2 positionsColorsPoint4, Color4 positionsColorsColor4, Double blend, Double jitter) {
        this.blend = blend;
        this.blendingMode = null;
        this.jitter = jitter;
        this.opacity = null;
        this.positionsColorsColor1 = positionsColorsColor1;
        this.positionsColorsColor2 = positionsColorsColor2;
        this.positionsColorsColor3 = positionsColorsColor3;
        this.positionsColorsColor4 = positionsColorsColor4;
        this.positionsColorsPoint1 = positionsColorsPoint1;
        this.positionsColorsPoint2 = positionsColorsPoint2;
        this.positionsColorsPoint3 = positionsColorsPoint3;
        this.positionsColorsPoint4 = positionsColorsPoint4;
    }

    /**
     * Creates options for `Create4ColorGradientOptions` with positional values.
     */
    public Create4ColorGradientOptions(Vector2 positionsColorsPoint1, Color4 positionsColorsColor1, Vector2 positionsColorsPoint2, Color4 positionsColorsColor2, Vector2 positionsColorsPoint3, Color4 positionsColorsColor3, Vector2 positionsColorsPoint4, Color4 positionsColorsColor4, Double blend, Double jitter, Double opacity) {
        this.blend = blend;
        this.blendingMode = null;
        this.jitter = jitter;
        this.opacity = opacity;
        this.positionsColorsColor1 = positionsColorsColor1;
        this.positionsColorsColor2 = positionsColorsColor2;
        this.positionsColorsColor3 = positionsColorsColor3;
        this.positionsColorsColor4 = positionsColorsColor4;
        this.positionsColorsPoint1 = positionsColorsPoint1;
        this.positionsColorsPoint2 = positionsColorsPoint2;
        this.positionsColorsPoint3 = positionsColorsPoint3;
        this.positionsColorsPoint4 = positionsColorsPoint4;
    }

    /**
     * Creates options for `Create4ColorGradientOptions` with positional values.
     */
    public Create4ColorGradientOptions(Vector2 positionsColorsPoint1, Color4 positionsColorsColor1, Vector2 positionsColorsPoint2, Color4 positionsColorsColor2, Vector2 positionsColorsPoint3, Color4 positionsColorsColor3, Vector2 positionsColorsPoint4, Color4 positionsColorsColor4, Double blend, Double jitter, Double opacity, Long blendingMode) {
        this.blend = blend;
        this.blendingMode = blendingMode;
        this.jitter = jitter;
        this.opacity = opacity;
        this.positionsColorsColor1 = positionsColorsColor1;
        this.positionsColorsColor2 = positionsColorsColor2;
        this.positionsColorsColor3 = positionsColorsColor3;
        this.positionsColorsColor4 = positionsColorsColor4;
        this.positionsColorsPoint1 = positionsColorsPoint1;
        this.positionsColorsPoint2 = positionsColorsPoint2;
        this.positionsColorsPoint3 = positionsColorsPoint3;
        this.positionsColorsPoint4 = positionsColorsPoint4;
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
     * Builder for {@link Create4ColorGradientOptions}.
     */
    public static final class Builder {
        private Double blend;
        private Long blendingMode;
        private Double jitter;
        private Double opacity;
        private Color4 positionsColorsColor1;
        private Color4 positionsColorsColor2;
        private Color4 positionsColorsColor3;
        private Color4 positionsColorsColor4;
        private Vector2 positionsColorsPoint1;
        private Vector2 positionsColorsPoint2;
        private Vector2 positionsColorsPoint3;
        private Vector2 positionsColorsPoint4;

        /**
         * Blend [range 1..10000].
         */
        public Builder blend(Double value) {
            this.blend = value;
            return this;
        }

        /**
         * Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity).
         */
        public Builder blendingMode(Long value) {
            this.blendingMode = value;
            return this;
        }

        /**
         * Jitter [range 0..500].
         */
        public Builder jitter(Double value) {
            this.jitter = value;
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
         * Color 1.
         */
        public Builder positionsColorsColor1(Color4 value) {
            this.positionsColorsColor1 = value;
            return this;
        }

        /**
         * Color 2.
         */
        public Builder positionsColorsColor2(Color4 value) {
            this.positionsColorsColor2 = value;
            return this;
        }

        /**
         * Color 3.
         */
        public Builder positionsColorsColor3(Color4 value) {
            this.positionsColorsColor3 = value;
            return this;
        }

        /**
         * Color 4.
         */
        public Builder positionsColorsColor4(Color4 value) {
            this.positionsColorsColor4 = value;
            return this;
        }

        /**
         * Point 1.
         */
        public Builder positionsColorsPoint1(Vector2 value) {
            this.positionsColorsPoint1 = value;
            return this;
        }

        /**
         * Point 2.
         */
        public Builder positionsColorsPoint2(Vector2 value) {
            this.positionsColorsPoint2 = value;
            return this;
        }

        /**
         * Point 3.
         */
        public Builder positionsColorsPoint3(Vector2 value) {
            this.positionsColorsPoint3 = value;
            return this;
        }

        /**
         * Point 4.
         */
        public Builder positionsColorsPoint4(Vector2 value) {
            this.positionsColorsPoint4 = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Create4ColorGradientOptions build() {
            return new Create4ColorGradientOptions(this);
        }
    }
}
