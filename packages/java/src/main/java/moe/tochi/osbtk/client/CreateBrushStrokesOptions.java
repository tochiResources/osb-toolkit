package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Brush Strokes` Stylize effect.
 */
public final class CreateBrushStrokesOptions {
    /**
     * Blend With Original [range 0..100].
     */
    public final Double blendWithOriginal;
    /**
     * Brush Size [range 0..5].
     */
    public final Double brushSize;
    /**
     * Paint Surface (0: Paint On Original Image, 1: Paint On Transparent, 2: Paint On White, 3: Paint On Black).
     */
    public final Long paintSurface;
    /**
     * Stroke Angle.
     */
    public final Double strokeAngle;
    /**
     * Stroke Density [range 0..2].
     */
    public final Double strokeDensity;
    /**
     * Stroke Length [range 0..40].
     */
    public final Double strokeLength;
    /**
     * Stroke Randomness [range 0..2].
     */
    public final Double strokeRandomness;

    private CreateBrushStrokesOptions(Builder builder) {
        this.blendWithOriginal = builder.blendWithOriginal;
        this.brushSize = builder.brushSize;
        this.paintSurface = builder.paintSurface;
        this.strokeAngle = builder.strokeAngle;
        this.strokeDensity = builder.strokeDensity;
        this.strokeLength = builder.strokeLength;
        this.strokeRandomness = builder.strokeRandomness;
    }

    /**
     * Creates options for `CreateBrushStrokesOptions` with positional values.
     */
    public CreateBrushStrokesOptions() {
        this.blendWithOriginal = null;
        this.brushSize = null;
        this.paintSurface = null;
        this.strokeAngle = null;
        this.strokeDensity = null;
        this.strokeLength = null;
        this.strokeRandomness = null;
    }

    /**
     * Creates options for `CreateBrushStrokesOptions` with positional values.
     */
    public CreateBrushStrokesOptions(Double strokeAngle) {
        this.blendWithOriginal = null;
        this.brushSize = null;
        this.paintSurface = null;
        this.strokeAngle = strokeAngle;
        this.strokeDensity = null;
        this.strokeLength = null;
        this.strokeRandomness = null;
    }

    /**
     * Creates options for `CreateBrushStrokesOptions` with positional values.
     */
    public CreateBrushStrokesOptions(Double strokeAngle, Double brushSize) {
        this.blendWithOriginal = null;
        this.brushSize = brushSize;
        this.paintSurface = null;
        this.strokeAngle = strokeAngle;
        this.strokeDensity = null;
        this.strokeLength = null;
        this.strokeRandomness = null;
    }

    /**
     * Creates options for `CreateBrushStrokesOptions` with positional values.
     */
    public CreateBrushStrokesOptions(Double strokeAngle, Double brushSize, Double strokeLength) {
        this.blendWithOriginal = null;
        this.brushSize = brushSize;
        this.paintSurface = null;
        this.strokeAngle = strokeAngle;
        this.strokeDensity = null;
        this.strokeLength = strokeLength;
        this.strokeRandomness = null;
    }

    /**
     * Creates options for `CreateBrushStrokesOptions` with positional values.
     */
    public CreateBrushStrokesOptions(Double strokeAngle, Double brushSize, Double strokeLength, Double strokeDensity) {
        this.blendWithOriginal = null;
        this.brushSize = brushSize;
        this.paintSurface = null;
        this.strokeAngle = strokeAngle;
        this.strokeDensity = strokeDensity;
        this.strokeLength = strokeLength;
        this.strokeRandomness = null;
    }

    /**
     * Creates options for `CreateBrushStrokesOptions` with positional values.
     */
    public CreateBrushStrokesOptions(Double strokeAngle, Double brushSize, Double strokeLength, Double strokeDensity, Double strokeRandomness) {
        this.blendWithOriginal = null;
        this.brushSize = brushSize;
        this.paintSurface = null;
        this.strokeAngle = strokeAngle;
        this.strokeDensity = strokeDensity;
        this.strokeLength = strokeLength;
        this.strokeRandomness = strokeRandomness;
    }

    /**
     * Creates options for `CreateBrushStrokesOptions` with positional values.
     */
    public CreateBrushStrokesOptions(Double strokeAngle, Double brushSize, Double strokeLength, Double strokeDensity, Double strokeRandomness, Long paintSurface) {
        this.blendWithOriginal = null;
        this.brushSize = brushSize;
        this.paintSurface = paintSurface;
        this.strokeAngle = strokeAngle;
        this.strokeDensity = strokeDensity;
        this.strokeLength = strokeLength;
        this.strokeRandomness = strokeRandomness;
    }

    /**
     * Creates options for `CreateBrushStrokesOptions` with positional values.
     */
    public CreateBrushStrokesOptions(Double strokeAngle, Double brushSize, Double strokeLength, Double strokeDensity, Double strokeRandomness, Long paintSurface, Double blendWithOriginal) {
        this.blendWithOriginal = blendWithOriginal;
        this.brushSize = brushSize;
        this.paintSurface = paintSurface;
        this.strokeAngle = strokeAngle;
        this.strokeDensity = strokeDensity;
        this.strokeLength = strokeLength;
        this.strokeRandomness = strokeRandomness;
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
     * Builder for {@link CreateBrushStrokesOptions}.
     */
    public static final class Builder {
        private Double blendWithOriginal;
        private Double brushSize;
        private Long paintSurface;
        private Double strokeAngle;
        private Double strokeDensity;
        private Double strokeLength;
        private Double strokeRandomness;

        /**
         * Blend With Original [range 0..100].
         */
        public Builder blendWithOriginal(Double value) {
            this.blendWithOriginal = value;
            return this;
        }

        /**
         * Brush Size [range 0..5].
         */
        public Builder brushSize(Double value) {
            this.brushSize = value;
            return this;
        }

        /**
         * Paint Surface (0: Paint On Original Image, 1: Paint On Transparent, 2: Paint On White, 3: Paint On Black).
         */
        public Builder paintSurface(Long value) {
            this.paintSurface = value;
            return this;
        }

        /**
         * Stroke Angle.
         */
        public Builder strokeAngle(Double value) {
            this.strokeAngle = value;
            return this;
        }

        /**
         * Stroke Density [range 0..2].
         */
        public Builder strokeDensity(Double value) {
            this.strokeDensity = value;
            return this;
        }

        /**
         * Stroke Length [range 0..40].
         */
        public Builder strokeLength(Double value) {
            this.strokeLength = value;
            return this;
        }

        /**
         * Stroke Randomness [range 0..2].
         */
        public Builder strokeRandomness(Double value) {
            this.strokeRandomness = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateBrushStrokesOptions build() {
            return new CreateBrushStrokesOptions(this);
        }
    }
}
