package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Luminance Image Wipe` Transition effect.
 */
public final class CreateLuminanceImageWipeOptions {
    /**
     * Auto Softness.
     */
    public final Boolean autoSoftness;
    /**
     * Blur [range 0..200].
     */
    public final Double blur;
    /**
     * Border Softness [range 0..100].
     */
    public final Double borderSoftness;
    /**
     * Completion [range 0..100].
     */
    public final Double completion;
    /**
     * Inverse Gradient.
     */
    public final Boolean inverseGradient;
    /**
     * Layer.
     */
    public final Integer layer;
    /**
     * Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness, 6: Saturation).
     */
    public final Long property;

    private CreateLuminanceImageWipeOptions(Builder builder) {
        this.autoSoftness = builder.autoSoftness;
        this.blur = builder.blur;
        this.borderSoftness = builder.borderSoftness;
        this.completion = builder.completion;
        this.inverseGradient = builder.inverseGradient;
        this.layer = builder.layer;
        this.property = builder.property;
    }

    /**
     * Creates options for `CreateLuminanceImageWipeOptions` with positional values.
     */
    public CreateLuminanceImageWipeOptions() {
        this.autoSoftness = null;
        this.blur = null;
        this.borderSoftness = null;
        this.completion = null;
        this.inverseGradient = null;
        this.layer = null;
        this.property = null;
    }

    /**
     * Creates options for `CreateLuminanceImageWipeOptions` with positional values.
     */
    public CreateLuminanceImageWipeOptions(Double completion) {
        this.autoSoftness = null;
        this.blur = null;
        this.borderSoftness = null;
        this.completion = completion;
        this.inverseGradient = null;
        this.layer = null;
        this.property = null;
    }

    /**
     * Creates options for `CreateLuminanceImageWipeOptions` with positional values.
     */
    public CreateLuminanceImageWipeOptions(Double completion, Double borderSoftness) {
        this.autoSoftness = null;
        this.blur = null;
        this.borderSoftness = borderSoftness;
        this.completion = completion;
        this.inverseGradient = null;
        this.layer = null;
        this.property = null;
    }

    /**
     * Creates options for `CreateLuminanceImageWipeOptions` with positional values.
     */
    public CreateLuminanceImageWipeOptions(Double completion, Double borderSoftness, Boolean autoSoftness) {
        this.autoSoftness = autoSoftness;
        this.blur = null;
        this.borderSoftness = borderSoftness;
        this.completion = completion;
        this.inverseGradient = null;
        this.layer = null;
        this.property = null;
    }

    /**
     * Creates options for `CreateLuminanceImageWipeOptions` with positional values.
     */
    public CreateLuminanceImageWipeOptions(Double completion, Double borderSoftness, Boolean autoSoftness, Integer layer) {
        this.autoSoftness = autoSoftness;
        this.blur = null;
        this.borderSoftness = borderSoftness;
        this.completion = completion;
        this.inverseGradient = null;
        this.layer = layer;
        this.property = null;
    }

    /**
     * Creates options for `CreateLuminanceImageWipeOptions` with positional values.
     */
    public CreateLuminanceImageWipeOptions(Double completion, Double borderSoftness, Boolean autoSoftness, Integer layer, Long property) {
        this.autoSoftness = autoSoftness;
        this.blur = null;
        this.borderSoftness = borderSoftness;
        this.completion = completion;
        this.inverseGradient = null;
        this.layer = layer;
        this.property = property;
    }

    /**
     * Creates options for `CreateLuminanceImageWipeOptions` with positional values.
     */
    public CreateLuminanceImageWipeOptions(Double completion, Double borderSoftness, Boolean autoSoftness, Integer layer, Long property, Double blur) {
        this.autoSoftness = autoSoftness;
        this.blur = blur;
        this.borderSoftness = borderSoftness;
        this.completion = completion;
        this.inverseGradient = null;
        this.layer = layer;
        this.property = property;
    }

    /**
     * Creates options for `CreateLuminanceImageWipeOptions` with positional values.
     */
    public CreateLuminanceImageWipeOptions(Double completion, Double borderSoftness, Boolean autoSoftness, Integer layer, Long property, Double blur, Boolean inverseGradient) {
        this.autoSoftness = autoSoftness;
        this.blur = blur;
        this.borderSoftness = borderSoftness;
        this.completion = completion;
        this.inverseGradient = inverseGradient;
        this.layer = layer;
        this.property = property;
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
     * Builder for {@link CreateLuminanceImageWipeOptions}.
     */
    public static final class Builder {
        private Boolean autoSoftness;
        private Double blur;
        private Double borderSoftness;
        private Double completion;
        private Boolean inverseGradient;
        private Integer layer;
        private Long property;

        /**
         * Auto Softness.
         */
        public Builder autoSoftness(Boolean value) {
            this.autoSoftness = value;
            return this;
        }

        /**
         * Blur [range 0..200].
         */
        public Builder blur(Double value) {
            this.blur = value;
            return this;
        }

        /**
         * Border Softness [range 0..100].
         */
        public Builder borderSoftness(Double value) {
            this.borderSoftness = value;
            return this;
        }

        /**
         * Completion [range 0..100].
         */
        public Builder completion(Double value) {
            this.completion = value;
            return this;
        }

        /**
         * Inverse Gradient.
         */
        public Builder inverseGradient(Boolean value) {
            this.inverseGradient = value;
            return this;
        }

        /**
         * Layer.
         */
        public Builder layer(Integer value) {
            this.layer = value;
            return this;
        }

        /**
         * Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness, 6: Saturation).
         */
        public Builder property(Long value) {
            this.property = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateLuminanceImageWipeOptions build() {
            return new CreateLuminanceImageWipeOptions(this);
        }
    }
}
