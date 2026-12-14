package moe.tochi.osbtk.client;

import java.util.List;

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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Double customFrequency;
        private String path;

        public Builder customFrequency(Double value) {
            this.customFrequency = value;
            return this;
        }

        public Builder path(String value) {
            this.path = value;
            return this;
        }

        public FftFrequencyOptions build() {
            return new FftFrequencyOptions(this);
        }
    }
}
