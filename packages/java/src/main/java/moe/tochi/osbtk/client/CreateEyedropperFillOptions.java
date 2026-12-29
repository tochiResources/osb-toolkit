package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Eyedropper Fill` Generate effect.
 */
public final class CreateEyedropperFillOptions {
    /**
     * Average Pixel Colors (0: Skip Empty, 1: All, 2: All Premultiplied, 3: Including Alpha).
     */
    public final Long averagePixelColors;
    /**
     * Blend With Original [range 0..100].
     */
    public final Double blendWithOriginal;
    /**
     * Maintain Original Alpha.
     */
    public final Boolean maintainOriginalAlpha;
    /**
     * Sample Point.
     */
    public final Vector2 samplePoint;
    /**
     * Sample Radius [range 0..1000].
     */
    public final Double sampleRadius;

    private CreateEyedropperFillOptions(Builder builder) {
        this.averagePixelColors = builder.averagePixelColors;
        this.blendWithOriginal = builder.blendWithOriginal;
        this.maintainOriginalAlpha = builder.maintainOriginalAlpha;
        this.samplePoint = builder.samplePoint;
        this.sampleRadius = builder.sampleRadius;
    }

    /**
     * Creates options for `CreateEyedropperFillOptions` with positional values.
     */
    public CreateEyedropperFillOptions() {
        this.averagePixelColors = null;
        this.blendWithOriginal = null;
        this.maintainOriginalAlpha = null;
        this.samplePoint = null;
        this.sampleRadius = null;
    }

    /**
     * Creates options for `CreateEyedropperFillOptions` with positional values.
     */
    public CreateEyedropperFillOptions(Vector2 samplePoint) {
        this.averagePixelColors = null;
        this.blendWithOriginal = null;
        this.maintainOriginalAlpha = null;
        this.samplePoint = samplePoint;
        this.sampleRadius = null;
    }

    /**
     * Creates options for `CreateEyedropperFillOptions` with positional values.
     */
    public CreateEyedropperFillOptions(Vector2 samplePoint, Double sampleRadius) {
        this.averagePixelColors = null;
        this.blendWithOriginal = null;
        this.maintainOriginalAlpha = null;
        this.samplePoint = samplePoint;
        this.sampleRadius = sampleRadius;
    }

    /**
     * Creates options for `CreateEyedropperFillOptions` with positional values.
     */
    public CreateEyedropperFillOptions(Vector2 samplePoint, Double sampleRadius, Long averagePixelColors) {
        this.averagePixelColors = averagePixelColors;
        this.blendWithOriginal = null;
        this.maintainOriginalAlpha = null;
        this.samplePoint = samplePoint;
        this.sampleRadius = sampleRadius;
    }

    /**
     * Creates options for `CreateEyedropperFillOptions` with positional values.
     */
    public CreateEyedropperFillOptions(Vector2 samplePoint, Double sampleRadius, Long averagePixelColors, Boolean maintainOriginalAlpha) {
        this.averagePixelColors = averagePixelColors;
        this.blendWithOriginal = null;
        this.maintainOriginalAlpha = maintainOriginalAlpha;
        this.samplePoint = samplePoint;
        this.sampleRadius = sampleRadius;
    }

    /**
     * Creates options for `CreateEyedropperFillOptions` with positional values.
     */
    public CreateEyedropperFillOptions(Vector2 samplePoint, Double sampleRadius, Long averagePixelColors, Boolean maintainOriginalAlpha, Double blendWithOriginal) {
        this.averagePixelColors = averagePixelColors;
        this.blendWithOriginal = blendWithOriginal;
        this.maintainOriginalAlpha = maintainOriginalAlpha;
        this.samplePoint = samplePoint;
        this.sampleRadius = sampleRadius;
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
     * Builder for {@link CreateEyedropperFillOptions}.
     */
    public static final class Builder {
        private Long averagePixelColors;
        private Double blendWithOriginal;
        private Boolean maintainOriginalAlpha;
        private Vector2 samplePoint;
        private Double sampleRadius;

        /**
         * Average Pixel Colors (0: Skip Empty, 1: All, 2: All Premultiplied, 3: Including Alpha).
         */
        public Builder averagePixelColors(Long value) {
            this.averagePixelColors = value;
            return this;
        }

        /**
         * Blend With Original [range 0..100].
         */
        public Builder blendWithOriginal(Double value) {
            this.blendWithOriginal = value;
            return this;
        }

        /**
         * Maintain Original Alpha.
         */
        public Builder maintainOriginalAlpha(Boolean value) {
            this.maintainOriginalAlpha = value;
            return this;
        }

        /**
         * Sample Point.
         */
        public Builder samplePoint(Vector2 value) {
            this.samplePoint = value;
            return this;
        }

        /**
         * Sample Radius [range 0..1000].
         */
        public Builder sampleRadius(Double value) {
            this.sampleRadius = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateEyedropperFillOptions build() {
            return new CreateEyedropperFillOptions(this);
        }
    }
}
