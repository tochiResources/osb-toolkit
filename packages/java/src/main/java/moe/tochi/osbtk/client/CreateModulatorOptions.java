package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Modulator` Audio effect.
 */
public final class CreateModulatorOptions {
    /**
     * Amplitude Modulation [range 0..100].
     */
    public final Double amplitudeModulation;
    /**
     * Modulation Depth [range 0..100].
     */
    public final Double modulationDepth;
    /**
     * Modulation Rate [range 0..100].
     */
    public final Double modulationRate;
    /**
     * Modulation Type (0: Sine, 1: Triangle).
     */
    public final Long modulationType;

    private CreateModulatorOptions(Builder builder) {
        this.amplitudeModulation = builder.amplitudeModulation;
        this.modulationDepth = builder.modulationDepth;
        this.modulationRate = builder.modulationRate;
        this.modulationType = builder.modulationType;
    }

    /**
     * Creates options for `CreateModulatorOptions` with positional values.
     */
    public CreateModulatorOptions() {
        this.amplitudeModulation = null;
        this.modulationDepth = null;
        this.modulationRate = null;
        this.modulationType = null;
    }

    /**
     * Creates options for `CreateModulatorOptions` with positional values.
     */
    public CreateModulatorOptions(Long modulationType) {
        this.amplitudeModulation = null;
        this.modulationDepth = null;
        this.modulationRate = null;
        this.modulationType = modulationType;
    }

    /**
     * Creates options for `CreateModulatorOptions` with positional values.
     */
    public CreateModulatorOptions(Long modulationType, Double modulationRate) {
        this.amplitudeModulation = null;
        this.modulationDepth = null;
        this.modulationRate = modulationRate;
        this.modulationType = modulationType;
    }

    /**
     * Creates options for `CreateModulatorOptions` with positional values.
     */
    public CreateModulatorOptions(Long modulationType, Double modulationRate, Double modulationDepth) {
        this.amplitudeModulation = null;
        this.modulationDepth = modulationDepth;
        this.modulationRate = modulationRate;
        this.modulationType = modulationType;
    }

    /**
     * Creates options for `CreateModulatorOptions` with positional values.
     */
    public CreateModulatorOptions(Long modulationType, Double modulationRate, Double modulationDepth, Double amplitudeModulation) {
        this.amplitudeModulation = amplitudeModulation;
        this.modulationDepth = modulationDepth;
        this.modulationRate = modulationRate;
        this.modulationType = modulationType;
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
     * Builder for {@link CreateModulatorOptions}.
     */
    public static final class Builder {
        private Double amplitudeModulation;
        private Double modulationDepth;
        private Double modulationRate;
        private Long modulationType;

        /**
         * Amplitude Modulation [range 0..100].
         */
        public Builder amplitudeModulation(Double value) {
            this.amplitudeModulation = value;
            return this;
        }

        /**
         * Modulation Depth [range 0..100].
         */
        public Builder modulationDepth(Double value) {
            this.modulationDepth = value;
            return this;
        }

        /**
         * Modulation Rate [range 0..100].
         */
        public Builder modulationRate(Double value) {
            this.modulationRate = value;
            return this;
        }

        /**
         * Modulation Type (0: Sine, 1: Triangle).
         */
        public Builder modulationType(Long value) {
            this.modulationType = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateModulatorOptions build() {
            return new CreateModulatorOptions(this);
        }
    }
}
