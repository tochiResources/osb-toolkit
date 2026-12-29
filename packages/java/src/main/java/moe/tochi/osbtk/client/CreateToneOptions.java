package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Tone` Audio effect.
 */
public final class CreateToneOptions {
    /**
     * Frequency 1 [range 0..22000].
     */
    public final Double frequency1;
    /**
     * Frequency 2 [range 0..22000].
     */
    public final Double frequency2;
    /**
     * Frequency 3 [range 0..22000].
     */
    public final Double frequency3;
    /**
     * Frequency 4 [range 0..22000].
     */
    public final Double frequency4;
    /**
     * Frequency 5 [range 0..22000].
     */
    public final Double frequency5;
    /**
     * Level [range 0..100].
     */
    public final Double level;
    /**
     * Waveform Options (0: Sine, 1: Triangle, 2: Saw, 3: Square, 4: White Noise).
     */
    public final Long waveformOptions;

    private CreateToneOptions(Builder builder) {
        this.frequency1 = builder.frequency1;
        this.frequency2 = builder.frequency2;
        this.frequency3 = builder.frequency3;
        this.frequency4 = builder.frequency4;
        this.frequency5 = builder.frequency5;
        this.level = builder.level;
        this.waveformOptions = builder.waveformOptions;
    }

    /**
     * Creates options for `CreateToneOptions` with positional values.
     */
    public CreateToneOptions() {
        this.frequency1 = null;
        this.frequency2 = null;
        this.frequency3 = null;
        this.frequency4 = null;
        this.frequency5 = null;
        this.level = null;
        this.waveformOptions = null;
    }

    /**
     * Creates options for `CreateToneOptions` with positional values.
     */
    public CreateToneOptions(Long waveformOptions) {
        this.frequency1 = null;
        this.frequency2 = null;
        this.frequency3 = null;
        this.frequency4 = null;
        this.frequency5 = null;
        this.level = null;
        this.waveformOptions = waveformOptions;
    }

    /**
     * Creates options for `CreateToneOptions` with positional values.
     */
    public CreateToneOptions(Long waveformOptions, Double frequency1) {
        this.frequency1 = frequency1;
        this.frequency2 = null;
        this.frequency3 = null;
        this.frequency4 = null;
        this.frequency5 = null;
        this.level = null;
        this.waveformOptions = waveformOptions;
    }

    /**
     * Creates options for `CreateToneOptions` with positional values.
     */
    public CreateToneOptions(Long waveformOptions, Double frequency1, Double frequency2) {
        this.frequency1 = frequency1;
        this.frequency2 = frequency2;
        this.frequency3 = null;
        this.frequency4 = null;
        this.frequency5 = null;
        this.level = null;
        this.waveformOptions = waveformOptions;
    }

    /**
     * Creates options for `CreateToneOptions` with positional values.
     */
    public CreateToneOptions(Long waveformOptions, Double frequency1, Double frequency2, Double frequency3) {
        this.frequency1 = frequency1;
        this.frequency2 = frequency2;
        this.frequency3 = frequency3;
        this.frequency4 = null;
        this.frequency5 = null;
        this.level = null;
        this.waveformOptions = waveformOptions;
    }

    /**
     * Creates options for `CreateToneOptions` with positional values.
     */
    public CreateToneOptions(Long waveformOptions, Double frequency1, Double frequency2, Double frequency3, Double frequency4) {
        this.frequency1 = frequency1;
        this.frequency2 = frequency2;
        this.frequency3 = frequency3;
        this.frequency4 = frequency4;
        this.frequency5 = null;
        this.level = null;
        this.waveformOptions = waveformOptions;
    }

    /**
     * Creates options for `CreateToneOptions` with positional values.
     */
    public CreateToneOptions(Long waveformOptions, Double frequency1, Double frequency2, Double frequency3, Double frequency4, Double frequency5) {
        this.frequency1 = frequency1;
        this.frequency2 = frequency2;
        this.frequency3 = frequency3;
        this.frequency4 = frequency4;
        this.frequency5 = frequency5;
        this.level = null;
        this.waveformOptions = waveformOptions;
    }

    /**
     * Creates options for `CreateToneOptions` with positional values.
     */
    public CreateToneOptions(Long waveformOptions, Double frequency1, Double frequency2, Double frequency3, Double frequency4, Double frequency5, Double level) {
        this.frequency1 = frequency1;
        this.frequency2 = frequency2;
        this.frequency3 = frequency3;
        this.frequency4 = frequency4;
        this.frequency5 = frequency5;
        this.level = level;
        this.waveformOptions = waveformOptions;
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
     * Builder for {@link CreateToneOptions}.
     */
    public static final class Builder {
        private Double frequency1;
        private Double frequency2;
        private Double frequency3;
        private Double frequency4;
        private Double frequency5;
        private Double level;
        private Long waveformOptions;

        /**
         * Frequency 1 [range 0..22000].
         */
        public Builder frequency1(Double value) {
            this.frequency1 = value;
            return this;
        }

        /**
         * Frequency 2 [range 0..22000].
         */
        public Builder frequency2(Double value) {
            this.frequency2 = value;
            return this;
        }

        /**
         * Frequency 3 [range 0..22000].
         */
        public Builder frequency3(Double value) {
            this.frequency3 = value;
            return this;
        }

        /**
         * Frequency 4 [range 0..22000].
         */
        public Builder frequency4(Double value) {
            this.frequency4 = value;
            return this;
        }

        /**
         * Frequency 5 [range 0..22000].
         */
        public Builder frequency5(Double value) {
            this.frequency5 = value;
            return this;
        }

        /**
         * Level [range 0..100].
         */
        public Builder level(Double value) {
            this.level = value;
            return this;
        }

        /**
         * Waveform Options (0: Sine, 1: Triangle, 2: Saw, 3: Square, 4: White Noise).
         */
        public Builder waveformOptions(Long value) {
            this.waveformOptions = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateToneOptions build() {
            return new CreateToneOptions(this);
        }
    }
}
