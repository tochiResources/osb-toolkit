package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Gate` Audio effect.
 */
public final class CreateGateOptions {
    /**
     * Attack (ms) [range 0..1000].
     */
    public final Double attack;
    /**
     * Hold (ms) [range 0..2500].
     */
    public final Double hold;
    /**
     * Release (ms) [range 5..4000].
     */
    public final Double release;
    /**
     * Threshold (dB) [range -60..0].
     */
    public final Double threshold;

    private CreateGateOptions(Builder builder) {
        this.attack = builder.attack;
        this.hold = builder.hold;
        this.release = builder.release;
        this.threshold = builder.threshold;
    }

    /**
     * Creates options for `CreateGateOptions` with positional values.
     */
    public CreateGateOptions() {
        this.attack = null;
        this.hold = null;
        this.release = null;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateGateOptions` with positional values.
     */
    public CreateGateOptions(Double threshold) {
        this.attack = null;
        this.hold = null;
        this.release = null;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateGateOptions` with positional values.
     */
    public CreateGateOptions(Double threshold, Double attack) {
        this.attack = attack;
        this.hold = null;
        this.release = null;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateGateOptions` with positional values.
     */
    public CreateGateOptions(Double threshold, Double attack, Double hold) {
        this.attack = attack;
        this.hold = hold;
        this.release = null;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateGateOptions` with positional values.
     */
    public CreateGateOptions(Double threshold, Double attack, Double hold, Double release) {
        this.attack = attack;
        this.hold = hold;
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
     * Builder for {@link CreateGateOptions}.
     */
    public static final class Builder {
        private Double attack;
        private Double hold;
        private Double release;
        private Double threshold;

        /**
         * Attack (ms) [range 0..1000].
         */
        public Builder attack(Double value) {
            this.attack = value;
            return this;
        }

        /**
         * Hold (ms) [range 0..2500].
         */
        public Builder hold(Double value) {
            this.hold = value;
            return this;
        }

        /**
         * Release (ms) [range 5..4000].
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
        public CreateGateOptions build() {
            return new CreateGateOptions(this);
        }
    }
}
