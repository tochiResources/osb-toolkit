package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Pixel Motion Blur` Time effect.
 */
public final class CreatePixelMotionBlurOptions {
    /**
     * Shutter Angle [range 0..720].
     */
    public final Double shutterAngle;
    /**
     * Shutter Control (0: Automatic, 1: Manual).
     */
    public final Long shutterControl;
    /**
     * Shutter Samples [range 1..64].
     */
    public final Double shutterSamples;
    /**
     * Vector Detail [range 0..100].
     */
    public final Double vectorDetail;

    private CreatePixelMotionBlurOptions(Builder builder) {
        this.shutterAngle = builder.shutterAngle;
        this.shutterControl = builder.shutterControl;
        this.shutterSamples = builder.shutterSamples;
        this.vectorDetail = builder.vectorDetail;
    }

    /**
     * Creates options for `CreatePixelMotionBlurOptions` with positional values.
     */
    public CreatePixelMotionBlurOptions() {
        this.shutterAngle = null;
        this.shutterControl = null;
        this.shutterSamples = null;
        this.vectorDetail = null;
    }

    /**
     * Creates options for `CreatePixelMotionBlurOptions` with positional values.
     */
    public CreatePixelMotionBlurOptions(Long shutterControl) {
        this.shutterAngle = null;
        this.shutterControl = shutterControl;
        this.shutterSamples = null;
        this.vectorDetail = null;
    }

    /**
     * Creates options for `CreatePixelMotionBlurOptions` with positional values.
     */
    public CreatePixelMotionBlurOptions(Long shutterControl, Double shutterAngle) {
        this.shutterAngle = shutterAngle;
        this.shutterControl = shutterControl;
        this.shutterSamples = null;
        this.vectorDetail = null;
    }

    /**
     * Creates options for `CreatePixelMotionBlurOptions` with positional values.
     */
    public CreatePixelMotionBlurOptions(Long shutterControl, Double shutterAngle, Double shutterSamples) {
        this.shutterAngle = shutterAngle;
        this.shutterControl = shutterControl;
        this.shutterSamples = shutterSamples;
        this.vectorDetail = null;
    }

    /**
     * Creates options for `CreatePixelMotionBlurOptions` with positional values.
     */
    public CreatePixelMotionBlurOptions(Long shutterControl, Double shutterAngle, Double shutterSamples, Double vectorDetail) {
        this.shutterAngle = shutterAngle;
        this.shutterControl = shutterControl;
        this.shutterSamples = shutterSamples;
        this.vectorDetail = vectorDetail;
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
     * Builder for {@link CreatePixelMotionBlurOptions}.
     */
    public static final class Builder {
        private Double shutterAngle;
        private Long shutterControl;
        private Double shutterSamples;
        private Double vectorDetail;

        /**
         * Shutter Angle [range 0..720].
         */
        public Builder shutterAngle(Double value) {
            this.shutterAngle = value;
            return this;
        }

        /**
         * Shutter Control (0: Automatic, 1: Manual).
         */
        public Builder shutterControl(Long value) {
            this.shutterControl = value;
            return this;
        }

        /**
         * Shutter Samples [range 1..64].
         */
        public Builder shutterSamples(Double value) {
            this.shutterSamples = value;
            return this;
        }

        /**
         * Vector Detail [range 0..100].
         */
        public Builder vectorDetail(Double value) {
            this.vectorDetail = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreatePixelMotionBlurOptions build() {
            return new CreatePixelMotionBlurOptions(this);
        }
    }
}
