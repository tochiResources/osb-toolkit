package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Shadow/Highlight` Color Correction effect.
 */
public final class CreateShadowHighlightOptions {
    /**
     * Auto Amounts.
     */
    public final Boolean autoAmounts;
    /**
     * Blend With Original [range 0..100].
     */
    public final Double blend;
    /**
     * Highlight Amount [range 0..100].
     */
    public final Double highlightAmount;
    /**
     * Black Clip [range 0..49].
     */
    public final Double moreOptionsBlackClip;
    /**
     * Color Correction [range -100..100].
     */
    public final Double moreOptionsColorCorrection;
    /**
     * Highlight Radius [range 0..2500].
     */
    public final Double moreOptionsHighlightRadius;
    /**
     * Highlight Tonal Width [range 0..100].
     */
    public final Double moreOptionsHighlightTonalWidth;
    /**
     * Midtone Contrast [range -100..100].
     */
    public final Double moreOptionsMidtoneContrast;
    /**
     * Shadow Radius [range 0..2500].
     */
    public final Double moreOptionsShadowRadius;
    /**
     * Shadow Tonal Width [range 0..100].
     */
    public final Double moreOptionsShadowTonalWidth;
    /**
     * White Clip [range 0..49].
     */
    public final Double moreOptionsWhiteClip;
    /**
     * Scene Detect.
     */
    public final Boolean sceneDetect;
    /**
     * Shadow Amount [range 0..100].
     */
    public final Double shadowAmount;
    /**
     * Temporal Smoothing (seconds) [range 0..4].
     */
    public final Double temporalSmoothing;

    private CreateShadowHighlightOptions(Builder builder) {
        this.autoAmounts = builder.autoAmounts;
        this.blend = builder.blend;
        this.highlightAmount = builder.highlightAmount;
        this.moreOptionsBlackClip = builder.moreOptionsBlackClip;
        this.moreOptionsColorCorrection = builder.moreOptionsColorCorrection;
        this.moreOptionsHighlightRadius = builder.moreOptionsHighlightRadius;
        this.moreOptionsHighlightTonalWidth = builder.moreOptionsHighlightTonalWidth;
        this.moreOptionsMidtoneContrast = builder.moreOptionsMidtoneContrast;
        this.moreOptionsShadowRadius = builder.moreOptionsShadowRadius;
        this.moreOptionsShadowTonalWidth = builder.moreOptionsShadowTonalWidth;
        this.moreOptionsWhiteClip = builder.moreOptionsWhiteClip;
        this.sceneDetect = builder.sceneDetect;
        this.shadowAmount = builder.shadowAmount;
        this.temporalSmoothing = builder.temporalSmoothing;
    }

    /**
     * Creates options for `CreateShadowHighlightOptions` with positional values.
     */
    public CreateShadowHighlightOptions() {
        this.autoAmounts = null;
        this.blend = null;
        this.highlightAmount = null;
        this.moreOptionsBlackClip = null;
        this.moreOptionsColorCorrection = null;
        this.moreOptionsHighlightRadius = null;
        this.moreOptionsHighlightTonalWidth = null;
        this.moreOptionsMidtoneContrast = null;
        this.moreOptionsShadowRadius = null;
        this.moreOptionsShadowTonalWidth = null;
        this.moreOptionsWhiteClip = null;
        this.sceneDetect = null;
        this.shadowAmount = null;
        this.temporalSmoothing = null;
    }

    /**
     * Creates options for `CreateShadowHighlightOptions` with positional values.
     */
    public CreateShadowHighlightOptions(Boolean autoAmounts) {
        this.autoAmounts = autoAmounts;
        this.blend = null;
        this.highlightAmount = null;
        this.moreOptionsBlackClip = null;
        this.moreOptionsColorCorrection = null;
        this.moreOptionsHighlightRadius = null;
        this.moreOptionsHighlightTonalWidth = null;
        this.moreOptionsMidtoneContrast = null;
        this.moreOptionsShadowRadius = null;
        this.moreOptionsShadowTonalWidth = null;
        this.moreOptionsWhiteClip = null;
        this.sceneDetect = null;
        this.shadowAmount = null;
        this.temporalSmoothing = null;
    }

    /**
     * Creates options for `CreateShadowHighlightOptions` with positional values.
     */
    public CreateShadowHighlightOptions(Boolean autoAmounts, Double shadowAmount) {
        this.autoAmounts = autoAmounts;
        this.blend = null;
        this.highlightAmount = null;
        this.moreOptionsBlackClip = null;
        this.moreOptionsColorCorrection = null;
        this.moreOptionsHighlightRadius = null;
        this.moreOptionsHighlightTonalWidth = null;
        this.moreOptionsMidtoneContrast = null;
        this.moreOptionsShadowRadius = null;
        this.moreOptionsShadowTonalWidth = null;
        this.moreOptionsWhiteClip = null;
        this.sceneDetect = null;
        this.shadowAmount = shadowAmount;
        this.temporalSmoothing = null;
    }

    /**
     * Creates options for `CreateShadowHighlightOptions` with positional values.
     */
    public CreateShadowHighlightOptions(Boolean autoAmounts, Double shadowAmount, Double highlightAmount) {
        this.autoAmounts = autoAmounts;
        this.blend = null;
        this.highlightAmount = highlightAmount;
        this.moreOptionsBlackClip = null;
        this.moreOptionsColorCorrection = null;
        this.moreOptionsHighlightRadius = null;
        this.moreOptionsHighlightTonalWidth = null;
        this.moreOptionsMidtoneContrast = null;
        this.moreOptionsShadowRadius = null;
        this.moreOptionsShadowTonalWidth = null;
        this.moreOptionsWhiteClip = null;
        this.sceneDetect = null;
        this.shadowAmount = shadowAmount;
        this.temporalSmoothing = null;
    }

    /**
     * Creates options for `CreateShadowHighlightOptions` with positional values.
     */
    public CreateShadowHighlightOptions(Boolean autoAmounts, Double shadowAmount, Double highlightAmount, Double temporalSmoothing) {
        this.autoAmounts = autoAmounts;
        this.blend = null;
        this.highlightAmount = highlightAmount;
        this.moreOptionsBlackClip = null;
        this.moreOptionsColorCorrection = null;
        this.moreOptionsHighlightRadius = null;
        this.moreOptionsHighlightTonalWidth = null;
        this.moreOptionsMidtoneContrast = null;
        this.moreOptionsShadowRadius = null;
        this.moreOptionsShadowTonalWidth = null;
        this.moreOptionsWhiteClip = null;
        this.sceneDetect = null;
        this.shadowAmount = shadowAmount;
        this.temporalSmoothing = temporalSmoothing;
    }

    /**
     * Creates options for `CreateShadowHighlightOptions` with positional values.
     */
    public CreateShadowHighlightOptions(Boolean autoAmounts, Double shadowAmount, Double highlightAmount, Double temporalSmoothing, Boolean sceneDetect) {
        this.autoAmounts = autoAmounts;
        this.blend = null;
        this.highlightAmount = highlightAmount;
        this.moreOptionsBlackClip = null;
        this.moreOptionsColorCorrection = null;
        this.moreOptionsHighlightRadius = null;
        this.moreOptionsHighlightTonalWidth = null;
        this.moreOptionsMidtoneContrast = null;
        this.moreOptionsShadowRadius = null;
        this.moreOptionsShadowTonalWidth = null;
        this.moreOptionsWhiteClip = null;
        this.sceneDetect = sceneDetect;
        this.shadowAmount = shadowAmount;
        this.temporalSmoothing = temporalSmoothing;
    }

    /**
     * Creates options for `CreateShadowHighlightOptions` with positional values.
     */
    public CreateShadowHighlightOptions(Boolean autoAmounts, Double shadowAmount, Double highlightAmount, Double temporalSmoothing, Boolean sceneDetect, Double moreOptionsShadowTonalWidth) {
        this.autoAmounts = autoAmounts;
        this.blend = null;
        this.highlightAmount = highlightAmount;
        this.moreOptionsBlackClip = null;
        this.moreOptionsColorCorrection = null;
        this.moreOptionsHighlightRadius = null;
        this.moreOptionsHighlightTonalWidth = null;
        this.moreOptionsMidtoneContrast = null;
        this.moreOptionsShadowRadius = null;
        this.moreOptionsShadowTonalWidth = moreOptionsShadowTonalWidth;
        this.moreOptionsWhiteClip = null;
        this.sceneDetect = sceneDetect;
        this.shadowAmount = shadowAmount;
        this.temporalSmoothing = temporalSmoothing;
    }

    /**
     * Creates options for `CreateShadowHighlightOptions` with positional values.
     */
    public CreateShadowHighlightOptions(Boolean autoAmounts, Double shadowAmount, Double highlightAmount, Double temporalSmoothing, Boolean sceneDetect, Double moreOptionsShadowTonalWidth, Double moreOptionsShadowRadius) {
        this.autoAmounts = autoAmounts;
        this.blend = null;
        this.highlightAmount = highlightAmount;
        this.moreOptionsBlackClip = null;
        this.moreOptionsColorCorrection = null;
        this.moreOptionsHighlightRadius = null;
        this.moreOptionsHighlightTonalWidth = null;
        this.moreOptionsMidtoneContrast = null;
        this.moreOptionsShadowRadius = moreOptionsShadowRadius;
        this.moreOptionsShadowTonalWidth = moreOptionsShadowTonalWidth;
        this.moreOptionsWhiteClip = null;
        this.sceneDetect = sceneDetect;
        this.shadowAmount = shadowAmount;
        this.temporalSmoothing = temporalSmoothing;
    }

    /**
     * Creates options for `CreateShadowHighlightOptions` with positional values.
     */
    public CreateShadowHighlightOptions(Boolean autoAmounts, Double shadowAmount, Double highlightAmount, Double temporalSmoothing, Boolean sceneDetect, Double moreOptionsShadowTonalWidth, Double moreOptionsShadowRadius, Double moreOptionsHighlightTonalWidth) {
        this.autoAmounts = autoAmounts;
        this.blend = null;
        this.highlightAmount = highlightAmount;
        this.moreOptionsBlackClip = null;
        this.moreOptionsColorCorrection = null;
        this.moreOptionsHighlightRadius = null;
        this.moreOptionsHighlightTonalWidth = moreOptionsHighlightTonalWidth;
        this.moreOptionsMidtoneContrast = null;
        this.moreOptionsShadowRadius = moreOptionsShadowRadius;
        this.moreOptionsShadowTonalWidth = moreOptionsShadowTonalWidth;
        this.moreOptionsWhiteClip = null;
        this.sceneDetect = sceneDetect;
        this.shadowAmount = shadowAmount;
        this.temporalSmoothing = temporalSmoothing;
    }

    /**
     * Creates options for `CreateShadowHighlightOptions` with positional values.
     */
    public CreateShadowHighlightOptions(Boolean autoAmounts, Double shadowAmount, Double highlightAmount, Double temporalSmoothing, Boolean sceneDetect, Double moreOptionsShadowTonalWidth, Double moreOptionsShadowRadius, Double moreOptionsHighlightTonalWidth, Double moreOptionsHighlightRadius) {
        this.autoAmounts = autoAmounts;
        this.blend = null;
        this.highlightAmount = highlightAmount;
        this.moreOptionsBlackClip = null;
        this.moreOptionsColorCorrection = null;
        this.moreOptionsHighlightRadius = moreOptionsHighlightRadius;
        this.moreOptionsHighlightTonalWidth = moreOptionsHighlightTonalWidth;
        this.moreOptionsMidtoneContrast = null;
        this.moreOptionsShadowRadius = moreOptionsShadowRadius;
        this.moreOptionsShadowTonalWidth = moreOptionsShadowTonalWidth;
        this.moreOptionsWhiteClip = null;
        this.sceneDetect = sceneDetect;
        this.shadowAmount = shadowAmount;
        this.temporalSmoothing = temporalSmoothing;
    }

    /**
     * Creates options for `CreateShadowHighlightOptions` with positional values.
     */
    public CreateShadowHighlightOptions(Boolean autoAmounts, Double shadowAmount, Double highlightAmount, Double temporalSmoothing, Boolean sceneDetect, Double moreOptionsShadowTonalWidth, Double moreOptionsShadowRadius, Double moreOptionsHighlightTonalWidth, Double moreOptionsHighlightRadius, Double moreOptionsColorCorrection) {
        this.autoAmounts = autoAmounts;
        this.blend = null;
        this.highlightAmount = highlightAmount;
        this.moreOptionsBlackClip = null;
        this.moreOptionsColorCorrection = moreOptionsColorCorrection;
        this.moreOptionsHighlightRadius = moreOptionsHighlightRadius;
        this.moreOptionsHighlightTonalWidth = moreOptionsHighlightTonalWidth;
        this.moreOptionsMidtoneContrast = null;
        this.moreOptionsShadowRadius = moreOptionsShadowRadius;
        this.moreOptionsShadowTonalWidth = moreOptionsShadowTonalWidth;
        this.moreOptionsWhiteClip = null;
        this.sceneDetect = sceneDetect;
        this.shadowAmount = shadowAmount;
        this.temporalSmoothing = temporalSmoothing;
    }

    /**
     * Creates options for `CreateShadowHighlightOptions` with positional values.
     */
    public CreateShadowHighlightOptions(Boolean autoAmounts, Double shadowAmount, Double highlightAmount, Double temporalSmoothing, Boolean sceneDetect, Double moreOptionsShadowTonalWidth, Double moreOptionsShadowRadius, Double moreOptionsHighlightTonalWidth, Double moreOptionsHighlightRadius, Double moreOptionsColorCorrection, Double moreOptionsMidtoneContrast) {
        this.autoAmounts = autoAmounts;
        this.blend = null;
        this.highlightAmount = highlightAmount;
        this.moreOptionsBlackClip = null;
        this.moreOptionsColorCorrection = moreOptionsColorCorrection;
        this.moreOptionsHighlightRadius = moreOptionsHighlightRadius;
        this.moreOptionsHighlightTonalWidth = moreOptionsHighlightTonalWidth;
        this.moreOptionsMidtoneContrast = moreOptionsMidtoneContrast;
        this.moreOptionsShadowRadius = moreOptionsShadowRadius;
        this.moreOptionsShadowTonalWidth = moreOptionsShadowTonalWidth;
        this.moreOptionsWhiteClip = null;
        this.sceneDetect = sceneDetect;
        this.shadowAmount = shadowAmount;
        this.temporalSmoothing = temporalSmoothing;
    }

    /**
     * Creates options for `CreateShadowHighlightOptions` with positional values.
     */
    public CreateShadowHighlightOptions(Boolean autoAmounts, Double shadowAmount, Double highlightAmount, Double temporalSmoothing, Boolean sceneDetect, Double moreOptionsShadowTonalWidth, Double moreOptionsShadowRadius, Double moreOptionsHighlightTonalWidth, Double moreOptionsHighlightRadius, Double moreOptionsColorCorrection, Double moreOptionsMidtoneContrast, Double moreOptionsBlackClip) {
        this.autoAmounts = autoAmounts;
        this.blend = null;
        this.highlightAmount = highlightAmount;
        this.moreOptionsBlackClip = moreOptionsBlackClip;
        this.moreOptionsColorCorrection = moreOptionsColorCorrection;
        this.moreOptionsHighlightRadius = moreOptionsHighlightRadius;
        this.moreOptionsHighlightTonalWidth = moreOptionsHighlightTonalWidth;
        this.moreOptionsMidtoneContrast = moreOptionsMidtoneContrast;
        this.moreOptionsShadowRadius = moreOptionsShadowRadius;
        this.moreOptionsShadowTonalWidth = moreOptionsShadowTonalWidth;
        this.moreOptionsWhiteClip = null;
        this.sceneDetect = sceneDetect;
        this.shadowAmount = shadowAmount;
        this.temporalSmoothing = temporalSmoothing;
    }

    /**
     * Creates options for `CreateShadowHighlightOptions` with positional values.
     */
    public CreateShadowHighlightOptions(Boolean autoAmounts, Double shadowAmount, Double highlightAmount, Double temporalSmoothing, Boolean sceneDetect, Double moreOptionsShadowTonalWidth, Double moreOptionsShadowRadius, Double moreOptionsHighlightTonalWidth, Double moreOptionsHighlightRadius, Double moreOptionsColorCorrection, Double moreOptionsMidtoneContrast, Double moreOptionsBlackClip, Double moreOptionsWhiteClip) {
        this.autoAmounts = autoAmounts;
        this.blend = null;
        this.highlightAmount = highlightAmount;
        this.moreOptionsBlackClip = moreOptionsBlackClip;
        this.moreOptionsColorCorrection = moreOptionsColorCorrection;
        this.moreOptionsHighlightRadius = moreOptionsHighlightRadius;
        this.moreOptionsHighlightTonalWidth = moreOptionsHighlightTonalWidth;
        this.moreOptionsMidtoneContrast = moreOptionsMidtoneContrast;
        this.moreOptionsShadowRadius = moreOptionsShadowRadius;
        this.moreOptionsShadowTonalWidth = moreOptionsShadowTonalWidth;
        this.moreOptionsWhiteClip = moreOptionsWhiteClip;
        this.sceneDetect = sceneDetect;
        this.shadowAmount = shadowAmount;
        this.temporalSmoothing = temporalSmoothing;
    }

    /**
     * Creates options for `CreateShadowHighlightOptions` with positional values.
     */
    public CreateShadowHighlightOptions(Boolean autoAmounts, Double shadowAmount, Double highlightAmount, Double temporalSmoothing, Boolean sceneDetect, Double moreOptionsShadowTonalWidth, Double moreOptionsShadowRadius, Double moreOptionsHighlightTonalWidth, Double moreOptionsHighlightRadius, Double moreOptionsColorCorrection, Double moreOptionsMidtoneContrast, Double moreOptionsBlackClip, Double moreOptionsWhiteClip, Double blend) {
        this.autoAmounts = autoAmounts;
        this.blend = blend;
        this.highlightAmount = highlightAmount;
        this.moreOptionsBlackClip = moreOptionsBlackClip;
        this.moreOptionsColorCorrection = moreOptionsColorCorrection;
        this.moreOptionsHighlightRadius = moreOptionsHighlightRadius;
        this.moreOptionsHighlightTonalWidth = moreOptionsHighlightTonalWidth;
        this.moreOptionsMidtoneContrast = moreOptionsMidtoneContrast;
        this.moreOptionsShadowRadius = moreOptionsShadowRadius;
        this.moreOptionsShadowTonalWidth = moreOptionsShadowTonalWidth;
        this.moreOptionsWhiteClip = moreOptionsWhiteClip;
        this.sceneDetect = sceneDetect;
        this.shadowAmount = shadowAmount;
        this.temporalSmoothing = temporalSmoothing;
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
     * Builder for {@link CreateShadowHighlightOptions}.
     */
    public static final class Builder {
        private Boolean autoAmounts;
        private Double blend;
        private Double highlightAmount;
        private Double moreOptionsBlackClip;
        private Double moreOptionsColorCorrection;
        private Double moreOptionsHighlightRadius;
        private Double moreOptionsHighlightTonalWidth;
        private Double moreOptionsMidtoneContrast;
        private Double moreOptionsShadowRadius;
        private Double moreOptionsShadowTonalWidth;
        private Double moreOptionsWhiteClip;
        private Boolean sceneDetect;
        private Double shadowAmount;
        private Double temporalSmoothing;

        /**
         * Auto Amounts.
         */
        public Builder autoAmounts(Boolean value) {
            this.autoAmounts = value;
            return this;
        }

        /**
         * Blend With Original [range 0..100].
         */
        public Builder blend(Double value) {
            this.blend = value;
            return this;
        }

        /**
         * Highlight Amount [range 0..100].
         */
        public Builder highlightAmount(Double value) {
            this.highlightAmount = value;
            return this;
        }

        /**
         * Black Clip [range 0..49].
         */
        public Builder moreOptionsBlackClip(Double value) {
            this.moreOptionsBlackClip = value;
            return this;
        }

        /**
         * Color Correction [range -100..100].
         */
        public Builder moreOptionsColorCorrection(Double value) {
            this.moreOptionsColorCorrection = value;
            return this;
        }

        /**
         * Highlight Radius [range 0..2500].
         */
        public Builder moreOptionsHighlightRadius(Double value) {
            this.moreOptionsHighlightRadius = value;
            return this;
        }

        /**
         * Highlight Tonal Width [range 0..100].
         */
        public Builder moreOptionsHighlightTonalWidth(Double value) {
            this.moreOptionsHighlightTonalWidth = value;
            return this;
        }

        /**
         * Midtone Contrast [range -100..100].
         */
        public Builder moreOptionsMidtoneContrast(Double value) {
            this.moreOptionsMidtoneContrast = value;
            return this;
        }

        /**
         * Shadow Radius [range 0..2500].
         */
        public Builder moreOptionsShadowRadius(Double value) {
            this.moreOptionsShadowRadius = value;
            return this;
        }

        /**
         * Shadow Tonal Width [range 0..100].
         */
        public Builder moreOptionsShadowTonalWidth(Double value) {
            this.moreOptionsShadowTonalWidth = value;
            return this;
        }

        /**
         * White Clip [range 0..49].
         */
        public Builder moreOptionsWhiteClip(Double value) {
            this.moreOptionsWhiteClip = value;
            return this;
        }

        /**
         * Scene Detect.
         */
        public Builder sceneDetect(Boolean value) {
            this.sceneDetect = value;
            return this;
        }

        /**
         * Shadow Amount [range 0..100].
         */
        public Builder shadowAmount(Double value) {
            this.shadowAmount = value;
            return this;
        }

        /**
         * Temporal Smoothing (seconds) [range 0..4].
         */
        public Builder temporalSmoothing(Double value) {
            this.temporalSmoothing = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateShadowHighlightOptions build() {
            return new CreateShadowHighlightOptions(this);
        }
    }
}
