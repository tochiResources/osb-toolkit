package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
 */
public final class KeyframePulseOptions {
    /**
     * The pulse amplitude.
     */
    public final Double amplitude;
    /**
     * The pulse base value.
     */
    public final Double base;
    /**
     * The pulse duration.
     */
    public final Double duration;
    /**
     * The pulse frequency.
     */
    public final Double frequency;
    /**
     * The pulse phase.
     */
    public final Double phase;
    /**
     * The sample step.
     */
    public final Double step;

    private KeyframePulseOptions(Builder builder) {
        this.amplitude = builder.amplitude;
        this.base = builder.base;
        this.duration = builder.duration;
        this.frequency = builder.frequency;
        this.phase = builder.phase;
        this.step = builder.step;
    }

    /**
     * Creates options for `KeyframePulseOptions` with positional values.
     */
    public KeyframePulseOptions() {
        this.amplitude = null;
        this.base = null;
        this.duration = null;
        this.frequency = null;
        this.phase = null;
        this.step = null;
    }

    /**
     * Creates options for `KeyframePulseOptions` with positional values.
     */
    public KeyframePulseOptions(Double amplitude) {
        this.amplitude = amplitude;
        this.base = null;
        this.duration = null;
        this.frequency = null;
        this.phase = null;
        this.step = null;
    }

    /**
     * Creates options for `KeyframePulseOptions` with positional values.
     */
    public KeyframePulseOptions(Double amplitude, Double base) {
        this.amplitude = amplitude;
        this.base = base;
        this.duration = null;
        this.frequency = null;
        this.phase = null;
        this.step = null;
    }

    /**
     * Creates options for `KeyframePulseOptions` with positional values.
     */
    public KeyframePulseOptions(Double amplitude, Double base, Double duration) {
        this.amplitude = amplitude;
        this.base = base;
        this.duration = duration;
        this.frequency = null;
        this.phase = null;
        this.step = null;
    }

    /**
     * Creates options for `KeyframePulseOptions` with positional values.
     */
    public KeyframePulseOptions(Double amplitude, Double base, Double duration, Double frequency) {
        this.amplitude = amplitude;
        this.base = base;
        this.duration = duration;
        this.frequency = frequency;
        this.phase = null;
        this.step = null;
    }

    /**
     * Creates options for `KeyframePulseOptions` with positional values.
     */
    public KeyframePulseOptions(Double amplitude, Double base, Double duration, Double frequency, Double phase) {
        this.amplitude = amplitude;
        this.base = base;
        this.duration = duration;
        this.frequency = frequency;
        this.phase = phase;
        this.step = null;
    }

    /**
     * Creates options for `KeyframePulseOptions` with positional values.
     */
    public KeyframePulseOptions(Double amplitude, Double base, Double duration, Double frequency, Double phase, Double step) {
        this.amplitude = amplitude;
        this.base = base;
        this.duration = duration;
        this.frequency = frequency;
        this.phase = phase;
        this.step = step;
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
     * Builder for {@link KeyframePulseOptions}.
     */
    public static final class Builder {
        private Double amplitude;
        private Double base;
        private Double duration;
        private Double frequency;
        private Double phase;
        private Double step;

        /**
         * The pulse amplitude.
         */
        public Builder amplitude(Double value) {
            this.amplitude = value;
            return this;
        }

        /**
         * The pulse base value.
         */
        public Builder base(Double value) {
            this.base = value;
            return this;
        }

        /**
         * The pulse duration.
         */
        public Builder duration(Double value) {
            this.duration = value;
            return this;
        }

        /**
         * The pulse frequency.
         */
        public Builder frequency(Double value) {
            this.frequency = value;
            return this;
        }

        /**
         * The pulse phase.
         */
        public Builder phase(Double value) {
            this.phase = value;
            return this;
        }

        /**
         * The sample step.
         */
        public Builder step(Double value) {
            this.step = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public KeyframePulseOptions build() {
            return new KeyframePulseOptions(this);
        }
    }
}
