package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Refine Hard Matte` Matte effect.
 */
public final class CreateRefineHardMatteOptions {
    /**
     * Alpha Contrast [range 100..1000].
     */
    public final Double alphaContrast;
    /**
     * Choke [range -100..100].
     */
    public final Double choke;
    /**
     * Decontaminate Edge Colors.
     */
    public final Boolean decontaminate;
    /**
     * Decontamination Amount [range 0..100].
     */
    public final Double decontaminationAmount;
    /**
     * Extend Where Smoothed.
     */
    public final Boolean extendWhereSmoothed;
    /**
     * Feather [range 0..100].
     */
    public final Double feather;
    /**
     * Increase Decontamination Radius [range 0..100].
     */
    public final Double increaseDecontaminationRadius;
    /**
     * Invert.
     */
    public final Boolean invert;
    /**
     * Higher Quality.
     */
    public final Boolean motionBlurHigherQuality;
    /**
     * Motion Blur Samples [range 1..64].
     */
    public final Double motionBlurMotionBlurSamples;
    /**
     * Shutter Angle [range 0..720].
     */
    public final Double motionBlurShutterAngle;
    /**
     * Additional Edge Radius [range 1..200].
     */
    public final Double radius;
    /**
     * Reduce Chatter [range 0..100].
     */
    public final Double reduceChatter;
    /**
     * Smooth [range 0..100].
     */
    public final Double smooth;
    /**
     * Use Motion Blur.
     */
    public final Boolean useMotionBlur;
    /**
     * View Decontamination Map.
     */
    public final Boolean viewDecontaminationMap;

    private CreateRefineHardMatteOptions(Builder builder) {
        this.alphaContrast = builder.alphaContrast;
        this.choke = builder.choke;
        this.decontaminate = builder.decontaminate;
        this.decontaminationAmount = builder.decontaminationAmount;
        this.extendWhereSmoothed = builder.extendWhereSmoothed;
        this.feather = builder.feather;
        this.increaseDecontaminationRadius = builder.increaseDecontaminationRadius;
        this.invert = builder.invert;
        this.motionBlurHigherQuality = builder.motionBlurHigherQuality;
        this.motionBlurMotionBlurSamples = builder.motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = builder.motionBlurShutterAngle;
        this.radius = builder.radius;
        this.reduceChatter = builder.reduceChatter;
        this.smooth = builder.smooth;
        this.useMotionBlur = builder.useMotionBlur;
        this.viewDecontaminationMap = builder.viewDecontaminationMap;
    }

    /**
     * Creates options for `CreateRefineHardMatteOptions` with positional values.
     */
    public CreateRefineHardMatteOptions() {
        this.alphaContrast = null;
        this.choke = null;
        this.decontaminate = null;
        this.decontaminationAmount = null;
        this.extendWhereSmoothed = null;
        this.feather = null;
        this.increaseDecontaminationRadius = null;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = null;
        this.motionBlurShutterAngle = null;
        this.radius = null;
        this.reduceChatter = null;
        this.smooth = null;
        this.useMotionBlur = null;
        this.viewDecontaminationMap = null;
    }

    /**
     * Creates options for `CreateRefineHardMatteOptions` with positional values.
     */
    public CreateRefineHardMatteOptions(Double smooth) {
        this.alphaContrast = null;
        this.choke = null;
        this.decontaminate = null;
        this.decontaminationAmount = null;
        this.extendWhereSmoothed = null;
        this.feather = null;
        this.increaseDecontaminationRadius = null;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = null;
        this.motionBlurShutterAngle = null;
        this.radius = null;
        this.reduceChatter = null;
        this.smooth = smooth;
        this.useMotionBlur = null;
        this.viewDecontaminationMap = null;
    }

    /**
     * Creates options for `CreateRefineHardMatteOptions` with positional values.
     */
    public CreateRefineHardMatteOptions(Double smooth, Double feather) {
        this.alphaContrast = null;
        this.choke = null;
        this.decontaminate = null;
        this.decontaminationAmount = null;
        this.extendWhereSmoothed = null;
        this.feather = feather;
        this.increaseDecontaminationRadius = null;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = null;
        this.motionBlurShutterAngle = null;
        this.radius = null;
        this.reduceChatter = null;
        this.smooth = smooth;
        this.useMotionBlur = null;
        this.viewDecontaminationMap = null;
    }

    /**
     * Creates options for `CreateRefineHardMatteOptions` with positional values.
     */
    public CreateRefineHardMatteOptions(Double smooth, Double feather, Double choke) {
        this.alphaContrast = null;
        this.choke = choke;
        this.decontaminate = null;
        this.decontaminationAmount = null;
        this.extendWhereSmoothed = null;
        this.feather = feather;
        this.increaseDecontaminationRadius = null;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = null;
        this.motionBlurShutterAngle = null;
        this.radius = null;
        this.reduceChatter = null;
        this.smooth = smooth;
        this.useMotionBlur = null;
        this.viewDecontaminationMap = null;
    }

    /**
     * Creates options for `CreateRefineHardMatteOptions` with positional values.
     */
    public CreateRefineHardMatteOptions(Double smooth, Double feather, Double choke, Double reduceChatter) {
        this.alphaContrast = null;
        this.choke = choke;
        this.decontaminate = null;
        this.decontaminationAmount = null;
        this.extendWhereSmoothed = null;
        this.feather = feather;
        this.increaseDecontaminationRadius = null;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = null;
        this.motionBlurShutterAngle = null;
        this.radius = null;
        this.reduceChatter = reduceChatter;
        this.smooth = smooth;
        this.useMotionBlur = null;
        this.viewDecontaminationMap = null;
    }

    /**
     * Creates options for `CreateRefineHardMatteOptions` with positional values.
     */
    public CreateRefineHardMatteOptions(Double smooth, Double feather, Double choke, Double reduceChatter, Boolean useMotionBlur) {
        this.alphaContrast = null;
        this.choke = choke;
        this.decontaminate = null;
        this.decontaminationAmount = null;
        this.extendWhereSmoothed = null;
        this.feather = feather;
        this.increaseDecontaminationRadius = null;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = null;
        this.motionBlurShutterAngle = null;
        this.radius = null;
        this.reduceChatter = reduceChatter;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewDecontaminationMap = null;
    }

    /**
     * Creates options for `CreateRefineHardMatteOptions` with positional values.
     */
    public CreateRefineHardMatteOptions(Double smooth, Double feather, Double choke, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples) {
        this.alphaContrast = null;
        this.choke = choke;
        this.decontaminate = null;
        this.decontaminationAmount = null;
        this.extendWhereSmoothed = null;
        this.feather = feather;
        this.increaseDecontaminationRadius = null;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = null;
        this.radius = null;
        this.reduceChatter = reduceChatter;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewDecontaminationMap = null;
    }

    /**
     * Creates options for `CreateRefineHardMatteOptions` with positional values.
     */
    public CreateRefineHardMatteOptions(Double smooth, Double feather, Double choke, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle) {
        this.alphaContrast = null;
        this.choke = choke;
        this.decontaminate = null;
        this.decontaminationAmount = null;
        this.extendWhereSmoothed = null;
        this.feather = feather;
        this.increaseDecontaminationRadius = null;
        this.invert = null;
        this.motionBlurHigherQuality = null;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.radius = null;
        this.reduceChatter = reduceChatter;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewDecontaminationMap = null;
    }

    /**
     * Creates options for `CreateRefineHardMatteOptions` with positional values.
     */
    public CreateRefineHardMatteOptions(Double smooth, Double feather, Double choke, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle, Boolean motionBlurHigherQuality) {
        this.alphaContrast = null;
        this.choke = choke;
        this.decontaminate = null;
        this.decontaminationAmount = null;
        this.extendWhereSmoothed = null;
        this.feather = feather;
        this.increaseDecontaminationRadius = null;
        this.invert = null;
        this.motionBlurHigherQuality = motionBlurHigherQuality;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.radius = null;
        this.reduceChatter = reduceChatter;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewDecontaminationMap = null;
    }

    /**
     * Creates options for `CreateRefineHardMatteOptions` with positional values.
     */
    public CreateRefineHardMatteOptions(Double smooth, Double feather, Double choke, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle, Boolean motionBlurHigherQuality, Boolean decontaminate) {
        this.alphaContrast = null;
        this.choke = choke;
        this.decontaminate = decontaminate;
        this.decontaminationAmount = null;
        this.extendWhereSmoothed = null;
        this.feather = feather;
        this.increaseDecontaminationRadius = null;
        this.invert = null;
        this.motionBlurHigherQuality = motionBlurHigherQuality;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.radius = null;
        this.reduceChatter = reduceChatter;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewDecontaminationMap = null;
    }

    /**
     * Creates options for `CreateRefineHardMatteOptions` with positional values.
     */
    public CreateRefineHardMatteOptions(Double smooth, Double feather, Double choke, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle, Boolean motionBlurHigherQuality, Boolean decontaminate, Double decontaminationAmount) {
        this.alphaContrast = null;
        this.choke = choke;
        this.decontaminate = decontaminate;
        this.decontaminationAmount = decontaminationAmount;
        this.extendWhereSmoothed = null;
        this.feather = feather;
        this.increaseDecontaminationRadius = null;
        this.invert = null;
        this.motionBlurHigherQuality = motionBlurHigherQuality;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.radius = null;
        this.reduceChatter = reduceChatter;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewDecontaminationMap = null;
    }

    /**
     * Creates options for `CreateRefineHardMatteOptions` with positional values.
     */
    public CreateRefineHardMatteOptions(Double smooth, Double feather, Double choke, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle, Boolean motionBlurHigherQuality, Boolean decontaminate, Double decontaminationAmount, Boolean extendWhereSmoothed) {
        this.alphaContrast = null;
        this.choke = choke;
        this.decontaminate = decontaminate;
        this.decontaminationAmount = decontaminationAmount;
        this.extendWhereSmoothed = extendWhereSmoothed;
        this.feather = feather;
        this.increaseDecontaminationRadius = null;
        this.invert = null;
        this.motionBlurHigherQuality = motionBlurHigherQuality;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.radius = null;
        this.reduceChatter = reduceChatter;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewDecontaminationMap = null;
    }

    /**
     * Creates options for `CreateRefineHardMatteOptions` with positional values.
     */
    public CreateRefineHardMatteOptions(Double smooth, Double feather, Double choke, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle, Boolean motionBlurHigherQuality, Boolean decontaminate, Double decontaminationAmount, Boolean extendWhereSmoothed, Double increaseDecontaminationRadius) {
        this.alphaContrast = null;
        this.choke = choke;
        this.decontaminate = decontaminate;
        this.decontaminationAmount = decontaminationAmount;
        this.extendWhereSmoothed = extendWhereSmoothed;
        this.feather = feather;
        this.increaseDecontaminationRadius = increaseDecontaminationRadius;
        this.invert = null;
        this.motionBlurHigherQuality = motionBlurHigherQuality;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.radius = null;
        this.reduceChatter = reduceChatter;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewDecontaminationMap = null;
    }

    /**
     * Creates options for `CreateRefineHardMatteOptions` with positional values.
     */
    public CreateRefineHardMatteOptions(Double smooth, Double feather, Double choke, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle, Boolean motionBlurHigherQuality, Boolean decontaminate, Double decontaminationAmount, Boolean extendWhereSmoothed, Double increaseDecontaminationRadius, Boolean viewDecontaminationMap) {
        this.alphaContrast = null;
        this.choke = choke;
        this.decontaminate = decontaminate;
        this.decontaminationAmount = decontaminationAmount;
        this.extendWhereSmoothed = extendWhereSmoothed;
        this.feather = feather;
        this.increaseDecontaminationRadius = increaseDecontaminationRadius;
        this.invert = null;
        this.motionBlurHigherQuality = motionBlurHigherQuality;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.radius = null;
        this.reduceChatter = reduceChatter;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewDecontaminationMap = viewDecontaminationMap;
    }

    /**
     * Creates options for `CreateRefineHardMatteOptions` with positional values.
     */
    public CreateRefineHardMatteOptions(Double smooth, Double feather, Double choke, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle, Boolean motionBlurHigherQuality, Boolean decontaminate, Double decontaminationAmount, Boolean extendWhereSmoothed, Double increaseDecontaminationRadius, Boolean viewDecontaminationMap, Double radius) {
        this.alphaContrast = null;
        this.choke = choke;
        this.decontaminate = decontaminate;
        this.decontaminationAmount = decontaminationAmount;
        this.extendWhereSmoothed = extendWhereSmoothed;
        this.feather = feather;
        this.increaseDecontaminationRadius = increaseDecontaminationRadius;
        this.invert = null;
        this.motionBlurHigherQuality = motionBlurHigherQuality;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.radius = radius;
        this.reduceChatter = reduceChatter;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewDecontaminationMap = viewDecontaminationMap;
    }

    /**
     * Creates options for `CreateRefineHardMatteOptions` with positional values.
     */
    public CreateRefineHardMatteOptions(Double smooth, Double feather, Double choke, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle, Boolean motionBlurHigherQuality, Boolean decontaminate, Double decontaminationAmount, Boolean extendWhereSmoothed, Double increaseDecontaminationRadius, Boolean viewDecontaminationMap, Double radius, Double alphaContrast) {
        this.alphaContrast = alphaContrast;
        this.choke = choke;
        this.decontaminate = decontaminate;
        this.decontaminationAmount = decontaminationAmount;
        this.extendWhereSmoothed = extendWhereSmoothed;
        this.feather = feather;
        this.increaseDecontaminationRadius = increaseDecontaminationRadius;
        this.invert = null;
        this.motionBlurHigherQuality = motionBlurHigherQuality;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.radius = radius;
        this.reduceChatter = reduceChatter;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewDecontaminationMap = viewDecontaminationMap;
    }

    /**
     * Creates options for `CreateRefineHardMatteOptions` with positional values.
     */
    public CreateRefineHardMatteOptions(Double smooth, Double feather, Double choke, Double reduceChatter, Boolean useMotionBlur, Double motionBlurMotionBlurSamples, Double motionBlurShutterAngle, Boolean motionBlurHigherQuality, Boolean decontaminate, Double decontaminationAmount, Boolean extendWhereSmoothed, Double increaseDecontaminationRadius, Boolean viewDecontaminationMap, Double radius, Double alphaContrast, Boolean invert) {
        this.alphaContrast = alphaContrast;
        this.choke = choke;
        this.decontaminate = decontaminate;
        this.decontaminationAmount = decontaminationAmount;
        this.extendWhereSmoothed = extendWhereSmoothed;
        this.feather = feather;
        this.increaseDecontaminationRadius = increaseDecontaminationRadius;
        this.invert = invert;
        this.motionBlurHigherQuality = motionBlurHigherQuality;
        this.motionBlurMotionBlurSamples = motionBlurMotionBlurSamples;
        this.motionBlurShutterAngle = motionBlurShutterAngle;
        this.radius = radius;
        this.reduceChatter = reduceChatter;
        this.smooth = smooth;
        this.useMotionBlur = useMotionBlur;
        this.viewDecontaminationMap = viewDecontaminationMap;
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
     * Builder for {@link CreateRefineHardMatteOptions}.
     */
    public static final class Builder {
        private Double alphaContrast;
        private Double choke;
        private Boolean decontaminate;
        private Double decontaminationAmount;
        private Boolean extendWhereSmoothed;
        private Double feather;
        private Double increaseDecontaminationRadius;
        private Boolean invert;
        private Boolean motionBlurHigherQuality;
        private Double motionBlurMotionBlurSamples;
        private Double motionBlurShutterAngle;
        private Double radius;
        private Double reduceChatter;
        private Double smooth;
        private Boolean useMotionBlur;
        private Boolean viewDecontaminationMap;

        /**
         * Alpha Contrast [range 100..1000].
         */
        public Builder alphaContrast(Double value) {
            this.alphaContrast = value;
            return this;
        }

        /**
         * Choke [range -100..100].
         */
        public Builder choke(Double value) {
            this.choke = value;
            return this;
        }

        /**
         * Decontaminate Edge Colors.
         */
        public Builder decontaminate(Boolean value) {
            this.decontaminate = value;
            return this;
        }

        /**
         * Decontamination Amount [range 0..100].
         */
        public Builder decontaminationAmount(Double value) {
            this.decontaminationAmount = value;
            return this;
        }

        /**
         * Extend Where Smoothed.
         */
        public Builder extendWhereSmoothed(Boolean value) {
            this.extendWhereSmoothed = value;
            return this;
        }

        /**
         * Feather [range 0..100].
         */
        public Builder feather(Double value) {
            this.feather = value;
            return this;
        }

        /**
         * Increase Decontamination Radius [range 0..100].
         */
        public Builder increaseDecontaminationRadius(Double value) {
            this.increaseDecontaminationRadius = value;
            return this;
        }

        /**
         * Invert.
         */
        public Builder invert(Boolean value) {
            this.invert = value;
            return this;
        }

        /**
         * Higher Quality.
         */
        public Builder motionBlurHigherQuality(Boolean value) {
            this.motionBlurHigherQuality = value;
            return this;
        }

        /**
         * Motion Blur Samples [range 1..64].
         */
        public Builder motionBlurMotionBlurSamples(Double value) {
            this.motionBlurMotionBlurSamples = value;
            return this;
        }

        /**
         * Shutter Angle [range 0..720].
         */
        public Builder motionBlurShutterAngle(Double value) {
            this.motionBlurShutterAngle = value;
            return this;
        }

        /**
         * Additional Edge Radius [range 1..200].
         */
        public Builder radius(Double value) {
            this.radius = value;
            return this;
        }

        /**
         * Reduce Chatter [range 0..100].
         */
        public Builder reduceChatter(Double value) {
            this.reduceChatter = value;
            return this;
        }

        /**
         * Smooth [range 0..100].
         */
        public Builder smooth(Double value) {
            this.smooth = value;
            return this;
        }

        /**
         * Use Motion Blur.
         */
        public Builder useMotionBlur(Boolean value) {
            this.useMotionBlur = value;
            return this;
        }

        /**
         * View Decontamination Map.
         */
        public Builder viewDecontaminationMap(Boolean value) {
            this.viewDecontaminationMap = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateRefineHardMatteOptions build() {
            return new CreateRefineHardMatteOptions(this);
        }
    }
}
