package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Distortion` Audio effect.
 */
public final class CreateDistortionOptions {
    /**
     * Resolution (bit) [range 1..24].
     */
    public final Double bitDepth;
    /**
     * Type (0: Soft Clip, 1: Hard Clip, 2: Saturation 1, 3: Saturation 2, 4: Tube, 5: Fuzz).
     */
    public final Long distortionType;
    /**
     * Downsample (x) [range 1..64].
     */
    public final Double downsample;
    /**
     * Drive [range 0..100].
     */
    public final Double drive;
    /**
     * Gain [range 0..300].
     */
    public final Double gain;
    /**
     * Mix [range 0..100].
     */
    public final Double mix;
    /**
     * Volume [range 0..100].
     */
    public final Double volume;

    private CreateDistortionOptions(Builder builder) {
        this.bitDepth = builder.bitDepth;
        this.distortionType = builder.distortionType;
        this.downsample = builder.downsample;
        this.drive = builder.drive;
        this.gain = builder.gain;
        this.mix = builder.mix;
        this.volume = builder.volume;
    }

    /**
     * Creates options for `CreateDistortionOptions` with positional values.
     */
    public CreateDistortionOptions() {
        this.bitDepth = null;
        this.distortionType = null;
        this.downsample = null;
        this.drive = null;
        this.gain = null;
        this.mix = null;
        this.volume = null;
    }

    /**
     * Creates options for `CreateDistortionOptions` with positional values.
     */
    public CreateDistortionOptions(Long distortionType) {
        this.bitDepth = null;
        this.distortionType = distortionType;
        this.downsample = null;
        this.drive = null;
        this.gain = null;
        this.mix = null;
        this.volume = null;
    }

    /**
     * Creates options for `CreateDistortionOptions` with positional values.
     */
    public CreateDistortionOptions(Long distortionType, Double drive) {
        this.bitDepth = null;
        this.distortionType = distortionType;
        this.downsample = null;
        this.drive = drive;
        this.gain = null;
        this.mix = null;
        this.volume = null;
    }

    /**
     * Creates options for `CreateDistortionOptions` with positional values.
     */
    public CreateDistortionOptions(Long distortionType, Double drive, Double gain) {
        this.bitDepth = null;
        this.distortionType = distortionType;
        this.downsample = null;
        this.drive = drive;
        this.gain = gain;
        this.mix = null;
        this.volume = null;
    }

    /**
     * Creates options for `CreateDistortionOptions` with positional values.
     */
    public CreateDistortionOptions(Long distortionType, Double drive, Double gain, Double mix) {
        this.bitDepth = null;
        this.distortionType = distortionType;
        this.downsample = null;
        this.drive = drive;
        this.gain = gain;
        this.mix = mix;
        this.volume = null;
    }

    /**
     * Creates options for `CreateDistortionOptions` with positional values.
     */
    public CreateDistortionOptions(Long distortionType, Double drive, Double gain, Double mix, Double volume) {
        this.bitDepth = null;
        this.distortionType = distortionType;
        this.downsample = null;
        this.drive = drive;
        this.gain = gain;
        this.mix = mix;
        this.volume = volume;
    }

    /**
     * Creates options for `CreateDistortionOptions` with positional values.
     */
    public CreateDistortionOptions(Long distortionType, Double drive, Double gain, Double mix, Double volume, Double bitDepth) {
        this.bitDepth = bitDepth;
        this.distortionType = distortionType;
        this.downsample = null;
        this.drive = drive;
        this.gain = gain;
        this.mix = mix;
        this.volume = volume;
    }

    /**
     * Creates options for `CreateDistortionOptions` with positional values.
     */
    public CreateDistortionOptions(Long distortionType, Double drive, Double gain, Double mix, Double volume, Double bitDepth, Double downsample) {
        this.bitDepth = bitDepth;
        this.distortionType = distortionType;
        this.downsample = downsample;
        this.drive = drive;
        this.gain = gain;
        this.mix = mix;
        this.volume = volume;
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
     * Builder for {@link CreateDistortionOptions}.
     */
    public static final class Builder {
        private Double bitDepth;
        private Long distortionType;
        private Double downsample;
        private Double drive;
        private Double gain;
        private Double mix;
        private Double volume;

        /**
         * Resolution (bit) [range 1..24].
         */
        public Builder bitDepth(Double value) {
            this.bitDepth = value;
            return this;
        }

        /**
         * Type (0: Soft Clip, 1: Hard Clip, 2: Saturation 1, 3: Saturation 2, 4: Tube, 5: Fuzz).
         */
        public Builder distortionType(Long value) {
            this.distortionType = value;
            return this;
        }

        /**
         * Downsample (x) [range 1..64].
         */
        public Builder downsample(Double value) {
            this.downsample = value;
            return this;
        }

        /**
         * Drive [range 0..100].
         */
        public Builder drive(Double value) {
            this.drive = value;
            return this;
        }

        /**
         * Gain [range 0..300].
         */
        public Builder gain(Double value) {
            this.gain = value;
            return this;
        }

        /**
         * Mix [range 0..100].
         */
        public Builder mix(Double value) {
            this.mix = value;
            return this;
        }

        /**
         * Volume [range 0..100].
         */
        public Builder volume(Double value) {
            this.volume = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateDistortionOptions build() {
            return new CreateDistortionOptions(this);
        }
    }
}
