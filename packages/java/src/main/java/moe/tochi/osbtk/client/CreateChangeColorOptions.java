package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Change Color` Color Correction effect.
 */
public final class CreateChangeColorOptions {
    /**
     * Color To Change.
     */
    public final Color4 colorToChange;
    /**
     * Hue Transform [range -1800..1800].
     */
    public final Double hueTransform;
    /**
     * Invert Color Correction Mask.
     */
    public final Boolean invertColorCorrectionMask;
    /**
     * Lightness Transform [range -100..100].
     */
    public final Double lightnessTransform;
    /**
     * Match Colors (0: Using RGB, 1: Using Hue, 2: Using Chroma).
     */
    public final Long matchColors;
    /**
     * Matching Softness [range 0..100].
     */
    public final Double matchingSoftness;
    /**
     * Matching Tolerance [range 0..100].
     */
    public final Double matchingTolerance;
    /**
     * Saturation Transform [range -100..100].
     */
    public final Double saturationTransform;
    /**
     * View (0: Corrected Layer, 1: Color Correction Mask).
     */
    public final Long view;

    private CreateChangeColorOptions(Builder builder) {
        this.colorToChange = builder.colorToChange;
        this.hueTransform = builder.hueTransform;
        this.invertColorCorrectionMask = builder.invertColorCorrectionMask;
        this.lightnessTransform = builder.lightnessTransform;
        this.matchColors = builder.matchColors;
        this.matchingSoftness = builder.matchingSoftness;
        this.matchingTolerance = builder.matchingTolerance;
        this.saturationTransform = builder.saturationTransform;
        this.view = builder.view;
    }

    /**
     * Creates options for `CreateChangeColorOptions` with positional values.
     */
    public CreateChangeColorOptions() {
        this.colorToChange = null;
        this.hueTransform = null;
        this.invertColorCorrectionMask = null;
        this.lightnessTransform = null;
        this.matchColors = null;
        this.matchingSoftness = null;
        this.matchingTolerance = null;
        this.saturationTransform = null;
        this.view = null;
    }

    /**
     * Creates options for `CreateChangeColorOptions` with positional values.
     */
    public CreateChangeColorOptions(Long view) {
        this.colorToChange = null;
        this.hueTransform = null;
        this.invertColorCorrectionMask = null;
        this.lightnessTransform = null;
        this.matchColors = null;
        this.matchingSoftness = null;
        this.matchingTolerance = null;
        this.saturationTransform = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateChangeColorOptions` with positional values.
     */
    public CreateChangeColorOptions(Long view, Double hueTransform) {
        this.colorToChange = null;
        this.hueTransform = hueTransform;
        this.invertColorCorrectionMask = null;
        this.lightnessTransform = null;
        this.matchColors = null;
        this.matchingSoftness = null;
        this.matchingTolerance = null;
        this.saturationTransform = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateChangeColorOptions` with positional values.
     */
    public CreateChangeColorOptions(Long view, Double hueTransform, Double lightnessTransform) {
        this.colorToChange = null;
        this.hueTransform = hueTransform;
        this.invertColorCorrectionMask = null;
        this.lightnessTransform = lightnessTransform;
        this.matchColors = null;
        this.matchingSoftness = null;
        this.matchingTolerance = null;
        this.saturationTransform = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateChangeColorOptions` with positional values.
     */
    public CreateChangeColorOptions(Long view, Double hueTransform, Double lightnessTransform, Double saturationTransform) {
        this.colorToChange = null;
        this.hueTransform = hueTransform;
        this.invertColorCorrectionMask = null;
        this.lightnessTransform = lightnessTransform;
        this.matchColors = null;
        this.matchingSoftness = null;
        this.matchingTolerance = null;
        this.saturationTransform = saturationTransform;
        this.view = view;
    }

    /**
     * Creates options for `CreateChangeColorOptions` with positional values.
     */
    public CreateChangeColorOptions(Long view, Double hueTransform, Double lightnessTransform, Double saturationTransform, Color4 colorToChange) {
        this.colorToChange = colorToChange;
        this.hueTransform = hueTransform;
        this.invertColorCorrectionMask = null;
        this.lightnessTransform = lightnessTransform;
        this.matchColors = null;
        this.matchingSoftness = null;
        this.matchingTolerance = null;
        this.saturationTransform = saturationTransform;
        this.view = view;
    }

    /**
     * Creates options for `CreateChangeColorOptions` with positional values.
     */
    public CreateChangeColorOptions(Long view, Double hueTransform, Double lightnessTransform, Double saturationTransform, Color4 colorToChange, Double matchingTolerance) {
        this.colorToChange = colorToChange;
        this.hueTransform = hueTransform;
        this.invertColorCorrectionMask = null;
        this.lightnessTransform = lightnessTransform;
        this.matchColors = null;
        this.matchingSoftness = null;
        this.matchingTolerance = matchingTolerance;
        this.saturationTransform = saturationTransform;
        this.view = view;
    }

    /**
     * Creates options for `CreateChangeColorOptions` with positional values.
     */
    public CreateChangeColorOptions(Long view, Double hueTransform, Double lightnessTransform, Double saturationTransform, Color4 colorToChange, Double matchingTolerance, Double matchingSoftness) {
        this.colorToChange = colorToChange;
        this.hueTransform = hueTransform;
        this.invertColorCorrectionMask = null;
        this.lightnessTransform = lightnessTransform;
        this.matchColors = null;
        this.matchingSoftness = matchingSoftness;
        this.matchingTolerance = matchingTolerance;
        this.saturationTransform = saturationTransform;
        this.view = view;
    }

    /**
     * Creates options for `CreateChangeColorOptions` with positional values.
     */
    public CreateChangeColorOptions(Long view, Double hueTransform, Double lightnessTransform, Double saturationTransform, Color4 colorToChange, Double matchingTolerance, Double matchingSoftness, Long matchColors) {
        this.colorToChange = colorToChange;
        this.hueTransform = hueTransform;
        this.invertColorCorrectionMask = null;
        this.lightnessTransform = lightnessTransform;
        this.matchColors = matchColors;
        this.matchingSoftness = matchingSoftness;
        this.matchingTolerance = matchingTolerance;
        this.saturationTransform = saturationTransform;
        this.view = view;
    }

    /**
     * Creates options for `CreateChangeColorOptions` with positional values.
     */
    public CreateChangeColorOptions(Long view, Double hueTransform, Double lightnessTransform, Double saturationTransform, Color4 colorToChange, Double matchingTolerance, Double matchingSoftness, Long matchColors, Boolean invertColorCorrectionMask) {
        this.colorToChange = colorToChange;
        this.hueTransform = hueTransform;
        this.invertColorCorrectionMask = invertColorCorrectionMask;
        this.lightnessTransform = lightnessTransform;
        this.matchColors = matchColors;
        this.matchingSoftness = matchingSoftness;
        this.matchingTolerance = matchingTolerance;
        this.saturationTransform = saturationTransform;
        this.view = view;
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
     * Builder for {@link CreateChangeColorOptions}.
     */
    public static final class Builder {
        private Color4 colorToChange;
        private Double hueTransform;
        private Boolean invertColorCorrectionMask;
        private Double lightnessTransform;
        private Long matchColors;
        private Double matchingSoftness;
        private Double matchingTolerance;
        private Double saturationTransform;
        private Long view;

        /**
         * Color To Change.
         */
        public Builder colorToChange(Color4 value) {
            this.colorToChange = value;
            return this;
        }

        /**
         * Hue Transform [range -1800..1800].
         */
        public Builder hueTransform(Double value) {
            this.hueTransform = value;
            return this;
        }

        /**
         * Invert Color Correction Mask.
         */
        public Builder invertColorCorrectionMask(Boolean value) {
            this.invertColorCorrectionMask = value;
            return this;
        }

        /**
         * Lightness Transform [range -100..100].
         */
        public Builder lightnessTransform(Double value) {
            this.lightnessTransform = value;
            return this;
        }

        /**
         * Match Colors (0: Using RGB, 1: Using Hue, 2: Using Chroma).
         */
        public Builder matchColors(Long value) {
            this.matchColors = value;
            return this;
        }

        /**
         * Matching Softness [range 0..100].
         */
        public Builder matchingSoftness(Double value) {
            this.matchingSoftness = value;
            return this;
        }

        /**
         * Matching Tolerance [range 0..100].
         */
        public Builder matchingTolerance(Double value) {
            this.matchingTolerance = value;
            return this;
        }

        /**
         * Saturation Transform [range -100..100].
         */
        public Builder saturationTransform(Double value) {
            this.saturationTransform = value;
            return this;
        }

        /**
         * View (0: Corrected Layer, 1: Color Correction Mask).
         */
        public Builder view(Long value) {
            this.view = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateChangeColorOptions build() {
            return new CreateChangeColorOptions(this);
        }
    }
}
