package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Query the FFT frequency for an audio path or custom override.
 */
public final class FftFrequencyOptions {
    /**
     * A positive custom frequency override in hertz.
     */
    public final Double customFrequency;
    /**
     * Optional audio path (relative to the mapset root) to inspect.
     */
    public final String path;

    private FftFrequencyOptions(Builder builder) {
        this.customFrequency = builder.customFrequency;
        this.path = builder.path;
    }

    /**
     * Creates options for `FftFrequencyOptions` with positional values.
     */
    public FftFrequencyOptions() {
        this.customFrequency = null;
        this.path = null;
    }

    /**
     * Creates options for `FftFrequencyOptions` with positional values.
     */
    public FftFrequencyOptions(Double customFrequency) {
        this.customFrequency = customFrequency;
        this.path = null;
    }

    /**
     * Creates options for `FftFrequencyOptions` with positional values.
     */
    public FftFrequencyOptions(Double customFrequency, String path) {
        this.customFrequency = customFrequency;
        this.path = path;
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
     * Builder for {@link FftFrequencyOptions}.
     */
    public static final class Builder {
        private Double customFrequency;
        private String path;

        /**
         * A positive custom frequency override in hertz.
         */
        public Builder customFrequency(Double value) {
            this.customFrequency = value;
            return this;
        }

        /**
         * Optional audio path (relative to the mapset root) to inspect.
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public FftFrequencyOptions build() {
            return new FftFrequencyOptions(this);
        }
    }
}
