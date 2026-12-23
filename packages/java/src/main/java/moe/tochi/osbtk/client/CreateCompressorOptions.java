package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Compressor` Audio effect.
 */
public final class CreateCompressorOptions {
    /**
     * Attack (ms) [range 0..400].
     */
    public final Double attack;
    /**
     * Auto Release.
     */
    public final Boolean autoRelease;
    /**
     * Knee (dB) [range 0..30].
     */
    public final Double knee;
    /**
     * Makeup Gain (dB) [range -30..30].
     */
    public final Double makeupGain;
    /**
     * Output Limit (dB) [range -30..0].
     */
    public final Double outputLimit;
    /**
     * Ratio (x:1) [range 0.4..30].
     */
    public final Double ratio;
    /**
     * Release (ms) [range 1..4000].
     */
    public final Double release;
    /**
     * Threshold (dB) [range -60..0].
     */
    public final Double threshold;

    private CreateCompressorOptions(Builder builder) {
        this.attack = builder.attack;
        this.autoRelease = builder.autoRelease;
        this.knee = builder.knee;
        this.makeupGain = builder.makeupGain;
        this.outputLimit = builder.outputLimit;
        this.ratio = builder.ratio;
        this.release = builder.release;
        this.threshold = builder.threshold;
    }

    /**
     * Creates options for `CreateCompressorOptions` with positional values.
     */
    public CreateCompressorOptions() {
        this.attack = null;
        this.autoRelease = null;
        this.knee = null;
        this.makeupGain = null;
        this.outputLimit = null;
        this.ratio = null;
        this.release = null;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateCompressorOptions` with positional values.
     */
    public CreateCompressorOptions(Double threshold) {
        this.attack = null;
        this.autoRelease = null;
        this.knee = null;
        this.makeupGain = null;
        this.outputLimit = null;
        this.ratio = null;
        this.release = null;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateCompressorOptions` with positional values.
     */
    public CreateCompressorOptions(Double threshold, Double ratio) {
        this.attack = null;
        this.autoRelease = null;
        this.knee = null;
        this.makeupGain = null;
        this.outputLimit = null;
        this.ratio = ratio;
        this.release = null;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateCompressorOptions` with positional values.
     */
    public CreateCompressorOptions(Double threshold, Double ratio, Double knee) {
        this.attack = null;
        this.autoRelease = null;
        this.knee = knee;
        this.makeupGain = null;
        this.outputLimit = null;
        this.ratio = ratio;
        this.release = null;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateCompressorOptions` with positional values.
     */
    public CreateCompressorOptions(Double threshold, Double ratio, Double knee, Double attack) {
        this.attack = attack;
        this.autoRelease = null;
        this.knee = knee;
        this.makeupGain = null;
        this.outputLimit = null;
        this.ratio = ratio;
        this.release = null;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateCompressorOptions` with positional values.
     */
    public CreateCompressorOptions(Double threshold, Double ratio, Double knee, Double attack, Double release) {
        this.attack = attack;
        this.autoRelease = null;
        this.knee = knee;
        this.makeupGain = null;
        this.outputLimit = null;
        this.ratio = ratio;
        this.release = release;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateCompressorOptions` with positional values.
     */
    public CreateCompressorOptions(Double threshold, Double ratio, Double knee, Double attack, Double release, Boolean autoRelease) {
        this.attack = attack;
        this.autoRelease = autoRelease;
        this.knee = knee;
        this.makeupGain = null;
        this.outputLimit = null;
        this.ratio = ratio;
        this.release = release;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateCompressorOptions` with positional values.
     */
    public CreateCompressorOptions(Double threshold, Double ratio, Double knee, Double attack, Double release, Boolean autoRelease, Double makeupGain) {
        this.attack = attack;
        this.autoRelease = autoRelease;
        this.knee = knee;
        this.makeupGain = makeupGain;
        this.outputLimit = null;
        this.ratio = ratio;
        this.release = release;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateCompressorOptions` with positional values.
     */
    public CreateCompressorOptions(Double threshold, Double ratio, Double knee, Double attack, Double release, Boolean autoRelease, Double makeupGain, Double outputLimit) {
        this.attack = attack;
        this.autoRelease = autoRelease;
        this.knee = knee;
        this.makeupGain = makeupGain;
        this.outputLimit = outputLimit;
        this.ratio = ratio;
        this.release = release;
        this.threshold = threshold;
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
     * Builder for {@link CreateCompressorOptions}.
     */
    public static final class Builder {
        private Double attack;
        private Boolean autoRelease;
        private Double knee;
        private Double makeupGain;
        private Double outputLimit;
        private Double ratio;
        private Double release;
        private Double threshold;

        /**
         * Attack (ms) [range 0..400].
         */
        public Builder attack(Double value) {
            this.attack = value;
            return this;
        }

        /**
         * Auto Release.
         */
        public Builder autoRelease(Boolean value) {
            this.autoRelease = value;
            return this;
        }

        /**
         * Knee (dB) [range 0..30].
         */
        public Builder knee(Double value) {
            this.knee = value;
            return this;
        }

        /**
         * Makeup Gain (dB) [range -30..30].
         */
        public Builder makeupGain(Double value) {
            this.makeupGain = value;
            return this;
        }

        /**
         * Output Limit (dB) [range -30..0].
         */
        public Builder outputLimit(Double value) {
            this.outputLimit = value;
            return this;
        }

        /**
         * Ratio (x:1) [range 0.4..30].
         */
        public Builder ratio(Double value) {
            this.ratio = value;
            return this;
        }

        /**
         * Release (ms) [range 1..4000].
         */
        public Builder release(Double value) {
            this.release = value;
            return this;
        }

        /**
         * Threshold (dB) [range -60..0].
         */
        public Builder threshold(Double value) {
            this.threshold = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateCompressorOptions build() {
            return new CreateCompressorOptions(this);
        }
    }
}
