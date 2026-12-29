package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `HDR Compander` Utility effect.
 */
public final class CreateHDRCompanderOptions {
    /**
     * Gain [range 1..100].
     */
    public final Double gain;
    /**
     * Gamma [range 0.1..10].
     */
    public final Double gamma;
    /**
     * Mode (0: Compress Range, 1: Expand Range).
     */
    public final Long mode;

    private CreateHDRCompanderOptions(Builder builder) {
        this.gain = builder.gain;
        this.gamma = builder.gamma;
        this.mode = builder.mode;
    }

    /**
     * Creates options for `CreateHDRCompanderOptions` with positional values.
     */
    public CreateHDRCompanderOptions() {
        this.gain = null;
        this.gamma = null;
        this.mode = null;
    }

    /**
     * Creates options for `CreateHDRCompanderOptions` with positional values.
     */
    public CreateHDRCompanderOptions(Long mode) {
        this.gain = null;
        this.gamma = null;
        this.mode = mode;
    }

    /**
     * Creates options for `CreateHDRCompanderOptions` with positional values.
     */
    public CreateHDRCompanderOptions(Long mode, Double gain) {
        this.gain = gain;
        this.gamma = null;
        this.mode = mode;
    }

    /**
     * Creates options for `CreateHDRCompanderOptions` with positional values.
     */
    public CreateHDRCompanderOptions(Long mode, Double gain, Double gamma) {
        this.gain = gain;
        this.gamma = gamma;
        this.mode = mode;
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
     * Builder for {@link CreateHDRCompanderOptions}.
     */
    public static final class Builder {
        private Double gain;
        private Double gamma;
        private Long mode;

        /**
         * Gain [range 1..100].
         */
        public Builder gain(Double value) {
            this.gain = value;
            return this;
        }

        /**
         * Gamma [range 0.1..10].
         */
        public Builder gamma(Double value) {
            this.gamma = value;
            return this;
        }

        /**
         * Mode (0: Compress Range, 1: Expand Range).
         */
        public Builder mode(Long value) {
            this.mode = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateHDRCompanderOptions build() {
            return new CreateHDRCompanderOptions(this);
        }
    }
}
